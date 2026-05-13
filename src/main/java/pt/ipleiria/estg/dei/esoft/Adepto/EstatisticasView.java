package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;

public class EstatisticasView extends AdeptoBaseView {

    // {jogador, equipa, golos}
    private static final String[][] MARCADORES = {
            {"C. Ronaldo",    "Portugal", "4"},
            {"K. Mbappé",     "França",   "3"},
            {"Vinicius Jr.",  "Brasil",   "2"},
            {"L. Modrić",     "Croácia",  "2"},
            {"H. Kane",       "Inglaterra","1"},
    };

    // {jogador, equipa, assistencias}
    private static final String[][] ASSISTENCIAS = {
            {"B. Fernandes",  "Portugal", "3"},
            {"L. Messi",      "Argentina","2"},
            {"K. De Bruyne",  "Bélgica",  "2"},
            {"T. Müller",     "Alemanha", "1"},
    };

    // {jogador, equipa, cartoes}
    private static final String[][] CARTOES = {
            {"G. Jesus",      "Brasil",   "2"},
            {"S. Ramos",      "Espanha",  "2"},
            {"A. Rabiot",     "França",   "1"},
            {"D. Luiz",       "Brasil",   "1"},
    };

    // Destaque da jornada
    private static final String DESTAQUE_NOME   = "Cristiano Ronaldo";
    private static final String DESTAQUE_EQUIPA = "Portugal";
    private static final String DESTAQUE_DESC   = "2 golos · 1 assistência · Homem do Jogo";

    public EstatisticasView() {
        super("Estatísticas", 460, 640);

        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {

        // Destaque da jornada
        contentPanel.add(secaoTitulo("Destaque da Jornada"));
        contentPanel.add(cardDestaque());
        contentPanel.add(espacamento(12));

        // Melhores marcadores
        contentPanel.add(secaoTitulo("Melhores Marcadores"));
        contentPanel.add(cabecalho("Jogador", "Equipa", ""));
        contentPanel.add(espacamento(4));
        for (int i = 0; i < MARCADORES.length; i++) {
            contentPanel.add(linhaRanking(MARCADORES[i], i + 1));
            contentPanel.add(espacamento(6));
        }

        // Assistências
        contentPanel.add(secaoTitulo("Assistências"));
        contentPanel.add(cabecalho("Jogador", "Equipa", ""));
        contentPanel.add(espacamento(4));
        for (int i = 0; i < ASSISTENCIAS.length; i++) {
            contentPanel.add(linhaRanking(ASSISTENCIAS[i], i + 1));
            contentPanel.add(espacamento(6));
        }

        // Cartões
        contentPanel.add(secaoTitulo("Mais Cartões"));
        contentPanel.add(cabecalho("Jogador", "Equipa", ""));
        contentPanel.add(espacamento(4));
        for (int i = 0; i < CARTOES.length; i++) {
            contentPanel.add(linhaRanking(CARTOES[i], i + 1));
            contentPanel.add(espacamento(6));
        }
    }

    private JPanel cardDestaque() {
        JPanel card = novoCard(72);

        JLabel lNome = new JLabel("MVP:  " + DESTAQUE_NOME);
        lNome.setFont(new Font("Arial", Font.BOLD, 15));
        lNome.setForeground(AdeptoMainView.AMARELO);
        lNome.setBounds(16, 12, 360, 24);
        card.add(lNome);

        JLabel lEq = new JLabel(DESTAQUE_EQUIPA);
        lEq.setFont(new Font("Arial", Font.PLAIN, 12));
        lEq.setForeground(AdeptoMainView.CINZA_TEXTO);
        lEq.setBounds(16, 36, 200, 16);
        card.add(lEq);

        JLabel lDesc = new JLabel(DESTAQUE_DESC);
        lDesc.setFont(new Font("Arial", Font.PLAIN, 11));
        lDesc.setForeground(AdeptoMainView.CINZA_TEXTO);
        lDesc.setBounds(16, 52, 380, 14);
        card.add(lDesc);

        return card;
    }

    private JPanel cabecalho(String c1, String c2, String c3) {
        JPanel p = new JPanel(null);
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));
        p.setPreferredSize(new Dimension(0, 18));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel l1 = new JLabel(c1); l1.setFont(new Font("Arial", Font.BOLD, 10));
        l1.setForeground(AdeptoMainView.AMARELO); l1.setBounds(36, 0, 160, 18);

        JLabel l2 = new JLabel(c2); l2.setFont(new Font("Arial", Font.BOLD, 10));
        l2.setForeground(AdeptoMainView.AMARELO); l2.setBounds(200, 0, 140, 18);

        JLabel l3 = new JLabel(c3, SwingConstants.RIGHT); l3.setFont(new Font("Arial", Font.BOLD, 10));
        l3.setForeground(AdeptoMainView.AMARELO); l3.setBounds(360, 0, 40, 18);

        p.add(l1); p.add(l2); p.add(l3);
        return p;
    }

    private JPanel linhaRanking(String[] d, int pos) {
        JPanel card = novoCard(42);

        JLabel lPos = new JLabel(String.valueOf(pos), SwingConstants.CENTER);
        lPos.setFont(new Font("Arial", Font.BOLD, 12));
        lPos.setForeground(pos == 1 ? AdeptoMainView.AMARELO : AdeptoMainView.CINZA_TEXTO);
        lPos.setBounds(10, 10, 20, 22);
        card.add(lPos);

        JLabel lNome = new JLabel(d[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 13));
        lNome.setForeground(AdeptoMainView.BRANCO);
        lNome.setBounds(36, 10, 160, 22);
        card.add(lNome);

        JLabel lEq = new JLabel(d[1]);
        lEq.setFont(new Font("Arial", Font.PLAIN, 12));
        lEq.setForeground(AdeptoMainView.CINZA_TEXTO);
        lEq.setBounds(200, 10, 140, 22);
        card.add(lEq);

        JLabel lVal = new JLabel(d[2], SwingConstants.RIGHT);
        lVal.setFont(new Font("Arial", Font.BOLD, 14));
        lVal.setForeground(AdeptoMainView.AMARELO);
        lVal.setBounds(355, 10, 45, 22);
        card.add(lVal);

        return card;
    }
}