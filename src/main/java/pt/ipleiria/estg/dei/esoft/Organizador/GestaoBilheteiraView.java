package pt.ipleiria.estg.dei.esoft.Organizador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Vista de Gestão de Bilheteira do Organizador.
 */
public class GestaoBilheteiraView extends OrganizadorBaseView {

    // {jogo, estádio, fase, preçoNormal, preçoVIP, lugaresTotal, lugaresVendidos} -> ver isto de novo
    //private final List<String[]> configuracoes = new ArrayList<>(List.of(
    //        new String[]{"Portugal vs Brasil",  "Lusail Stadium",  "Fase de Grupos",   "80",  "250", "89000", "12450"},
    //        new String[]{"França vs Espanha",   "Al Bayt Stadium", "Fase de Grupos",   "80",  "250", "60000", "8200"},
    //        new String[]{"Portugal vs França",  "Education City",  "Quartos de Final", "150", "500", "45000", "38900"}
    //));

    // Em vez do array fixo local, fica na instância global partilhada:
    private final List<String[]> configuracoes = SistemaTorneio.getInstance().getConfiguracoesBilheteira();

    public GestaoBilheteiraView() {
        super("Gestão de Bilheteira", 560, 700);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {

        // ── Resumo geral ───────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Resumo Geral"));
        contentPanel.add(cardResumo());
        contentPanel.add(espacamento(8));

        // ── Configuração por jogo ──────────────────────────────────────────
        contentPanel.add(secaoTitulo("Preços e Disponibilidade por Jogo"));
        for (String[] conf : configuracoes) {
            contentPanel.add(cardConfiguracao(conf));
            contentPanel.add(espacamento(8));
        }

        // ── Relatoriaos ────────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Relatórios de Vendas"));
        contentPanel.add(painelRelatorios());
    }

    private JPanel cardResumo() {
        JPanel card = novoCard(90);

        int totalLugares = configuracoes.stream()
                .mapToInt(c -> Integer.parseInt(c[5])).sum();
        int totalVendidos = configuracoes.stream()
                .mapToInt(c -> Integer.parseInt(c[6])).sum();
        int pct = (int) ((totalVendidos / (double) totalLugares) * 100);

        JLabel lTitulo = new JLabel("Total de Bilhetes Vendidos");
        lTitulo.setFont(new Font("Arial", Font.BOLD, 12));
        lTitulo.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lTitulo.setBounds(16, 10, 300, 18);
        card.add(lTitulo);

        JLabel lValor = new JLabel(String.format("%,d", totalVendidos) + " / " + String.format("%,d", totalLugares));
        lValor.setFont(new Font("Arial", Font.BOLD, 20));
        lValor.setForeground(OrganizadorMainView.AMARELO);
        lValor.setBounds(16, 28, 300, 28);
        card.add(lValor);

        // Barra de progresso
        JPanel barFundo = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(30, 50, 90));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                g2.setColor(OrganizadorMainView.AMARELO);
                g2.fillRoundRect(0, 0, (int)(getWidth() * pct / 100.0), getHeight(), 6, 6);
                g2.dispose();
            }
        };
        barFundo.setOpaque(false);
        barFundo.setBounds(16, 62, 380, 12);
        card.add(barFundo);

        JLabel lPct = new JLabel(pct + "% ocupação");
        lPct.setFont(new Font("Arial", Font.PLAIN, 11));
        lPct.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lPct.setBounds(410, 58, 80, 18);
        card.add(lPct);

        return card;
    }

    private JPanel cardConfiguracao(String[] conf) {
        JPanel card = novoCard(110);

        JLabel lJogo = new JLabel(conf[0]);
        lJogo.setFont(new Font("Arial", Font.BOLD, 13));
        lJogo.setForeground(OrganizadorMainView.BRANCO);
        lJogo.setBounds(16, 8, 280, 20);
        card.add(lJogo);

        JLabel lFase = new JLabel(conf[2] + "  · " + conf[1]);
        lFase.setFont(new Font("Arial", Font.PLAIN, 10));
        lFase.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lFase.setBounds(16, 28, 360, 16);
        card.add(lFase);

        // Precos
        JLabel lPrecos = new JLabel("Normal: " + conf[3] + "€     VIP: " + conf[4] + "€");
        lPrecos.setFont(new Font("Arial", Font.PLAIN, 11));
        lPrecos.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lPrecos.setBounds(16, 48, 280, 16);
        card.add(lPrecos);

        // Lugares
        int vendidos = Integer.parseInt(conf[6]);
        int total    = Integer.parseInt(conf[5]);
        int restantes = total - vendidos;
        int pct = (int) ((vendidos / (double) total) * 100);

        JLabel lLugares = new JLabel("Vendidos: " + String.format("%,d", vendidos) +
                " / " + String.format("%,d", total) + "  (" + restantes + " livres)");
        lLugares.setFont(new Font("Arial", Font.PLAIN, 11));
        lLugares.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lLugares.setBounds(16, 66, 340, 16);
        card.add(lLugares);

        // Mini barra
        JPanel barFundo = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(30, 50, 90));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 4, 4);
                Color barCor = pct > 90 ? OrganizadorMainView.VERMELHO :
                        pct > 70 ? new Color(255, 160, 0) : new Color(30, 160, 80);
                g2.setColor(barCor);
                g2.fillRoundRect(0, 0, (int)(getWidth() * pct / 100.0), getHeight(), 4, 4);
                g2.dispose();
            }
        };
        barFundo.setOpaque(false);
        barFundo.setBounds(16, 86, 300, 8);
        card.add(barFundo);

        JLabel lPct = new JLabel(pct + "%");
        lPct.setFont(new Font("Arial", Font.BOLD, 11));
        lPct.setForeground(OrganizadorMainView.AMARELO);
        lPct.setBounds(322, 82, 40, 16);
        card.add(lPct);

        JButton btnEditar = botaoAmarelo("Editar", 380, 16, 90, 28);
        btnEditar.addActionListener(e -> dialogEditarPrecos(conf));
        card.add(btnEditar);

        JButton btnLugares = botaoAmarelo("Lugares", 380, 48, 90, 28);
        btnLugares.addActionListener(e -> dialogGestaLugares(conf));
        card.add(btnLugares);

        return card;
    }

    private JPanel painelRelatorios() {
        JPanel card = novoCard(130);

        JLabel lDesc = new JLabel("Gerar relatório de vendas:");
        lDesc.setFont(new Font("Arial", Font.PLAIN, 12));
        lDesc.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lDesc.setBounds(16, 10, 300, 18);
        card.add(lDesc);

        JButton btnJogo = botaoAmarelo("Por Jogo", 16, 36, 130, 32);
        btnJogo.addActionListener(e -> gerarRelatorio("jogo"));
        card.add(btnJogo);

        JButton btnEst = botaoAmarelo("Por Estádio", 160, 36, 130, 32);
        btnEst.addActionListener(e -> gerarRelatorio("estadio"));
        card.add(btnEst);

        JButton btnFase = botaoAmarelo("Por Fase", 304, 36, 130, 32);
        btnFase.addActionListener(e -> gerarRelatorio("fase"));
        card.add(btnFase);

        JLabel lNota = new JLabel("Os relatórios são exportados em formato de texto.");
        lNota.setFont(new Font("Arial", Font.PLAIN, 10));
        lNota.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lNota.setBounds(16, 82, 400, 16);
        card.add(lNota);

        return card;
    }

    // ── Dialogos ──────────────────────────────────────────────────────────

    private void dialogEditarPrecos(String[] conf) {
        JDialog d = criarDialog("Editar Preços — " + conf[0], 360, 260);
        JPanel p = getPainelDialog(d);

        JTextField tfNormal = campoTexto(conf[3], 20, 20, 120, 30);
        JTextField tfVIP    = campoTexto(conf[4], 180, 20, 120, 30);
        tfNormal.setText(conf[3].replace("€", "").trim());
        tfVIP.setText(conf[4].replace("€", "").trim());

        p.add(labelCampo("Preço Normal (€)", 20, 5));
        p.add(labelCampo("Preço VIP (€)", 180, 5));
        p.add(tfNormal); p.add(tfVIP);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 80, 120, 32);
        btnGuardar.addActionListener(e -> {
            try {
                // Alterado para Integer para eliminar qualquer casa decimal
                int normal = Integer.parseInt(tfNormal.getText().trim());
                int vip = Integer.parseInt(tfVIP.getText().trim());

                // Validação: não podem ser negativos nem zero
                if (normal <= 0 || vip <= 0) {
                    JOptionPane.showMessageDialog(d, "Erro: Os preços não podem ser negativos nem zero!", "Preço Inválido", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Grava como número inteiro puro acompanhado do símbolo do Euro
                conf[3] = normal + " €";
                conf[4] = vip + " €";

                d.dispose(); recarregar();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(d, "Erro: Insira valores numéricos inteiros válidos!", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
            }
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogGestaLugares(String[] conf) {
        JDialog d = criarDialog("Gestão de Lugares — " + conf[0], 380, 260);
        JPanel p = getPainelDialog(d);

        JTextField tfTotal = campoTexto(conf[5], 20, 20, 140, 30);
        tfTotal.setText(conf[5]);

        p.add(labelCampo("Total de Lugares", 20, 5)); p.add(tfTotal);

        JLabel lVendidos = new JLabel("Já vendidos: " + String.format("%,d", Integer.parseInt(conf[6])));
        lVendidos.setFont(new Font("Arial", Font.PLAIN, 12));
        lVendidos.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lVendidos.setBounds(20, 65, 240, 18);
        p.add(lVendidos);

        JLabel lLivres = new JLabel("Livres: " + String.format("%,d",
                Integer.parseInt(conf[5]) - Integer.parseInt(conf[6])));
        lLivres.setFont(new Font("Arial", Font.BOLD, 13));
        lLivres.setForeground(OrganizadorMainView.AMARELO);
        lLivres.setBounds(20, 88, 240, 20);
        p.add(lLivres);

        JButton btnGuardar = botaoAmarelo("Atualizar", 20, 125, 120, 32);
        btnGuardar.addActionListener(e -> {
            try {
                int novoTotal = Integer.parseInt(tfTotal.getText().trim());
                int vendidos = Integer.parseInt(conf[6]);

                // Validação: Lotação total não pode ser inferior aos bilhetes já vendidos
                if (novoTotal < vendidos) {
                    JOptionPane.showMessageDialog(d, "Erro: O total de lugares não pode ser inferior aos já vendidos (" + vendidos + ")!", "Lotação Inválida", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                conf[5] = String.valueOf(novoTotal);
                d.dispose(); recarregar();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(d, "Erro: Insira um número inteiro válido!", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
            }
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void gerarRelatorio(String tipo) {
        StringBuilder sb = new StringBuilder();
        sb.append("══════════════════════════════════\n");
        sb.append("  RELATÓRIO DE VENDAS");
        if (tipo.equals("jogo"))    sb.append(" — POR JOGO\n");
        if (tipo.equals("estadio")) sb.append(" — POR ESTÁDIO\n");
        if (tipo.equals("fase"))    sb.append(" — POR FASE\n");
        sb.append("══════════════════════════════════\n\n");

        for (String[] conf : configuracoes) {
            int vendidos = Integer.parseInt(conf[6]);
            int total    = Integer.parseInt(conf[5]);
            int pct      = (int)((vendidos / (double) total) * 100);
            double receita = vendidos * Integer.parseInt(conf[3]);

            sb.append("▸ ").append(conf[0]).append("\n");
            if (tipo.equals("estadio")) sb.append("  Estádio: ").append(conf[1]).append("\n");
            if (tipo.equals("fase"))    sb.append("  Fase: ").append(conf[2]).append("\n");
            sb.append("  Vendidos: ").append(String.format("%,d", vendidos))
                    .append(" / ").append(String.format("%,d", total))
                    .append(" (").append(pct).append("%)\n");
            sb.append("  Receita estimada: ").append(String.format("%,.0f", receita)).append("€\n\n");
        }

        JTextArea ta = new JTextArea(sb.toString());
        ta.setFont(new Font("Monospaced", Font.PLAIN, 12));
        ta.setEditable(false);
        ta.setBackground(new Color(15, 32, 65));
        ta.setForeground(new Color(200, 200, 200));

        JScrollPane scroll = new JScrollPane(ta);
        scroll.setPreferredSize(new Dimension(420, 300));

        JOptionPane.showMessageDialog(this, scroll, "Relatório de Vendas", JOptionPane.PLAIN_MESSAGE);
    }

    // ── Funcoes Utilitarias ───────────────────────────────────────────────────────

    private void recarregar() {
        contentPanel.removeAll();
        construirConteudo();
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private JDialog criarDialog(String titulo, int w, int h) {
        JDialog d = new JDialog(this, titulo, true);
        d.setSize(w, h);
        d.setLocationRelativeTo(this);
        d.setResizable(false);

        JPanel p = new JPanel(null);
        p.setBackground(OrganizadorMainView.AZUL_FUNDO);
        p.setPreferredSize(new Dimension(w - 20, h + 40));

        JScrollPane scroll = new JScrollPane(p);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(OrganizadorMainView.AZUL_FUNDO);
        d.add(scroll);
        return d;
    }

    private JPanel getPainelDialog(JDialog d) {
        return (JPanel) ((JScrollPane) d.getContentPane().getComponent(0)).getViewport().getView();
    }
}