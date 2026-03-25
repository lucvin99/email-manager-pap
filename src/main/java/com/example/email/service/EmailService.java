package com.example.email.service;

import com.example.email.Database;
import com.example.email.model.Email;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class EmailService {

    public void guardarEmail(Email email, String estado) {

        String sql = "INSERT INTO emails(destinatario, assunto, corpo, estado, data) VALUES(?,?,?,?,?)";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email.getDestinatario());
            pstmt.setString(2, email.getAssunto());
            pstmt.setString(3, email.getCorpo());
            pstmt.setString(4, estado);
            pstmt.setString(5, LocalDate.now().toString());

            pstmt.executeUpdate();

            System.out.println("💾 Guardado na base de dados!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}