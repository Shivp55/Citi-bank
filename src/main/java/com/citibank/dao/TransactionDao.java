package com.citibank.dao;

import com.citibank.model.Transaction;
import com.citibank.util.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class TransactionDao {

    public void record(int pid, BigDecimal amount, String message) throws SQLException {
        String sql = "insert into transactions(pid, amount, message) values(?,?,?)";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pid);
            ps.setBigDecimal(2, amount);
            ps.setString(3, message);
            ps.executeUpdate();
        }
    }

    public List<Transaction> listFor(int pid, int limit) throws SQLException {
        String sql = "select id, pid, amount, message, created_at from transactions where pid = ? order by id desc limit ?";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pid);
            ps.setInt(2, limit);
            try (ResultSet rs = ps.executeQuery()) {
                List<Transaction> out = new ArrayList<>();
                while (rs.next()) {
                    out.add(new Transaction(
                        rs.getInt("id"),
                        rs.getInt("pid"),
                        rs.getBigDecimal("amount"),
                        rs.getString("message"),
                        rs.getTimestamp("created_at").toInstant()
                    ));
                }
                return out;
            }
        }
    }
}
