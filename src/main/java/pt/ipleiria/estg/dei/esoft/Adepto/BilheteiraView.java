package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class BilheteiraView extends AdeptoBaseView {

    // {equipaCasa, equipaFora, data, estádio, lugares disponíveis}
    private static final String[][] JOGOS = {
            {"Portugal",   "Marrocos",  "22 Jun  21:00", "Lusail Stadium",    "120"},
            {"Brasil",     "França",    "23 Jun  18:00", "Al Bayt Stadium",   "85"},
            {"Espanha",    "Alemanha",  "24 Jun  21:00", "Education City",    "200"},
            {"Inglaterra", "Argentina", "25 Jun  18:00", "Khalifa Stadium",   "45"},
    };

    // Bilhetes comprados: {jogo, lugar}
    private final List<String[]> bilhetesComprados = new ArrayList<>();

    public BilheteiraView() {
        super("Bilheteira", 460, 640);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        contentPanel.add(secaoTitulo("Jogos Disponíveis"));

        for (String[] jogo : JOGOS) {
            contentPanel.add(cardJogo(jogo));
            contentPanel.add(espacamento(8));
        }

        contentPanel.add(secaoTitulo("Os Meus Bilhetes"));
        atualizarBilhetes();
    }

    private JPanel cardJogo(String[] jogo) {
        JPanel card = novoCard(88);

        JLabel lEquipas = new JLabel(jogo[0] + "  vs  " + jogo[1], SwingConstants.LEFT);
        lEquipas.setFont(new Font("Arial", Font.BOLD, 14));
        lEquipas.setForeground(AdeptoMainView.BRANCO);
        lEquipas.setBounds(16, 10, 300, 22);
        card.add(lEquipas);

        JLabel lData = new JLabel(jogo[2]);
        lData.setFont(new Font("Arial", Font.PLAIN, 11));
        lData.setForeground(AdeptoMainView.CINZA_TEXTO);
        lData.setBounds(16, 34, 200, 16);
        card.add(lData);

        JLabel lEstadio = new JLabel(jogo[3]);
        lEstadio.setFont(new Font("Arial", Font.PLAIN, 11));
        lEstadio.setForeground(AdeptoMainView.CINZA_TEXTO);
        lEstadio.setBounds(16, 52, 240, 16);
        card.add(lEstadio);

        JLabel lLugares = new JLabel(jogo[4] + " lugares");
        lLugares.setFont(new Font("Arial", Font.PLAIN, 10));
        lLugares.setForeground(AdeptoMainView.CINZA_TEXTO);
        lLugares.setBounds(16, 68, 100, 14);
        card.add(lLugares);

        JButton btnComprar = new JButton("Comprar");
        btnComprar.setFont(new Font("Arial", Font.BOLD, 11));
        btnComprar.setBackground(AdeptoMainView.AMARELO);
        btnComprar.setForeground(AdeptoMainView.AZUL_FUNDO);
        btnComprar.setFocusPainted(false);
        btnComprar.setBorderPainted(false);
        btnComprar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnComprar.setBounds(310, 30, 96, 30);
        btnComprar.addActionListener(e -> comprarBilhete(jogo));
        card.add(btnComprar);

        return card;
    }

    private void comprarBilhete(String[] jogo) {
        String[] lugares = {"A1", "A2", "B1", "B2", "C1", "C2", "D1", "D2"};
        String lugar = (String) JOptionPane.showInputDialog(
                this,
                "Seleciona o lugar:",
                "Seleção de Lugar — " + jogo[0] + " vs " + jogo[1],
                JOptionPane.PLAIN_MESSAGE,
                null,
                lugares,
                lugares[0]
        );

        if (lugar != null) {
            bilhetesComprados.add(new String[]{jogo[0] + " vs " + jogo[1], jogo[2], lugar});
            JOptionPane.showMessageDialog(this,
                    "Bilhete emitido!\n\n" +
                            "Jogo: " + jogo[0] + " vs " + jogo[1] + "\n" +
                            "Data: " + jogo[2] + "\n" +
                            "Lugar: " + lugar,
                    "Bilhete Confirmado ✓",
                    JOptionPane.INFORMATION_MESSAGE);
            atualizarBilhetes();
        }
    }

    private void atualizarBilhetes() {
        // Remove bilhetes antigos e redesenha
        contentPanel.revalidate();
        contentPanel.repaint();

        if (bilhetesComprados.isEmpty()) {
            JLabel lVazio = new JLabel("Ainda não tens bilhetes comprados.");
            lVazio.setFont(new Font("Arial", Font.PLAIN, 12));
            lVazio.setForeground(AdeptoMainView.CINZA_TEXTO);
            lVazio.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(lVazio);
        } else {
            for (String[] b : bilhetesComprados) {
                contentPanel.add(cardBilhete(b));
                contentPanel.add(espacamento(8));
            }
        }
    }

    private JPanel cardBilhete(String[] b) {
        JPanel card = novoCard(70);

        JLabel lJogo = new JLabel("⚽ " + b[0]);
        lJogo.setFont(new Font("Arial", Font.BOLD, 13));
        lJogo.setForeground(AdeptoMainView.BRANCO);
        lJogo.setBounds(16, 8, 280, 20);
        card.add(lJogo);

        JLabel lData = new JLabel("📅 " + b[1]);
        lData.setFont(new Font("Arial", Font.PLAIN, 11));
        lData.setForeground(AdeptoMainView.CINZA_TEXTO);
        lData.setBounds(16, 30, 200, 16);
        card.add(lData);

        JLabel lLugar = new JLabel("💺 Lugar: " + b[2]);
        lLugar.setFont(new Font("Arial", Font.PLAIN, 11));
        lLugar.setForeground(AdeptoMainView.CINZA_TEXTO);
        lLugar.setBounds(16, 48, 200, 16);
        card.add(lLugar);

        JLabel lQR = new JLabel("Ver QR ›");
        lQR.setFont(new Font("Arial", Font.BOLD, 11));
        lQR.setForeground(AdeptoMainView.AMARELO);
        lQR.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lQR.setBounds(310, 16, 80, 16);
        lQR.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(null,
                        "[ QR Code ]\n\n" + b[0] + "\nLugar: " + b[2],
                        "QR Code do Bilhete",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
        card.add(lQR);

        JLabel lCancelar = new JLabel("Cancelar ›");
        lCancelar.setFont(new Font("Arial", Font.BOLD, 11));
        lCancelar.setForeground(new Color(220, 80, 60));
        lCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lCancelar.setBounds(305, 46, 80, 16);
        lCancelar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int conf = JOptionPane.showConfirmDialog(null,
                        "Tens a certeza que queres cancelar este bilhete?",
                        "Cancelar Bilhete",
                        JOptionPane.YES_NO_OPTION);
                if (conf == JOptionPane.YES_OPTION) {
                    bilhetesComprados.remove(b);
                    atualizarBilhetes();
                }
            }
        });
        card.add(lCancelar);

        return card;
    }
}