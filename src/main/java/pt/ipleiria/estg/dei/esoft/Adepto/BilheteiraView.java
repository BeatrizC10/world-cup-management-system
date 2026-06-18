package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * BilheteiraView com seleção de categoria (Normal / VIP)
 * Cada bilhete: {jogo, data, categoria, setor, fila, assento}
 */
public class BilheteiraView extends AdeptoBaseView {

    private static final String[][] JOGOS = {
            {"Portugal",   "Marrocos",  "22 Jun  21:00", "Lusail Stadium",  "120", "80",  "250"},
            {"Brasil",     "França",    "23 Jun  18:00", "Al Bayt Stadium", "85",  "80",  "250"},
            {"Espanha",    "Alemanha",  "24 Jun  21:00", "Education City",  "200", "100", "350"},
            {"Inglaterra", "Argentina", "25 Jun  18:00", "Khalifa Stadium", "45",  "90",  "300"},
            // {equipaCasa, equipaFora, data, estádio, lugares, preçoNormal, preçoVIP}
    };

    private static final String[] SETORES_NORMAL = {"A", "B", "C", "D", "E", "F"};
    private static final String[] SETORES_VIP    = {"VIP-1", "VIP-2", "VIP-3"};
    private static final String[] FILAS          = {"1", "2", "3", "4", "5", "6", "7", "8"};
    private static final String[] ASSENTOS       = {"1","2","3","4","5","6","7","8","9","10"};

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

    private JPanel cardJogo(String[] jogo) {
        JPanel card = novoCard(100);

        JLabel lEquipas = new JLabel(jogo[0] + "  vs  " + jogo[1]);
        lEquipas.setFont(new Font("Arial", Font.BOLD, 14));
        lEquipas.setForeground(AdeptoMainView.BRANCO);
        lEquipas.setBounds(16, 8, 280, 22);
        card.add(lEquipas);

        JLabel lData = new JLabel(jogo[2]);
        lData.setFont(new Font("Arial", Font.PLAIN, 11));
        lData.setForeground(AdeptoMainView.CINZA_TEXTO);
        lData.setBounds(16, 32, 200, 16);
        card.add(lData);

        JLabel lEst = new JLabel(jogo[3]);
        lEst.setFont(new Font("Arial", Font.PLAIN, 11));
        lEst.setForeground(AdeptoMainView.CINZA_TEXTO);
        lEst.setBounds(16, 50, 240, 16);
        card.add(lEst);

        // Preços
        JLabel lPrecos = new JLabel("Normal: " + jogo[5] + "€  ·  VIP: " + jogo[6] + "€");
        lPrecos.setFont(new Font("Arial", Font.BOLD, 11));
        lPrecos.setForeground(AdeptoMainView.AMARELO);
        lPrecos.setBounds(16, 68, 260, 16);
        card.add(lPrecos);

        JLabel lLugares = new JLabel(jogo[4] + " lugares");
        lLugares.setFont(new Font("Arial", Font.PLAIN, 10));
        lLugares.setForeground(AdeptoMainView.CINZA_TEXTO);
        lLugares.setBounds(16, 84, 140, 14);
        card.add(lLugares);

        JLabel lComprar = new JLabel("Comprar: ");
        lComprar.setFont(new Font("Arial", Font.BOLD, 10));
        lComprar.setForeground(AdeptoMainView.CINZA_TEXTO);
        lComprar.setBounds(255, 6, 142, 14);
        card.add(lComprar);

        JButton btnNormal = new JButton("Normal");
        btnNormal.setFont(new Font("Arial", Font.BOLD, 11));
        btnNormal.setBackground(AdeptoMainView.AMARELO);
        btnNormal.setForeground(AdeptoMainView.AZUL_FUNDO);
        btnNormal.setFocusPainted(false);
        btnNormal.setBorderPainted(false);
        btnNormal.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNormal.setBounds(255, 22, 80, 28);
        btnNormal.addActionListener(e -> iniciarCompra(jogo, "Normal"));
        card.add(btnNormal);

        JButton btnVIP = new JButton("VIP");
        btnVIP.setFont(new Font("Arial", Font.BOLD, 11));
        btnVIP.setBackground(new Color(180, 140, 0));
        btnVIP.setForeground(AdeptoMainView.BRANCO);
        btnVIP.setFocusPainted(false);
        btnVIP.setBorderPainted(false);
        btnVIP.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVIP.setBounds(345, 22, 52, 28);
        btnVIP.addActionListener(e -> iniciarCompra(jogo, "VIP"));
        card.add(btnVIP);

        return card;
    }

    private void iniciarCompra(String[] jogo, String categoria) {
        String[] setores = categoria.equals("VIP") ? SETORES_VIP : SETORES_NORMAL;

        // Número de bilhetes
        String[] opcoes = {"1", "2", "3", "4", "5"};
        String nStr = (String) JOptionPane.showInputDialog(this,
                "Categoria: " + categoria + "  ·  Preço: " +
                        (categoria.equals("VIP") ? jogo[6] : jogo[5]) + "€/bilhete\n\nQuantos bilhetes?",
                "Passo 1 — Nº de Bilhetes", JOptionPane.PLAIN_MESSAGE,
                null, opcoes, opcoes[0]);
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);

        List<String[]> novos = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String setor = (String) JOptionPane.showInputDialog(this,
                    "Bilhete " + i + " de " + n + " — " + categoria + "\nEscolhe o setor:",
                    "Passo 2 — Setor", JOptionPane.PLAIN_MESSAGE,
                    null, setores, setores[0]);
            if (setor == null) return;

            String fila = (String) JOptionPane.showInputDialog(this,
                    "Setor " + setor + " — Escolhe a fila:",
                    "Passo 3 — Fila", JOptionPane.PLAIN_MESSAGE,
                    null, FILAS, FILAS[0]);
            if (fila == null) return;

            String assento = (String) JOptionPane.showInputDialog(this,
                    "Setor " + setor + ", Fila " + fila + " — Escolhe o assento:",
                    "Passo 4 — Assento", JOptionPane.PLAIN_MESSAGE,
                    null, ASSENTOS, ASSENTOS[0]);
            if (assento == null) return;

            novos.add(new String[]{
                    jogo[0] + " vs " + jogo[1], jogo[2], categoria, setor, fila, assento
            });
        }

        // Resumo
        StringBuilder resumo = new StringBuilder("Bilhetes emitidos!\n\n");
        resumo.append("Jogo: ").append(jogo[0]).append(" vs ").append(jogo[1]).append("\n");
        resumo.append("Data: ").append(jogo[2]).append("\n");
        resumo.append("Categoria: ").append(categoria).append("\n\n");
        for (int i = 0; i < novos.size(); i++) {
            String[] b = novos.get(i);
            resumo.append("Bilhete ").append(i + 1).append(": ")
                    .append("Setor ").append(b[3])
                    .append(" | Fila ").append(b[4])
                    .append(" | Assento ").append(b[5]).append("\n");
        }
        JOptionPane.showMessageDialog(this, resumo.toString(), "Compra Confirmada ✓", JOptionPane.INFORMATION_MESSAGE);
        bilhetesComprados.addAll(novos);
        recarregarBilhetes();
    }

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
        // b: {jogo, data, categoria, setor, fila, assento}
        boolean vip = b[2].equals("VIP");
        JPanel card = novoCard(84);

        // Badge categoria
        JLabel lCat = new JLabel(b[2], SwingConstants.CENTER) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose(); super.paintComponent(g);
            }
        };
        lCat.setOpaque(false);
        lCat.setBackground(vip ? new Color(160, 120, 0) : new Color(30, 80, 50));
        lCat.setForeground(AdeptoMainView.BRANCO);
        lCat.setFont(new Font("Arial", Font.BOLD, 10));
        lCat.setBounds(16, 8, 50, 18);
        card.add(lCat);

        JLabel lJogo = new JLabel(b[0]);
        lJogo.setFont(new Font("Arial", Font.BOLD, 13));
        lJogo.setForeground(vip ? AdeptoMainView.AMARELO : AdeptoMainView.BRANCO);
        lJogo.setBounds(74, 8, 230, 18);
        card.add(lJogo);

        JLabel lData = new JLabel(b[1]);
        lData.setFont(new Font("Arial", Font.PLAIN, 11));
        lData.setForeground(AdeptoMainView.CINZA_TEXTO);
        lData.setBounds(16, 30, 200, 16);
        card.add(lData);

        JLabel lLugar = new JLabel("Setor " + b[3] + "  |  Fila " + b[4] + "  |  Assento " + b[5]);
        lLugar.setFont(new Font("Arial", Font.PLAIN, 11));
        lLugar.setForeground(AdeptoMainView.CINZA_TEXTO);
        lLugar.setBounds(16, 50, 280, 16);
        card.add(lLugar);

        JLabel lQR = new JLabel("Ver QR ›");
        lQR.setFont(new Font("Arial", Font.BOLD, 11));
        lQR.setForeground(AdeptoMainView.AMARELO);
        lQR.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lQR.setBounds(310, 18, 80, 16);
        lQR.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(null,
                        "[ QR Code ]\n\n" + b[0] + "\n" + b[2] +
                                "\nSetor " + b[3] + " | Fila " + b[4] + " | Assento " + b[5],
                        "QR Code do Bilhete", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        card.add(lQR);

        JLabel lCancelar = new JLabel("Cancelar ›");
        lCancelar.setFont(new Font("Arial", Font.BOLD, 11));
        lCancelar.setForeground(new Color(220, 80, 60));
        lCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lCancelar.setBounds(305, 50, 80, 16);
        lCancelar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int conf = JOptionPane.showConfirmDialog(null,
                        "Cancelar este bilhete?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (conf == JOptionPane.YES_OPTION) {
                    bilhetesComprados.remove(b); recarregarBilhetes();
                }
            }
        });
        card.add(lCancelar);

        return card;
    }
}