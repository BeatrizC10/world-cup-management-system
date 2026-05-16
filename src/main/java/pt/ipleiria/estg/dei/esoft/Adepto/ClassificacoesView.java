package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;

public class ClassificacoesView extends AdeptoBaseView {

    // {equipa, J, V, E, D, GM, GS, Pts, forma}
    private static final String[][] GRUPO_A = {
            {"Portugal",  "3","2","1","0","5","2","7","VVE"},
            {"Brasil",    "3","2","0","1","4","3","6","VDV"},
            {"França",    "3","1","1","1","3","3","4","EVD"},
            {"Marrocos",  "3","0","0","3","1","5","0","DDD"},
    };

    private static final String[][] GRUPO_B = {
            {"Espanha",   "3","3","0","0","7","1","9","VVV"},
            {"Alemanha",  "3","1","1","1","4","4","4","VED"},
            {"Japão",     "3","1","0","2","3","5","3","DVD"},
            {"EUA",       "3","0","1","2","2","6","1","DEE"},
    };

    // Eliminatórias: {equipaCasa, resultado, equipaFora, fase}
    private static final String[][] ELIMINATORIAS = {
            {"Portugal",  "2 – 1", "Espanha",  "Quartos de Final"},
            {"Brasil",    "– – –", "França",   "Quartos de Final"},
            {"Portugal",  "– – –", "Brasil",   "Meia Final"},
    };

    public ClassificacoesView() {
        super("Classificações", 500, 640);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        // Grupo A
        contentPanel.add(secaoTitulo("Grupo A"));
        contentPanel.add(cabecalhoTabela());
        contentPanel.add(espacamento(4));
        for (int i = 0; i < GRUPO_A.length; i++) {
            contentPanel.add(linhaEquipa(GRUPO_A[i], i));
            contentPanel.add(espacamento(4));
        }

        // Grupo B
        contentPanel.add(secaoTitulo("Grupo B"));
        contentPanel.add(cabecalhoTabela());
        contentPanel.add(espacamento(4));
        for (int i = 0; i < GRUPO_B.length; i++) {
            contentPanel.add(linhaEquipa(GRUPO_B[i], i));
            contentPanel.add(espacamento(4));
        }

        // Eliminatórias
        contentPanel.add(secaoTitulo("Eliminatórias"));
        for (String[] e : ELIMINATORIAS) {
            contentPanel.add(cardEliminatoria(e));
            contentPanel.add(espacamento(8));
        }
    }

    private JPanel cabecalhoTabela() {
        JPanel p = new JPanel(null);
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
        p.setPreferredSize(new Dimension(0, 20));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] cols = {"Equipa", "J", "V", "E", "D", "GM", "GS", "DG", "Pts", "Forma"};
        int[]    x    = {10, 155, 185, 210, 235, 262, 290, 318, 348, 385};
        int[]    w    = {140, 28, 28, 28, 28, 28, 28, 28, 35, 55};

        for (int i = 0; i < cols.length; i++) {
            JLabel l = new JLabel(cols[i], i == 0 ? SwingConstants.LEFT : SwingConstants.CENTER);
            l.setFont(new Font("Arial", Font.BOLD, 10));
            l.setForeground(AdeptoMainView.AMARELO);
            l.setBounds(x[i], 0, w[i], 20);
            p.add(l);
        }
        return p;
    }

    private JPanel linhaEquipa(String[] d, int pos) {
        JPanel card = novoCard(42);

        // Posição
        JLabel lPos = new JLabel(String.valueOf(pos + 1), SwingConstants.CENTER);
        lPos.setFont(new Font("Arial", Font.BOLD, 12));
        lPos.setForeground(pos < 2 ? AdeptoMainView.AMARELO : AdeptoMainView.CINZA_TEXTO);
        lPos.setBounds(8, 10, 20, 22);
        card.add(lPos);

        // Nome equipa
        JLabel lNome = new JLabel(d[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 13));
        lNome.setForeground(AdeptoMainView.BRANCO);
        lNome.setBounds(32, 10, 140, 22);
        card.add(lNome);

        // J V E D
        int[] vals = {1, 2, 3, 4};
        int[] xs   = {155, 185, 210, 235};
        for (int i = 0; i < vals.length; i++) {
            JLabel l = new JLabel(d[vals[i]], SwingConstants.CENTER);
            l.setFont(new Font("Arial", Font.PLAIN, 12));
            l.setForeground(AdeptoMainView.CINZA_TEXTO);
            l.setBounds(xs[i], 10, 28, 22);
            card.add(l);
        }
        // GM
        JLabel lGM = new JLabel(d[5], SwingConstants.CENTER);
        lGM.setFont(new Font("Arial", Font.PLAIN, 12));
        lGM.setForeground(AdeptoMainView.CINZA_TEXTO);
        lGM.setBounds(262, 10, 28, 22);
        card.add(lGM);

        // GS
        JLabel lGS = new JLabel(d[6], SwingConstants.CENTER);
        lGS.setFont(new Font("Arial", Font.PLAIN, 12));
        lGS.setForeground(AdeptoMainView.CINZA_TEXTO);
        lGS.setBounds(290, 10, 28, 22);
        card.add(lGS);

        // DG
        int dg = Integer.parseInt(d[5]) - Integer.parseInt(d[6]);
        String dgStr = dg > 0 ? "+" + dg : String.valueOf(dg);
        JLabel lDG = new JLabel(dgStr, SwingConstants.CENTER);
        lDG.setFont(new Font("Arial", Font.PLAIN, 12));
        lDG.setForeground(dg > 0 ? new Color(30, 160, 80) : dg < 0 ? new Color(220, 80, 60) : AdeptoMainView.CINZA_TEXTO);
        lDG.setBounds(318, 10, 28, 22);

        card.add(lDG);

        // Pontos
        JLabel lPts = new JLabel(d[7], SwingConstants.CENTER);
        lPts.setFont(new Font("Arial", Font.BOLD, 14));
        lPts.setForeground(AdeptoMainView.AMARELO);
        lPts.setBounds(348, 10, 35, 22);
        card.add(lPts);

        // Forma
        JLabel lForma = new JLabel(d[8]);
        lForma.setFont(new Font("Arial", Font.PLAIN, 10));
        lForma.setForeground(AdeptoMainView.CINZA_TEXTO);
        lForma.setBounds(395, 10, 55, 22);
        card.add(lForma);

        return card;
    }

    private JPanel cardEliminatoria(String[] e) {
        JPanel card = novoCard(62);

        JLabel lFase = new JLabel(e[3]);
        lFase.setFont(new Font("Arial", Font.PLAIN, 10));
        lFase.setForeground(AdeptoMainView.CINZA_TEXTO);
        lFase.setBounds(12, 8, 200, 14);
        card.add(lFase);

        JLabel lCasa = new JLabel(e[0], SwingConstants.RIGHT);
        lCasa.setFont(new Font("Arial", Font.BOLD, 14));
        lCasa.setForeground(AdeptoMainView.BRANCO);
        lCasa.setBounds(12, 30, 130, 24);
        card.add(lCasa);

        JLabel lRes = new JLabel(e[1], SwingConstants.CENTER);
        lRes.setFont(new Font("Arial", Font.BOLD, 16));
        lRes.setForeground(AdeptoMainView.AMARELO);
        lRes.setBounds(148, 28, 80, 28);
        card.add(lRes);

        JLabel lFora = new JLabel(e[2], SwingConstants.LEFT);
        lFora.setFont(new Font("Arial", Font.BOLD, 14));
        lFora.setForeground(AdeptoMainView.BRANCO);
        lFora.setBounds(234, 30, 130, 24);
        card.add(lFora);

        return card;
    }
}