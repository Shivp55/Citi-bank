package com.citibank.dao;

import com.citibank.util.DBConnection;

import java.math.BigDecimal;
import java.sql.*;

public class AmountDao {
    public BigDecimal getBalance(int cid) throws SQLException {
        String sql = "select balance from amount where cid = ?";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cid);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getBigDecimal(1);
                return BigDecimal.ZERO;
            }
        }
    }

    public void ensureRow(int cid) throws SQLException {
        String sql = "insert into amount(cid, balance) values(?, 0) on conflict (cid) do nothing";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cid);
            ps.executeUpdate();
        }
    }

    public void deposit(int cid, BigDecimal amount) throws SQLException {
        String sql = "update amount set balance = balance + ? where cid = ?";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, amount);
            ps.setInt(2, cid);
            ps.executeUpdate();
        }
    }

    public boolean withdraw(int cid, BigDecimal amount) throws SQLException {
        String sql = "update amount set balance = balance - ? where cid = ? and balance >= ?";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, amount);
            ps.setInt(2, cid);
            ps.setBigDecimal(3, amount);
            int updated = ps.executeUpdate();
            return updated == 1;
        }
    }
}
