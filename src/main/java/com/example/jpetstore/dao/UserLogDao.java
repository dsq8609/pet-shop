package com.example.jpetstore.dao;

import com.example.jpetstore.util.DbUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserLogDao {
    public void insert(String username, String action, String targetType, String targetId,
                       String requestUri, String method, String ip, String userAgent) {
        String sql = "INSERT INTO user_log(username,action,target_type,target_id,request_uri,method,ip,user_agent,created_at) " +
                "VALUES(?,?,?,?,?,?,?,?,NOW())";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, action);
            ps.setString(3, targetType);
            ps.setString(4, targetId);
            ps.setString(5, requestUri);
            ps.setString(6, method);
            ps.setString(7, ip);
            ps.setString(8, userAgent);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
