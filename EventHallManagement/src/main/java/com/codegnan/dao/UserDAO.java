package com.codegnan.dao;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.codegnan.model.User;
import com.codegnan.util.DBConnection;

public class UserDAO {

    public void register(User user) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
            "INSERT INTO users VALUES(null,?,?,?,'customer')");
        ps.setString(1, user.getName());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());
        ps.executeUpdate();
    }

    public User login(String email, String password) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
            "SELECT * FROM users WHERE email=? AND password=?");
        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            User u = new User();
            u.setUserId(rs.getInt("user_id"));
            u.setRole(rs.getString("role"));
            return u;
        }
        return null;
    }
}

