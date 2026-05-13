package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;

/**
 * Vista de detalhe de um jogo — estatísticas pós-jogo.
 * Só mostra dados completos quando estado = TERMINADO.
 */
public class DetalheJogoView extends AdeptoBaseView {

    private final String[] jogo;

    // {stat, valorCasa, valorFora}
    private static final String[][] STATS = {
            {"Posse de bola",       "58%",  "42%"},
            {"Remates totais",      "14",   "9"},
            {"Remates à baliza",    "6",    "4"},
            {"Passes",              "487",  "312"},
            {"Precisão de passes",  "91%",  "82%"},
            {"Cantos",              "5",    "3"},
            {"Golos",               "2",    "1"},
            {"Cartões amarelos",    "1",    "2"},
            {"Cartões vermelhos",   "0",    "0"},
    };

    // {minuto, jogador, equipa, tipo}
    private static final String[][] EVENTOS = {
            {"23'", "C. Ronaldo",   "Portugal", "Golo"},
            {"45'", "Neymar Jr.",   "Brasil",   "Golo"},
            {"67'", "B. Fernandes", "Portugal", "Golo"},
            {"71'", "G. Jesus",     "Brasil",   "Amarelo"},
            {"88'", "R. Leão",      "Portugal", "Substituição"},
    };

    public DetalheJogoView(String[] jogo) {
        super(jogo[0] + " vs " + jogo[2], 480, 680);
        this.jogo = jogo;

        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        boolean terminado = jogo[6].equals("TERMINADO");

        // ── Placard principal ──────────────────────────────────────────────
        JPanel placard = novoCard(90);

        JLabel lCasa = new JLabel(jogo[0], SwingConstants.RIGHT);
        lCasa.setFont(new Font("Arial", Font.BOLD, 16));
        lCasa.setForeground(AdeptoMainView.BRANCO);
        lCasa.setBounds(12, 28, 140, 34);
        placard.add(lCasa);

        JLabel lResult = new JLabel(jogo[1], SwingConstants.CENTER);
        lResult.setFont(new Font("Arial", Font.BOLD, 22));
        lResult.setForeground(AdeptoMainView.AMARELO);
        lResult.setBounds(152, 25, 80, 40);
        placard.add(lResult);

        JLabel lFora = new JLabel(jogo[2], SwingConstants.LEFT);
        lFora.setFont(new Font("Arial", Font.BOLD, 16));
        lFora.setForeground(AdeptoMainView.BRANCO);
        lFora.setBounds(238, 28, 140, 34);
        placard.add(lFora);

        JLabel lEstadio = new JLabel(jogo[3] + "  ·  " + jogo[4], SwingConstants.CENTER);
        lEstadio.setFont(new Font("Arial", Font.PLAIN, 10));
        lEstadio.setForeground(AdeptoMainView.CINZA_TEXTO);
        lEstadio.setBounds(0, 70, 428, 14);
        placard.add(lEstadio);

        contentPanel.add(placard);
        contentPanel.add(espacamento(12));

        if (!terminado) {
            // Mensagem de jogo ainda não terminado
            JPanel aviso = novoCard(52);
            JLabel lAviso = new JLabel("As estatísticas ficam disponíveis após o apito final.", SwingConstants.CENTER);
            lAviso.setFont(new Font("Arial", Font.PLAIN, 12));
            lAviso.setForeground(AdeptoMainView.CINZA_TEXTO);
            lAviso.setBounds(0, 16, 428, 20);
            aviso.add(lAviso);
            contentPanel.add(aviso);
            return;
        }

        // ── Eventos do jogo ────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Eventos do jogo"));

        JPanel cardEventos = novoCard(EVENTOS.length * 32 + 16);
        int ey = 8;
        for (String[] ev : EVENTOS) {
            JLabel lMin  = new JLabel(ev[0]);
            lMin.setFont(new Font("Arial", Font.BOLD, 12));
            lMin.setForeground(AdeptoMainView.AMARELO);
            lMin.setBounds(12, ey, 32, 22);
            cardEventos.add(lMin);

            JLabel lJog = new JLabel(ev[1] + "  " + ev[3]);
            lJog.setFont(new Font("Arial", Font.PLAIN, 12));
            lJog.setForeground(AdeptoMainView.BRANCO);
            lJog.setBounds(50, ey, 240, 22);
            cardEventos.add(lJog);

            JLabel lEq = new JLabel(ev[2], SwingConstants.RIGHT);
            lEq.setFont(new Font("Arial", Font.PLAIN, 11));
            lEq.setForeground(AdeptoMainView.CINZA_TEXTO);
            lEq.setBounds(296, ey, 120, 22);
            cardEventos.add(lEq);

            ey += 32;
        }
        contentPanel.add(cardEventos);
        contentPanel.add(espacamento(12));

        // ── Estatísticas ───────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Estatísticas"));

        for (String[] s : STATS) {
            contentPanel.add(linhaEstat(s[0], s[1], s[2]));
            contentPanel.add(espacamento(6));
        }
    }

    // Linha de estatística comparativa com barra de progresso
    private JPanel linhaEstat(String nome, String valCasa, String valFora) {
        JPanel p = novoCard(52);

        JLabel lNome = new JLabel(nome, SwingConstants.CENTER);
        lNome.setFont(new Font("Arial", Font.PLAIN, 11));
        lNome.setForeground(AdeptoMainView.CINZA_TEXTO);
        lNome.setBounds(0, 6, 428, 16);
        p.add(lNome);

        JLabel lCasa = new JLabel(valCasa, SwingConstants.LEFT);
        lCasa.setFont(new Font("Arial", Font.BOLD, 13));
        lCasa.setForeground(AdeptoMainView.AMARELO);
        lCasa.setBounds(16, 26, 60, 20);
        p.add(lCasa);

        // Barra proporcional simples
        double numCasa = parseVal(valCasa);
        double numFora = parseVal(valFora);
        double total   = numCasa + numFora;
        int barraTotal = 240;
        int barraCasa  = total > 0 ? (int)((numCasa / total) * barraTotal) : barraTotal / 2;

        JPanel barCasa = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(AdeptoMainView.AMARELO);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 4, 4);
                g2.dispose();
            }
        };
        barCasa.setOpaque(false);
        barCasa.setBounds(82, 32, barraCasa, 8);
        p.add(barCasa);

        JPanel barFora = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(60, 100, 160));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 4, 4);
                g2.dispose();
            }
        };
        barFora.setOpaque(false);
        barFora.setBounds(82 + barraCasa, 32, barraTotal - barraCasa, 8);
        p.add(barFora);

        JLabel lFora = new JLabel(valFora, SwingConstants.RIGHT);
        lFora.setFont(new Font("Arial", Font.BOLD, 13));
        lFora.setForeground(new Color(100, 160, 230));
        lFora.setBounds(352, 26, 60, 20);
        p.add(lFora);

        return p;
    }

    private double parseVal(String v) {
        try { return Double.parseDouble(v.replace("%", "")); }
        catch (NumberFormatException e) { return 0; }
    }
}