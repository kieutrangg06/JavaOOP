package Dao;

import Connect.connect;
import Model.user;

import java.sql.*;

public class user {

    public int insert(user user) {
        String query = "INSERT INTO account (email, pass, gender, qualification) VALUES (?, ?, ?, ?)";
        try (Connection conn = connect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, user.getEmail());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getGender());
            stmt.setString(4, user.getQualification());
            return stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}

