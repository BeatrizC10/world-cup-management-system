package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class BilheteiraView extends AdeptoBaseView {

    // {equipaCasa, equipaFora, data, estádio, lugares disponíveis}
    private static final String[][] JOGOS = {
            {"Portugal",   "Marrocos",  "22 Jun  21:00", "Lusail Stadium",  "120"},
            {"Brasil",     "França",    "23 Jun  18:00", "Al Bayt Stadium", "85"},
            {"Espanha",    "Alemanha",  "24 Jun  21:00", "Education City",  "200"},
            {"Inglaterra", "Argentina", "25 Jun  18:00", "Khalifa Stadium", "45"},
    };

    private static final String[] SETORES  = {"A", "B", "C", "D", "E", "F"};
    private static final String[] FILAS    = {"1", "2", "3", "4", "5", "6", "7", "8"};
    private static final String[] ASSENTOS = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};

    // Cada bilhete: {jogo, data, setor, fila, assento}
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
        mostrarBilhetes();
    }

    // ── Card de cada jogo disponível ─────────────────────────────────────
    private JPanel cardJogo(String[] jogo) {
        JPanel card = novoCard(88);

        JLabel lEquipas = new JLabel(jogo[0] + "  vs  " + jogo[1]);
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

        JLabel lLugares = new JLabel(jogo[4] + " lugares disponíveis");
        lLugares.setFont(new Font("Arial", Font.PLAIN, 10));
        lLugares.setForeground(AdeptoMainView.CINZA_TEXTO);
        lLugares.setBounds(16, 68, 180, 14);
        card.add(lLugares);

        JButton btnComprar = new JButton("Comprar");
        btnComprar.setFont(new Font("Arial", Font.BOLD, 11));
        btnComprar.setBackground(AdeptoMainView.AMARELO);
        btnComprar.setForeground(AdeptoMainView.AZUL_FUNDO);
        btnComprar.setFocusPainted(false);
        btnComprar.setBorderPainted(false);
        btnComprar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnComprar.setBounds(310, 30, 96, 30);
        btnComprar.addActionListener(e -> iniciarCompra(jogo));
        card.add(btnComprar);

        return card;
    }

    // ── Fluxo de compra ────────────────────────────────────────
    private void iniciarCompra(String[] jogo) {

        // Passo 1 — Número de bilhetes
        String[] opcoes = {"1", "2", "3", "4", "5"};
        String nStr = (String) JOptionPane.showInputDialog(
                this,
                "Quantos bilhetes pretendes comprar?",
                "Passo 1 — Nº de Bilhetes",
                JOptionPane.PLAIN_MESSAGE,
                null, opcoes, opcoes[0]);

        if (nStr == null) return; // cancelou
        int n = Integer.parseInt(nStr);

        // Para cada bilhete, pede setor → fila → assento
        List<String[]> novos = new ArrayList<>();
        for (int i = 1; i <= n; i++) {

            // Passo 2 — Setor
            String setor = (String) JOptionPane.showInputDialog(
                    this,
                    "Bilhete " + i + " de " + n + "\nEscolhe o setor:",
                    "Passo 2 — Setor",
                    JOptionPane.PLAIN_MESSAGE,
                    null, SETORES, SETORES[0]);
            if (setor == null) return;

            // Passo 3 — Fila
            String fila = (String) JOptionPane.showInputDialog(
                    this,
                    "Bilhete " + i + " de " + n + "\nSetor " + setor + " — Escolhe a fila:",
                    "Passo 3 — Fila",
                    JOptionPane.PLAIN_MESSAGE,
                    null, FILAS, FILAS[0]);
            if (fila == null) return;

            // Passo 4 — Assento
            String assento = (String) JOptionPane.showInputDialog(
                    this,
                    "Bilhete " + i + " de " + n + "\nSetor " + setor + ", Fila " + fila + " — Escolhe o assento:",
                    "Passo 4 — Assento",
                    JOptionPane.PLAIN_MESSAGE,
                    null, ASSENTOS, ASSENTOS[0]);
            if (assento == null) return;

            novos.add(new String[]{
                    jogo[0] + " vs " + jogo[1],
                    jogo[2],
                    setor, fila, assento
            });
        }

        // Confirmação final com resumo de todos os bilhetes
        StringBuilder resumo = new StringBuilder("Bilhetes emitidos!\n\n");
        resumo.append("Jogo: ").append(jogo[0]).append(" vs ").append(jogo[1]).append("\n");
        resumo.append("Data: ").append(jogo[2]).append("\n\n");
        for (int i = 0; i < novos.size(); i++) {
            String[] b = novos.get(i);
            resumo.append("Bilhete ").append(i + 1).append(": ")
                    .append("Setor ").append(b[2])
                    .append(" | Fila ").append(b[3])
                    .append(" | Assento ").append(b[4]).append("\n");
        }

        JOptionPane.showMessageDialog(this, resumo.toString(),
                "Compra Confirmada ✓", JOptionPane.INFORMATION_MESSAGE);

        bilhetesComprados.addAll(novos);
        recarregarBilhetes();
    }

    // ── Bilhetes comprados ────────────────────────────────────────────────
    private void recarregarBilhetes() {
        contentPanel.removeAll();
        construirConteudo();
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void mostrarBilhetes() {
        if (bilhetesComprados.isEmpty()) {
            JLabel lVazio = new JLabel("Ainda não tens bilhetes comprados.");
            lVazio.setFont(new Font("Arial", Font.PLAIN, 12));
            lVazio.setForeground(AdeptoMainView.CINZA_TEXTO);
            lVazio.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(lVazio);
        } else {
            for (String[] b : new ArrayList<>(bilhetesComprados)) {
                contentPanel.add(cardBilhete(b));
                contentPanel.add(espacamento(8));
            }
        }
    }

    private JPanel cardBilhete(String[] b) {
        JPanel card = novoCard(76);

        JLabel lJogo = new JLabel("Jogo: " + b[0]);
        lJogo.setFont(new Font("Arial", Font.BOLD, 13));
        lJogo.setForeground(AdeptoMainView.BRANCO);
        lJogo.setBounds(16, 8, 280, 20);
        card.add(lJogo);

        JLabel lData = new JLabel(b[1]);
        lData.setFont(new Font("Arial", Font.PLAIN, 11));
        lData.setForeground(AdeptoMainView.CINZA_TEXTO);
        lData.setBounds(16, 28, 200, 16);
        card.add(lData);

        JLabel lLugar = new JLabel("Setor " + b[2] + "  |  Fila " + b[3] + "  |  Assento " + b[4]);
        lLugar.setFont(new Font("Arial", Font.PLAIN, 11));
        lLugar.setForeground(AdeptoMainView.CINZA_TEXTO);
        lLugar.setBounds(16, 46, 280, 16);
        card.add(lLugar);

        // Ver QR
        JLabel lQR = new JLabel("Ver QR ›");
        lQR.setFont(new Font("Arial", Font.BOLD, 11));
        lQR.setForeground(AdeptoMainView.AMARELO);
        lQR.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lQR.setBounds(310, 16, 80, 16);
        lQR.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(null,
                        "[ QR Code ]\n\n" +
                                b[0] + "\n" +
                                "Setor " + b[2] + " | Fila " + b[3] + " | Assento " + b[4],
                        "QR Code do Bilhete",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
        card.add(lQR);

        // Cancelar
        JLabel lCancelar = new JLabel("Cancelar ›");
        lCancelar.setFont(new Font("Arial", Font.BOLD, 11));
        lCancelar.setForeground(new Color(220, 80, 60));
        lCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lCancelar.setBounds(305, 48, 80, 16);
        lCancelar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int conf = JOptionPane.showConfirmDialog(null,
                        "Tens a certeza que queres cancelar este bilhete?",
                        "Cancelar Bilhete",
                        JOptionPane.YES_NO_OPTION);
                if (conf == JOptionPane.YES_OPTION) {
                    bilhetesComprados.remove(b);
                    recarregarBilhetes();
                }
            }
        });
        card.add(lCancelar);

        return card;
    }
}