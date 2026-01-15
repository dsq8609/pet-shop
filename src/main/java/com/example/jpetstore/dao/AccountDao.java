package com.example.jpetstore.dao;

import com.example.jpetstore.entity.Account;
import com.example.jpetstore.util.DbUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDao {
    public Account findByUsername(String username) {
        String sql = "SELECT username, password_hash, email, phone, address1, address2 FROM account WHERE username=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Account a = new Account();
                a.setUsername(rs.getString("username"));
                a.setPasswordHash(rs.getString("password_hash"));
                a.setEmail(rs.getString("email"));
                a.setPhone(rs.getString("phone"));
                a.setAddress1(rs.getString("address1"));
                a.setAddress2(rs.getString("address2"));
                return a;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void insert(Account a) {
        String sql = "INSERT INTO account(username, password_hash, email, phone, address1, address2) VALUES(?,?,?,?,?,?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getUsername());
            ps.setString(2, a.getPasswordHash());
            ps.setString(3, a.getEmail());
            ps.setString(4, a.getPhone());
            ps.setString(5, a.getAddress1());
            ps.setString(6, a.getAddress2());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Account a) {
        String sql = "UPDATE account SET email=?, phone=?, address1=?, address2=? WHERE username=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getEmail());
            ps.setString(2, a.getPhone());
            ps.setString(3, a.getAddress1());
            ps.setString(4, a.getAddress2());
            ps.setString(5, a.getUsername());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void updateUsername(String oldUsername, String newUsername) {
        String sql = "UPDATE account SET username=? WHERE username=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newUsername);
            ps.setString(2, oldUsername);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
