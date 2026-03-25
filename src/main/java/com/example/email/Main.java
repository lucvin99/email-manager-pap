package com.example.email;

import com.example.email.service.EmailSender;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EmailSender sender = new EmailSender();

        // inicializa BD (usa a classe Database)
        Database.init();

        System.out.print("Para: ");
        String para = scanner.nextLine();

        System.out.print("Assunto: ");
        String assunto = scanner.nextLine();

        System.out.print("Mensagem: ");
        String corpo = scanner.nextLine();

        // enviar email
        sender.enviar(para, assunto, corpo);

        // guardar na BD
        guardar(para, assunto, corpo);
    }

    // método simples (usa Database, não recria tudo)
    public static void guardar(String dest, String assunto, String corpo) {

        String sql = "INSERT INTO emails(destinatario, assunto, corpo) VALUES(?,?,?)";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, dest);
            stmt.setString(2, assunto);
            stmt.setString(3, corpo);

            stmt.executeUpdate();

            System.out.println("💾 Guardado na base de dados!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}