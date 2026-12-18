package com.studyassistant.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/ai_study_assistant";
    private static final String USER = "root";
    private static final String PASSWORD = "062005.arijit";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected to the database!");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
