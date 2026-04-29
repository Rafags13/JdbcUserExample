package com.example.relational.database.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DataDeletion {
    public static void deleteRecord(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " registro(s) excluído(s) com sucesso.");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir registro: " + e.getMessage());
        }
    }
}
