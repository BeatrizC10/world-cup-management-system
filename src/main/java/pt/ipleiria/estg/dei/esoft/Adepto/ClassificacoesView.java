package pt.ipleiria.estg.dei.esoft.Adepto;

import pt.ipleiria.estg.dei.esoft.SistemaTorneio;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Vista de Classificações do Adepto.
 * Calcula as tabelas de grupo em tempo real a partir dos jogos do SistemaTorneio.
 * Mostra também os jogos eliminatórios (jogos terminados entre equipas de grupos diferentes).
 */
public class ClassificacoesView extends AdeptoBaseView {

    private final SistemaTorneio sistema = SistemaTorneio.getInstance();

    public ClassificacoesView() {
        super("Classificações", 500, 640);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        List<String> grupos = sistema.getGruposExistentes();

        if (grupos.isEmpty()) {
            JLabel lVazio = new JLabel("Ainda não há dados de classificação.");
            lVazio.setFont(new Font("Arial", Font.PLAIN, 12));
            lVazio.setForeground(AdeptoMainView.CINZA_TEXTO);
            lVazio.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(lVazio);
            return;
        }

        // Tabela por grupo
        for (String grupo : grupos) {
            List<String[]> classificacao = sistema.calcularClassificacao(grupo);
            contentPanel.add(secaoTitulo("Grupo " + grupo));
            contentPanel.add(cabecalhoTabela());
            contentPanel.add(espacamento(4));
            for (int i = 0; i < classificacao.size(); i++) {
                contentPanel.add(linhaEquipa(classificacao.get(i), i));
                contentPanel.add(espacamento(4));
            }
        }

        // Eliminatórias: jogos terminados entre equipas de grupos diferentes
        boolean temEliminatorias = false;
        for (String[] jogo : sistema.getJogos()) {
            if (jogo[6].equals("TERMINADO") && saoGruposDiferentes(jogo[0], jogo[1])) {
                if (!temEliminatorias) {
                    contentPanel.add(secaoTitulo("Eliminatórias"));
                    temEliminatorias = true;
                }
                contentPanel.add(cardEliminatoria(jogo));
                contentPanel.add(espacamento(8));
            }
        }
    }

    private boolean saoGruposDiferentes(String eq1, String eq2) {
        String g1 = "", g2 = "";
        for (String[] eq : sistema.getEquipas()) {
            if (eq[0].equalsIgnoreCase(eq1)) g1 = eq[1];
            if (eq[0].equalsIgnoreCase(eq2)) g2 = eq[1];
        }
        return !g1.isEmpty() && !g2.isEmpty() && !g1.equalsIgnoreCase(g2);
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

    /**
     — calculado pelo SistemaTorneio
     */
    private JPanel linhaEquipa(String[] d, int pos) {
        JPanel card = novoCard(42);

        JLabel lPos = new JLabel(String.valueOf(pos + 1), SwingConstants.CENTER);
        lPos.setFont(new Font("Arial", Font.BOLD, 12));
        lPos.setForeground(pos < 2 ? AdeptoMainView.AMARELO : AdeptoMainView.CINZA_TEXTO);
        lPos.setBounds(8, 10, 20, 22);
        card.add(lPos);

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

        JLabel lGM = new JLabel(d[5], SwingConstants.CENTER);
        lGM.setFont(new Font("Arial", Font.PLAIN, 12));
        lGM.setForeground(AdeptoMainView.CINZA_TEXTO);
        lGM.setBounds(262, 10, 28, 22);
        card.add(lGM);

        JLabel lGS = new JLabel(d[6], SwingConstants.CENTER);
        lGS.setFont(new Font("Arial", Font.PLAIN, 12));
        lGS.setForeground(AdeptoMainView.CINZA_TEXTO);
        lGS.setBounds(290, 10, 28, 22);
        card.add(lGS);

        int dg = Integer.parseInt(d[5]) - Integer.parseInt(d[6]);
        String dgStr = dg > 0 ? "+" + dg : String.valueOf(dg);
        JLabel lDG = new JLabel(dgStr, SwingConstants.CENTER);
        lDG.setFont(new Font("Arial", Font.PLAIN, 12));
        lDG.setForeground(dg > 0 ? new Color(30, 160, 80)
                : dg < 0 ? new Color(220, 80, 60)
                : AdeptoMainView.CINZA_TEXTO);
        lDG.setBounds(318, 10, 28, 22);
        card.add(lDG);

        JLabel lPts = new JLabel(d[7], SwingConstants.CENTER);
        lPts.setFont(new Font("Arial", Font.BOLD, 14));
        lPts.setForeground(AdeptoMainView.AMARELO);
        lPts.setBounds(348, 10, 35, 22);
        card.add(lPts);

        JLabel lForma = new JLabel(d[8]);
        lForma.setFont(new Font("Arial", Font.PLAIN, 10));
        lForma.setForeground(AdeptoMainView.CINZA_TEXTO);
        lForma.setBounds(395, 10, 55, 22);
        card.add(lForma);

        return card;
    }

    /**
     * jogo: {eq1, eq2, data, hora, estádio, árbitro, estado, g1, g2}
     */
    private JPanel cardEliminatoria(String[] jogo) {
        JPanel card = novoCard(62);

        JLabel lFase = new JLabel(jogo[2] + "  " + jogo[3]);
        lFase.setFont(new Font("Arial", Font.PLAIN, 10));
        lFase.setForeground(AdeptoMainView.CINZA_TEXTO);
        lFase.setBounds(12, 8, 300, 14);
        card.add(lFase);

        JLabel lCasa = new JLabel(jogo[0], SwingConstants.RIGHT);
        lCasa.setFont(new Font("Arial", Font.BOLD, 14));
        lCasa.setForeground(AdeptoMainView.BRANCO);
        lCasa.setBounds(12, 30, 130, 24);
        card.add(lCasa);

        String resultado = jogo[6].equals("TERMINADO")
                ? jogo[7] + " – " + jogo[8] : "– – –";
        JLabel lRes = new JLabel(resultado, SwingConstants.CENTER);
        lRes.setFont(new Font("Arial", Font.BOLD, 16));
        lRes.setForeground(AdeptoMainView.AMARELO);
        lRes.setBounds(148, 28, 80, 28);
        card.add(lRes);

        JLabel lFora = new JLabel(jogo[1], SwingConstants.LEFT);
        lFora.setFont(new Font("Arial", Font.BOLD, 14));
        lFora.setForeground(AdeptoMainView.BRANCO);
        lFora.setBounds(234, 30, 130, 24);
        card.add(lFora);

        return card;
    }
}