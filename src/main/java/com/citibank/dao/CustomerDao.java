package com.citibank.dao;

import com.citibank.model.Customer;
import com.citibank.util.DBConnection;

import java.sql.*;

public class CustomerDao {

    public Customer findByEmail(String email) throws SQLException {
        String sql = "select id, name, email, password from customers where email = ?";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password")
                    );
                }
                return null;
            }
        }
    }

    public Customer findById(int id) throws SQLException {
        String sql = "select id, name, email, password from customers where id = ?";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password")
                    );
                }
                return null;
            }
        }
    }

    public int create(String name, String email, String password) throws SQLException {
        String sql = "insert into customers(name, email, password) values(?,?,?) returning id";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }
}
