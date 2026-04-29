package com.example.relational.database.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseInsertion {
    public static void insertRecord(String nome, int idade) {
        String sql = "INSERT INTO usuarios (nome, idade) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.setInt(2, idade);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " registro(s) inserido(s) com sucesso.");
        } catch (SQLException e) {
            System.err.println("Erro ao inserir registro: " + e.getMessage());
        }
    }
}
