package pt.ipleiria.estg.dei.esoft;

import javax.swing.*;
import java.awt.*;

public class LoginView_v2 extends JFrame {

    public LoginView_v2() {
        setTitle("Torneios - Login");
        setSize(420, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(new Color(15, 32, 65));

        JLabel titulo = new JLabel("Torneios", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(new Color(255, 200, 0));
        titulo.setBounds(60, 60, 280, 40);
        mainPanel.add(titulo);

        JLabel subtitulo = new JLabel("Sistema de Gestão", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(180, 180, 180));
        subtitulo.setBounds(60, 105, 280, 25);
        mainPanel.add(subtitulo);

        // ── Adepto ────────────────────────────────────────────────────────
        JButton botaoLoginFan = new JButton("Central de Jogos");
        botaoLoginFan.setFont(new Font("Arial", Font.BOLD, 15));
        botaoLoginFan.setBackground(new Color(255, 200, 0));
        botaoLoginFan.setForeground(new Color(15, 32, 65));
        botaoLoginFan.setFocusPainted(false);
        botaoLoginFan.setBorderPainted(false);
        botaoLoginFan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botaoLoginFan.setBounds(60, 170, 280, 42);
        botaoLoginFan.addActionListener(e -> { dispose(); new TorneioSelectorView("adepto"); });
        mainPanel.add(botaoLoginFan);

        // ── Separador Administração ───────────────────────────────────────
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(22, 45, 90));
        sep.setBounds(60, 230, 280, 2);
        mainPanel.add(sep);

        JLabel labelAdmin = new JLabel("Administração", SwingConstants.CENTER);
        labelAdmin.setFont(new Font("Arial", Font.BOLD, 13));
        labelAdmin.setForeground(new Color(180, 180, 180));
        labelAdmin.setBounds(60, 238, 280, 20);
        mainPanel.add(labelAdmin);

        // ── Organizador ───────────────────────────────────────────────────
        JButton botaoLoginOrganizer = new JButton("Painel de Controlo");
        botaoLoginOrganizer.setFont(new Font("Arial", Font.BOLD, 15));
        botaoLoginOrganizer.setBackground(new Color(255, 200, 0));
        botaoLoginOrganizer.setForeground(new Color(15, 32, 65));
        botaoLoginOrganizer.setFocusPainted(false);
        botaoLoginOrganizer.setBorderPainted(false);
        botaoLoginOrganizer.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botaoLoginOrganizer.setBounds(60, 280, 280, 42);
        botaoLoginOrganizer.addActionListener(e -> { dispose(); new TorneioSelectorView("organizador"); });
        mainPanel.add(botaoLoginOrganizer);

        // ── Editor ────────────────────────────────────────────────────────
        JButton botaoLoginEditor = new JButton("Redação");
        botaoLoginEditor.setFont(new Font("Arial", Font.BOLD, 15));
        botaoLoginEditor.setBackground(new Color(255, 200, 0));
        botaoLoginEditor.setForeground(new Color(15, 32, 65));
        botaoLoginEditor.setFocusPainted(false);
        botaoLoginEditor.setBorderPainted(false);
        botaoLoginEditor.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botaoLoginEditor.setBounds(60, 355, 280, 42);
        botaoLoginEditor.addActionListener(e -> { dispose(); new TorneioSelectorView("editor"); });
        mainPanel.add(botaoLoginEditor);

        add(mainPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginView_v2());
    }
}