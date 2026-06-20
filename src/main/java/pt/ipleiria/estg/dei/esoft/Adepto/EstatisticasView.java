package pt.ipleiria.estg.dei.esoft.Adepto;

import pt.ipleiria.estg.dei.esoft.SistemaTorneio;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Vista de Estatísticas do Adepto.
 * Calcula rankings de marcadores, assistências e cartões
 * directamente a partir dos jogadores do SistemaTorneio.
 */
public class EstatisticasView extends AdeptoBaseView {

    private final SistemaTorneio sistema = SistemaTorneio.getInstance();

    public EstatisticasView() {
        super("Estatísticas", 460, 640);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        List<String[]> todos = sistema.getTodosJogadores();


        if (todos.isEmpty()) {
            JLabel lVazio = new JLabel("Ainda não há dados estatísticos.");
            lVazio.setFont(new Font("Arial", Font.PLAIN, 12));
            lVazio.setForeground(AdeptoMainView.CINZA_TEXTO);
            lVazio.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(lVazio);
            return;
        }

        // ── Destaque: jogador com mais golos ──────────────────────────────
        String[] mvp = todos.stream()
                .max(Comparator.comparingInt(j -> parseI(j[3])))
                .orElse(null);
        if (mvp != null) {
            contentPanel.add(secaoTitulo("Destaque da Jornada"));
            contentPanel.add(cardDestaque(mvp));
            contentPanel.add(espacamento(12));
        }

        // ── Melhores marcadores (top 5, golos > 0) ───────────────────────
        List<String[]> marcadores = new ArrayList<>(todos);
        marcadores.sort((a, b) -> parseI(b[3]) - parseI(a[3]));
        marcadores.removeIf(j -> parseI(j[3]) == 0);
        List<String[]> top5Golos = marcadores.subList(0, Math.min(5, marcadores.size()));

        if (!top5Golos.isEmpty()) {
            contentPanel.add(secaoTitulo("Melhores Marcadores"));
            contentPanel.add(cabecalho("Jogador", "Equipa", "G"));
            contentPanel.add(espacamento(4));
            for (int i = 0; i < top5Golos.size(); i++) {
                String[] j = top5Golos.get(i);
                contentPanel.add(linhaRanking(
                        new String[]{j[0], j[7], j[3]}, i + 1));
                contentPanel.add(espacamento(6));
            }
        }

        // ── Melhores assistências (top 5, assist > 0) ────────────────────
        List<String[]> assists = new ArrayList<>(todos);
        assists.sort((a, b) -> parseI(b[4]) - parseI(a[4]));
        assists.removeIf(j -> parseI(j[4]) == 0);
        List<String[]> top5Assist = assists.subList(0, Math.min(5, assists.size()));

        if (!top5Assist.isEmpty()) {
            contentPanel.add(secaoTitulo("Assistências"));
            contentPanel.add(cabecalho("Jogador", "Equipa", "A"));
            contentPanel.add(espacamento(4));
            for (int i = 0; i < top5Assist.size(); i++) {
                String[] j = top5Assist.get(i);
                contentPanel.add(linhaRanking(
                        new String[]{j[0], j[7], j[4]}, i + 1));
                contentPanel.add(espacamento(6));
            }
        }

        // ── Mais cartões (top 5, CA > 0) ─────────────────────────────────
        List<String[]> cartoes = new ArrayList<>(todos);
        cartoes.sort((a, b) -> parseI(b[5]) - parseI(a[5]));
        cartoes.removeIf(j -> parseI(j[5]) == 0);
        List<String[]> top5CA = cartoes.subList(0, Math.min(5, cartoes.size()));

        if (!top5CA.isEmpty()) {
            contentPanel.add(secaoTitulo("Mais Cartões Amarelos"));
            contentPanel.add(cabecalho("Jogador", "Equipa", "CA"));
            contentPanel.add(espacamento(4));
            for (int i = 0; i < top5CA.size(); i++) {
                String[] j = top5CA.get(i);
                contentPanel.add(linhaRanking(
                        new String[]{j[0], j[7], j[5]}, i + 1));
                contentPanel.add(espacamento(6));
            }
        }

        // ── Estatísticas por equipa (golos marcados/sofridos por equipa) ──
        contentPanel.add(secaoTitulo("Estatísticas por Equipa"));
        contentPanel.add(cabecalhoEquipas());
        contentPanel.add(espacamento(4));
        for (String[] eq : sistema.getEquipas()) {
            contentPanel.add(linhaEquipa(eq));
            contentPanel.add(espacamento(6));
        }
    }

    // ── Helpers de UI ─────────────────────────────────────────────────────

    private JPanel cardDestaque(String[] j) {
        // j: {nome, nº, posição, golos, assist, CA, CV, nomeEquipa}
        JPanel card = novoCard(72);

        JLabel lNome = new JLabel("MVP:  " + j[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 15));
        lNome.setForeground(AdeptoMainView.AMARELO);
        lNome.setBounds(16, 12, 360, 24);
        card.add(lNome);

        JLabel lEq = new JLabel(j[7]);
        lEq.setFont(new Font("Arial", Font.PLAIN, 12));
        lEq.setForeground(AdeptoMainView.CINZA_TEXTO);
        lEq.setBounds(16, 36, 200, 16);
        card.add(lEq);

        JLabel lDesc = new JLabel(
                j[3] + " golos · " + j[4] + " assistências · " + j[5] + " cartões amarelos");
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

        JLabel l1 = new JLabel(c1);
        l1.setFont(new Font("Arial", Font.BOLD, 10));
        l1.setForeground(AdeptoMainView.AMARELO);
        l1.setBounds(36, 0, 160, 18);

        JLabel l2 = new JLabel(c2);
        l2.setFont(new Font("Arial", Font.BOLD, 10));
        l2.setForeground(AdeptoMainView.AMARELO);
        l2.setBounds(200, 0, 140, 18);

        JLabel l3 = new JLabel(c3, SwingConstants.RIGHT);
        l3.setFont(new Font("Arial", Font.BOLD, 10));
        l3.setForeground(AdeptoMainView.AMARELO);
        l3.setBounds(360, 0, 40, 18);

        p.add(l1); p.add(l2); p.add(l3);
        return p;
    }

    private JPanel cabecalhoEquipas() {
        JPanel p = new JPanel(null);
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));
        p.setPreferredSize(new Dimension(0, 18));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] cols = {"Equipa", "GM", "GS", "DG", "Jogadores"};
        int[]    xs   = {10, 150, 195, 240, 300};
        int[]    ws   = {135, 40, 40, 40, 80};

        for (int i = 0; i < cols.length; i++) {
            JLabel l = new JLabel(cols[i],
                    i == 0 ? SwingConstants.LEFT : SwingConstants.CENTER);
            l.setFont(new Font("Arial", Font.BOLD, 10));
            l.setForeground(AdeptoMainView.AMARELO);
            l.setBounds(xs[i], 0, ws[i], 18);
            p.add(l);
        }
        return p;
    }

    /** d: {nome, valor} para ranking */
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

    /** eq: {nome, grupo, selecionador, numJogadores} — calcula GM/GS dos jogos */
    private JPanel linhaEquipa(String[] eq) {
        JPanel card = novoCard(42);

        // Calcular GM / GS dos jogos terminados
        int gm = 0, gs = 0;
        for (String[] jogo : sistema.getJogos()) {
            if (!jogo[6].equals("TERMINADO")) continue;
            try {
                if (jogo[0].equalsIgnoreCase(eq[0])) {
                    gm += Integer.parseInt(jogo[7]);
                    gs += Integer.parseInt(jogo[8]);
                } else if (jogo[1].equalsIgnoreCase(eq[0])) {
                    gm += Integer.parseInt(jogo[8]);
                    gs += Integer.parseInt(jogo[7]);
                }
            } catch (NumberFormatException ignored) {}
        }

        List<String[]> plantel = sistema.getJogadoresPorEquipa().get(eq[0]);
        int numJog = (plantel != null) ? plantel.size() : 0;
        int dg = gm - gs;

        JLabel lNome = new JLabel(eq[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 13));
        lNome.setForeground(AdeptoMainView.BRANCO);
        lNome.setBounds(10, 10, 135, 22);
        card.add(lNome);

        JLabel lGM = new JLabel(String.valueOf(gm), SwingConstants.CENTER);
        lGM.setFont(new Font("Arial", Font.PLAIN, 12));
        lGM.setForeground(AdeptoMainView.CINZA_TEXTO);
        lGM.setBounds(150, 10, 40, 22);
        card.add(lGM);

        JLabel lGS = new JLabel(String.valueOf(gs), SwingConstants.CENTER);
        lGS.setFont(new Font("Arial", Font.PLAIN, 12));
        lGS.setForeground(AdeptoMainView.CINZA_TEXTO);
        lGS.setBounds(195, 10, 40, 22);
        card.add(lGS);

        JLabel lDG = new JLabel((dg > 0 ? "+" : "") + dg, SwingConstants.CENTER);
        lDG.setFont(new Font("Arial", Font.BOLD, 12));
        lDG.setForeground(dg > 0 ? new Color(30, 160, 80)
                : dg < 0 ? new Color(220, 80, 60)
                : AdeptoMainView.CINZA_TEXTO);
        lDG.setBounds(240, 10, 40, 22);
        card.add(lDG);

        JLabel lJog = new JLabel(String.valueOf(numJog), SwingConstants.CENTER);
        lJog.setFont(new Font("Arial", Font.PLAIN, 12));
        lJog.setForeground(AdeptoMainView.CINZA_TEXTO);
        lJog.setBounds(300, 10, 80, 22);
        card.add(lJog);

        return card;
    }

    private int parseI(String s) {
        try { return Integer.parseInt(s); }
        catch (NumberFormatException e) { return 0; }
    }
}