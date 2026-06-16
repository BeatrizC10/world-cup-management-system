package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map; // RESOLVE: Cannot resolve symbol 'Map'
import pt.ipleiria.estg.dei.esoft.Organizador.SistemaTorneio;
/**
 * BilheteiraView com seleção de categoria (Normal / VIP)
 * Cada bilhete: {jogo, data, categoria, setor, fila, assento}
 */
public class BilheteiraView extends AdeptoBaseView {

  /*  private static final String[][] JOGOS = {
            {"Portugal",   "Marrocos",  "22 Jun  21:00", "Lusail Stadium",  "120", "80",  "250"},
            {"Brasil",     "França",    "23 Jun  18:00", "Al Bayt Stadium", "85",  "80",  "250"},
            {"Espanha",    "Alemanha",  "24 Jun  21:00", "Education City",  "200", "100", "350"},
            {"Inglaterra", "Argentina", "25 Jun  18:00", "Khalifa Stadium", "45",  "90",  "300"},
            // {equipaCasa, equipaFora, data, estádio, lugares, preçoNormal, preçoVIP}
    };*/

    // Ligação dinâmica ao Singleton para sincronização total de dados e preços
    private final List<String[]> jogosDisponiveis = SistemaTorneio.getInstance().getConfiguracoesBilheteira();

    // CORREÇÃO: Mantemos apenas esta definição (removemos a duplicação que causava o erro de scope)
    private final List<String[]> bilhetesComprados = new ArrayList<>();

    private static final String[] SETORES_NORMAL = {"A", "B", "C", "D", "E", "F"};
    private static final String[] SETORES_VIP    = {"VIP-1", "VIP-2", "VIP-3"};
    private static final String[] FILAS          = {"1", "2", "3", "4", "5", "6", "7", "8"};
    private static final String[] ASSENTOS       = {"1","2","3","4","5","6","7","8","9","10"};

    public BilheteiraView() {
        super("Bilheteira", 460, 640);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        contentPanel.add(secaoTitulo("Jogos Disponíveis"));
        for (String[] jogo : jogosDisponiveis) {
            contentPanel.add(cardJogo(jogo));
            contentPanel.add(espacamento(8));
        }
        contentPanel.add(secaoTitulo("Os Meus Bilhetes"));
        mostrarBilhetes();
    }

    private JPanel cardJogo(String[] jogo) {
        JPanel card = novoCard(100);

        // Mapeamento: jogo[0]=Confronto, jogo[1]=Estádio, jogo[2]=Fase, jogo[3]=PreçoN, jogo[4]=PreçoV, jogo[5]=Lotação, jogo[6]=Vendidos
        JLabel lEquipas = new JLabel(jogo[0]);
        lEquipas.setFont(new Font("Arial", Font.BOLD, 14));
        lEquipas.setForeground(AdeptoMainView.BRANCO);
        lEquipas.setBounds(16, 8, 280, 22);
        card.add(lEquipas);

        JLabel lFase = new JLabel(jogo[2]);
        lFase.setFont(new Font("Arial", Font.PLAIN, 11));
        lFase.setForeground(AdeptoMainView.CINZA_TEXTO);
        lFase.setBounds(16, 32, 200, 16);
        card.add(lFase);

        JLabel lEst = new JLabel(jogo[1]);
        lEst.setFont(new Font("Arial", Font.PLAIN, 11));
        lEst.setForeground(AdeptoMainView.CINZA_TEXTO);
        lEst.setBounds(16, 50, 240, 16);
        card.add(lEst);

        JLabel lPrecos = new JLabel("Normal: " + jogo[3] + "€  ·  VIP: " + jogo[4] + "€");
        lPrecos.setFont(new Font("Arial", Font.BOLD, 11));
        lPrecos.setForeground(AdeptoMainView.AMARELO);
        lPrecos.setBounds(16, 68, 260, 16);
        card.add(lPrecos);

        int totalLugares = Integer.parseInt(jogo[5]);
        int vendidos = Integer.parseInt(jogo[6]);
        int livres = totalLugares - vendidos;

        JLabel lLugares = new JLabel(livres + " lugares livres");
        lLugares.setFont(new Font("Arial", Font.PLAIN, 10));
        lLugares.setForeground(AdeptoMainView.CINZA_TEXTO);
        lLugares.setBounds(16, 84, 140, 14);
        card.add(lLugares);

        JButton btnNormal = new JButton("Normal");
        btnNormal.setFont(new Font("Arial", Font.BOLD, 11));
        btnNormal.setBackground(AdeptoMainView.AMARELO);
        btnNormal.setForeground(AdeptoMainView.AZUL_FUNDO);
        btnNormal.setBounds(255, 34, 80, 28);
        btnNormal.addActionListener(e -> iniciarCompra(jogo, "Normal"));
        card.add(btnNormal);

        JButton btnVIP = new JButton("VIP");
        btnVIP.setFont(new Font("Arial", Font.BOLD, 11));
        btnVIP.setBackground(new Color(180, 140, 0));
        btnVIP.setForeground(AdeptoMainView.BRANCO);
        btnVIP.setBounds(345, 34, 52, 28);
        btnVIP.addActionListener(e -> iniciarCompra(jogo, "VIP"));
        card.add(btnVIP);

        return card;
    }

    private void iniciarCompra(String[] jogo, String categoria) {
        int totalLugares = Integer.parseInt(jogo[5]);
        int vendidos = Integer.parseInt(jogo[6]);

        // Validação do Caminho Alternativo 11.1 (Lotação esgotada)
        if (vendidos >= totalLugares) {
            JOptionPane.showMessageDialog(this, "Erro: O estádio ultrapassou a capacidade máxima de lugares disponíveis para este jogo!", "Lotação Esgotada", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String[] opcoes = {"1", "2", "3", "4", "5"};
        String nStr = (String) JOptionPane.showInputDialog(this,
                "Categoria: " + categoria + "  ·  Preço: " + (categoria.equals("VIP") ? jogo[4] : jogo[3]) + "€/bilhete\n\nQuantos bilhetes?",
                "Passo 1 — Nº de Bilhetes", JOptionPane.PLAIN_MESSAGE, null, opcoes, opcoes[0]);
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);

        // Validação do Caminho Alternativo 4.1 & Acumulador do Limite de 5 Bilhetes
        Map<String, Integer> historico = SistemaTorneio.getInstance().getBilhetesCompradosPorJogo();
        int jaComprados = historico.getOrDefault(jogo[0], 0);

        if (jaComprados + n > 5) {
            JOptionPane.showMessageDialog(this, "Erro: Limite excedido! Já adquiriu " + jaComprados + " bilhetes para este jogo. Só pode comprar mais " + (5 - jaComprados) + " no total.", "Limite por Utilizador", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (vendidos + n > totalLugares) {
            JOptionPane.showMessageDialog(this, "Erro: Não existem lugares suficientes disponíveis para essa quantidade de bilhetes!", "Lotação Insuficiente", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String[] setores = categoria.equals("VIP") ? SETORES_VIP : SETORES_NORMAL;
        List<String[]> novos = new ArrayList<>();


        for (int i = 1; i <= n; i++) {
            String setor = (String) JOptionPane.showInputDialog(this,
                    "Bilhete " + i + " de " + n + " — " + categoria + "\nEscolhe o setor:",
                    "Passo 2 — Setor", JOptionPane.PLAIN_MESSAGE, null, setores, setores[0]);
            if (setor == null) return;

            String fila = (String) JOptionPane.showInputDialog(this,
                    "Setor " + setor + " — Escolhe a fila:",
                    "Passo 3 — Fila", JOptionPane.PLAIN_MESSAGE, null, FILAS, FILAS[0]);
            if (fila == null) return;

            // ── FILTRAGEM DINÂMICA DOS ASSENTOS ─────────────────────────────────
            List<String> assentosLivres = new ArrayList<>();

            for (String assentoOriginal : ASSENTOS) {
                boolean ocupado = false;

                // Verificar se já foi escolhido nesta mesma sessão de compra
                for (String[] bAntigo : novos) {
                    if (bAntigo[3].equals(setor) && bAntigo[4].equals(fila) && bAntigo[5].equals(assentoOriginal)) {
                        ocupado = true;
                        break;
                    }
                }

                // Verificar se já foi comprado em sessões anteriores
                if (!ocupado) {
                    for (String[] bComprado : bilhetesComprados) {
                        if (bComprado[0].equals(jogo[0]) && bComprado[3].equals(setor) && bComprado[4].equals(fila) && bComprado[5].equals(assentoOriginal)) {
                            ocupado = true;
                            break;
                        }
                    }
                }

                // Se o assento estiver livre, entra na lista do dropdown
                if (!ocupado) {
                    assentosLivres.add(assentoOriginal);
                }
            }

            // Se por acaso todos os assentos desta fila estiverem cheios
            if (assentosLivres.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Erro: Não existem assentos disponíveis na Fila " + fila + " do Setor " + setor + ". Por favor, selecione outra fila.", "Fila Cheia", JOptionPane.WARNING_MESSAGE);
                i--; // Decrementa o contador para obrigar a repetir este bilhete em segurança
                continue;
            }

            // Converter a lista filtrada para o array que o JOptionPane exige
            String[] dropdownAssentos = assentosLivres.toArray(new String[0]);

            String assento = (String) JOptionPane.showInputDialog(this,
                    "Setor " + setor + ", Fila " + fila + " — Escolhe o assento:",
                    "Passo 4 — Assento", JOptionPane.PLAIN_MESSAGE, null, dropdownAssentos, dropdownAssentos[0]);
            if (assento == null) return;
            // ────────────────────────────────────────────────────────────────────

            novos.add(new String[]{ jogo[0], jogo[2], categoria, setor, fila, assento });
        }
        // Atualizar os contadores de venda em tempo real no repositório partilhado
        jogo[6] = String.valueOf(vendidos + n);
        historico.put(jogo[0], jaComprados + n);

        // Apresentação do bilhete eletrónico estilizado com simulação de código de barras
        for (String[] b : novos) {
            mostrarBilheteEstilizado(b);
        }

        bilhetesComprados.addAll(novos);
        recarregarBilhetes();
    }

    private void mostrarBilheteEstilizado(String[] b) {
        StringBuilder bilhete = new StringBuilder();
        bilhete.append("╔═════════════════════════════════════════════════════╗\n");
        bilhete.append("║            ⚽ BILHETE ELETRÓNICO MUNDIAL 2026 ⚽    ║\n");
        bilhete.append("╠═════════════════════════════════════════════════════╣\n");
        bilhete.append(String.format("║  CONFRONTO: %-38s ║\n", b[0]));
        bilhete.append(String.format("║  FASE:      %-38s ║\n", b[1]));
        bilhete.append(String.format("║  CATEGORIA: %-38s ║\n", b[2]));
        bilhete.append("╠─────────────────────────────────────────────────────╣\n");
        bilhete.append(String.format("║  SETOR: %-5s |  FILA: %-5s |  ASSENTO: %-12s ║\n", b[3], b[4], b[5]));
        bilhete.append("╠─────────────────────────────────────────────────────╣\n");
        bilhete.append("║  CÓDIGO DE BARRAS DIGITAL:                          ║\n");
        bilhete.append("║  ||| | |||| || ||||| ||| |||| || |||| |||| ||| |||  ║\n");
        bilhete.append("║  [2026-" + b[0].substring(0,3).toUpperCase() + "-" + b[3] + b[4] + b[5] + "]                             ║\n");
        bilhete.append("╚═════════════════════════════════════════════════════╝\n");

        JTextArea ta = new JTextArea(bilhete.toString());
        ta.setFont(new Font("Monospaced", Font.PLAIN, 12));
        ta.setEditable(false);
        ta.setBackground(new Color(22, 45, 90));
        ta.setForeground(AdeptoMainView.AMARELO);

        JOptionPane.showMessageDialog(this, new JScrollPane(ta), "Compra Confirmada ✓", JOptionPane.PLAIN_MESSAGE);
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
        boolean vip = b[2].equals("VIP");
        JPanel card = novoCard(84);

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

        JLabel lQR = new JLabel("Ver Bilhete ›");
        lQR.setFont(new Font("Arial", Font.BOLD, 11));
        lQR.setForeground(AdeptoMainView.AMARELO);
        lQR.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lQR.setBounds(310, 18, 80, 16);
        lQR.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                mostrarBilheteEstilizado(b);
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
                    // Repor o lugar livre no Singleton ao cancelar
                    for (String[] jogo : jogosDisponiveis) {
                        if (jogo[0].equals(b[0])) {
                            int v = Integer.parseInt(jogo[6]);
                            jogo[6] = String.valueOf(v - 1);
                            break;
                        }
                    }
                    Map<String, Integer> hist = SistemaTorneio.getInstance().getBilhetesCompradosPorJogo();
                    hist.put(b[0], Math.max(0, hist.getOrDefault(b[0], 0) - 1));

                    bilhetesComprados.remove(b);
                    recarregarBilhetes();
                }
            }
        });
        card.add(lCancelar);

        return card;
    }
}