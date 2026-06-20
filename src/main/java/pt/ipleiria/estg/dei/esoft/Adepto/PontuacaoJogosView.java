package pt.ipleiria.estg.dei.esoft.Adepto;

import pt.ipleiria.estg.dei.esoft.SistemaTorneio;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Vista de Pontuação & Jogos do Adepto.
 * Lê os jogos diretamente do SistemaTorneio — sem dados hardcoded.
 */
public class PontuacaoJogosView extends AdeptoBaseView {

    private final List<String[]> jogos = SistemaTorneio.getInstance().getJogos();

    public PontuacaoJogosView() {
        super("Pontuação & Jogos", 460, 640);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        // Agrupar por fase: primeiro os jogos de "Fase de Grupos", depois os de "Eliminatórias"
        // Como os jogos no Singleton não têm fase explícita, usamos o estado e a ordem
        // jogos TERMINADOS ou EM CURSO = já em curso; AGENDADOS = próximos
        boolean algumTerminado = false;
        boolean algumAgendado  = false;
        for (String[] j : jogos) {
            if (j[6].equals("TERMINADO") || j[6].equals("EM CURSO")) algumTerminado = true;
            if (j[6].equals("AGENDADO"))                              algumAgendado  = true;
        }

        if (algumTerminado) {
            contentPanel.add(secaoTitulo("Resultados"));
            for (String[] j : jogos) {
                if (j[6].equals("TERMINADO") || j[6].equals("EM CURSO")) {
                    contentPanel.add(cardJogo(j));
                    contentPanel.add(espacamento(8));
                }
            }
        }

        if (algumAgendado) {
            contentPanel.add(secaoTitulo("Próximos Jogos"));
            for (String[] j : jogos) {
                if (j[6].equals("AGENDADO")) {
                    contentPanel.add(cardJogo(j));
                    contentPanel.add(espacamento(8));
                }
            }
        }

        if (jogos.isEmpty()) {
            JLabel lVazio = new JLabel("Ainda não há jogos agendados.");
            lVazio.setFont(new Font("Arial", Font.PLAIN, 12));
            lVazio.setForeground(AdeptoMainView.CINZA_TEXTO);
            lVazio.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(lVazio);
        }
    }

    private JPanel cardJogo(String[] j) {
        // j: {eq1, eq2, data, hora, estádio, árbitro, estado, gCasa, gFora}
        JPanel card = novoCard(88);

        Color badgeFundo, badgeTexto;
        switch (j[6]) {
            case "EM CURSO"  -> { badgeFundo = new Color(220, 80, 60);  badgeTexto = Color.WHITE; }
            case "TERMINADO" -> { badgeFundo = new Color(30, 90, 50);   badgeTexto = new Color(120, 230, 140); }
            default          -> { badgeFundo = new Color(30, 50, 90);   badgeTexto = AdeptoMainView.CINZA_TEXTO; }
        }
        JLabel lBadge = badge(j[6], badgeFundo, badgeTexto);
        lBadge.setBounds(12, 10, 86, 20);
        card.add(lBadge);

        JLabel lInfo = new JLabel(j[2] + "  " + j[3] + "  ·  " + j[4]);
        lInfo.setFont(new Font("Arial", Font.PLAIN, 10));
        lInfo.setForeground(AdeptoMainView.CINZA_TEXTO);
        lInfo.setBounds(108, 12, 260, 18);
        card.add(lInfo);

        JLabel lCasa = new JLabel(j[0], SwingConstants.RIGHT);
        lCasa.setFont(new Font("Arial", Font.BOLD, 14));
        lCasa.setForeground(AdeptoMainView.BRANCO);
        lCasa.setBounds(12, 38, 130, 28);
        card.add(lCasa);

        boolean temResultado = j[6].equals("TERMINADO") || j[6].equals("EM CURSO");
        String resultado = temResultado ? j[7] + " – " + j[8] : "– – –";
        JLabel lResult = new JLabel(resultado, SwingConstants.CENTER);
        lResult.setFont(new Font("Arial", Font.BOLD, 18));
        lResult.setForeground(AdeptoMainView.AMARELO);
        lResult.setBounds(148, 36, 80, 30);
        card.add(lResult);

        JLabel lFora = new JLabel(j[2].isEmpty() ? j[1] : j[1], SwingConstants.LEFT);
        lFora.setFont(new Font("Arial", Font.BOLD, 14));
        lFora.setForeground(AdeptoMainView.BRANCO);
        lFora.setBounds(234, 38, 130, 28);
        card.add(lFora);
        // reatribuição correta
        lFora.setText(j[1]);

        JLabel lArbitro = new JLabel("Árb: " + j[5]);
        lArbitro.setFont(new Font("Arial", Font.PLAIN, 10));
        lArbitro.setForeground(AdeptoMainView.CINZA_TEXTO);
        lArbitro.setBounds(12, 68, 200, 14);
        card.add(lArbitro);

        JLabel lDetalhe = new JLabel("Ver detalhe ›");
        lDetalhe.setFont(new Font("Arial", Font.BOLD, 11));
        lDetalhe.setForeground(AdeptoMainView.AMARELO);
        lDetalhe.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lDetalhe.setBounds(290, 68, 100, 14);
        lDetalhe.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { new DetalheJogoView(j); }
        });
        card.add(lDetalhe);

        return card;
    }
}