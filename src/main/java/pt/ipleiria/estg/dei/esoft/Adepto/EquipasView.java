package pt.ipleiria.estg.dei.esoft.Adepto;

import pt.ipleiria.estg.dei.esoft.SistemaTorneio;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Map;

/**
 * Vista de Equipas do Adepto.
 * Lê equipas e plantéis do SistemaTorneio — sem dados hardcoded.
 * Calcula golos marcados/sofridos e cartões a partir dos jogos e jogadores reais.
 */
public class EquipasView extends AdeptoBaseView {

    private final SistemaTorneio sistema = SistemaTorneio.getInstance();
    private final List<String[]>              equipas  = sistema.getEquipas();
    private final Map<String, List<String[]>> planteis = sistema.getJogadoresPorEquipa();

    public EquipasView() {
        super("Equipas", 460, 640);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        // Percorrer grupos únicos na ordem em que aparecem
        List<String> grupos = sistema.getGruposExistentes();

        if (grupos.isEmpty()) {
            JLabel lVazio = new JLabel("Ainda não há equipas registadas.");
            lVazio.setFont(new Font("Arial", Font.PLAIN, 12));
            lVazio.setForeground(AdeptoMainView.CINZA_TEXTO);
            lVazio.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(lVazio);
            return;
        }

        for (String grupo : grupos) {
            contentPanel.add(secaoTitulo("Grupo " + grupo));
            for (String[] eq : equipas) {
                if (eq[1].equalsIgnoreCase(grupo)) {
                    contentPanel.add(cardEquipa(eq));
                    contentPanel.add(espacamento(8));
                }
            }
        }
    }

    private JPanel cardEquipa(String[] eq) {
        // eq: {nome, grupo, selecionador, numJogadores}
        JPanel card = novoCard(88);

        // Nome
        JLabel lNome = new JLabel(eq[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 15));
        lNome.setForeground(AdeptoMainView.BRANCO);
        lNome.setBounds(16, 10, 200, 24);
        card.add(lNome);

        // Grupo
        JLabel lGrupo = new JLabel("Grupo " + eq[1]);
        lGrupo.setFont(new Font("Arial", Font.PLAIN, 11));
        lGrupo.setForeground(AdeptoMainView.CINZA_TEXTO);
        lGrupo.setBounds(16, 34, 100, 16);
        card.add(lGrupo);

        // Selecionador
        JLabel lSel = new JLabel("Sel: " + eq[2]);
        lSel.setFont(new Font("Arial", Font.PLAIN, 11));
        lSel.setForeground(AdeptoMainView.CINZA_TEXTO);
        lSel.setBounds(16, 52, 220, 16);
        card.add(lSel);


        int[] gmgs = calcularGolos(eq[0]);
        JLabel lStats = new JLabel("Golos Marcados: " + gmgs[0] + "   Sofridos: " + gmgs[1]);
        lStats.setFont(new Font("Arial", Font.PLAIN, 11));
        lStats.setForeground(AdeptoMainView.CINZA_TEXTO);
        lStats.setBounds(180, 30, 240, 16);
        card.add(lStats);

        // Total de jogadores no plantel
        List<String[]> plantel = planteis.get(eq[0]);
        int numJog = (plantel != null) ? plantel.size() : 0;
        JLabel lJog = new JLabel("Plantel: " + numJog + " jogadores");
        lJog.setFont(new Font("Arial", Font.PLAIN, 11));
        lJog.setForeground(AdeptoMainView.CINZA_TEXTO);
        lJog.setBounds(180, 50, 240, 16);
        card.add(lJog);


        if (plantel != null && !plantel.isEmpty()) {
            JLabel lVer = new JLabel("Ver plantel ›");
            lVer.setFont(new Font("Arial", Font.BOLD, 11));
            lVer.setForeground(AdeptoMainView.AMARELO);
            lVer.setCursor(new Cursor(Cursor.HAND_CURSOR));
            lVer.setBounds(294, 54, 100, 16);
            lVer.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    mostrarPlantel(eq[0], plantel);
                }
            });
            card.add(lVer);
        }

        return card;
    }


    private int[] calcularGolos(String nomeEquipa) {
        int gm = 0, gs = 0;
        for (String[] jogo : sistema.getJogos()) {
            if (!jogo[6].equals("TERMINADO")) continue;
            try {
                if (jogo[0].equalsIgnoreCase(nomeEquipa)) {
                    gm += Integer.parseInt(jogo[7]);
                    gs += Integer.parseInt(jogo[8]);
                } else if (jogo[1].equalsIgnoreCase(nomeEquipa)) {
                    gm += Integer.parseInt(jogo[8]);
                    gs += Integer.parseInt(jogo[7]);
                }
            } catch (NumberFormatException ignored) {}
        }
        return new int[]{gm, gs};
    }

    /**
     * Abre dialog com o plantel completo da equipa
     * plantel: {nome, nºcamisola, posição, golos, assist, CA, CV}
     */
    private void mostrarPlantel(String nomeEquipa, List<String[]> plantel) {
        JDialog dialog = new JDialog(this, "Plantel — " + nomeEquipa, true);
        dialog.setSize(400, Math.min(600, plantel.size() * 44 + 80));
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(AdeptoMainView.AZUL_FUNDO);
        p.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Cabeçalho
        JPanel cab = new JPanel(null);
        cab.setBackground(AdeptoMainView.AZUL_CARD);
        cab.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        cab.setPreferredSize(new Dimension(360, 28));
        cab.setAlignmentX(Component.LEFT_ALIGNMENT);
        String[] cabCols = {"Nº", "Nome", "Pos", "G", "A", "CA"};
        int[] cabXs      = {4,    38,     190,   230, 260, 292};
        int[] cabWs      = {30,   148,    36,    28,  28,  28};
        for (int i = 0; i < cabCols.length; i++) {
            JLabel l = new JLabel(cabCols[i], i < 3 ? SwingConstants.LEFT : SwingConstants.CENTER);
            l.setFont(new Font("Arial", Font.BOLD, 10));
            l.setForeground(AdeptoMainView.AMARELO);
            l.setBounds(cabXs[i], 4, cabWs[i], 20);
            cab.add(l);
        }
        p.add(cab);
        p.add(Box.createRigidArea(new Dimension(0, 6)));

        // Linhas de jogadores
        for (String[] jogador : plantel) {
            // {nome, nº, posição, golos, assistências, CA, CV}
            JPanel linha = new JPanel(null);
            linha.setBackground(AdeptoMainView.AZUL_CARD);
            linha.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
            linha.setPreferredSize(new Dimension(360, 36));
            linha.setAlignmentX(Component.LEFT_ALIGNMENT);

            // Nº camisola (índice 1)
            JLabel lNum = new JLabel(jogador.length > 1 ? jogador[1] : "—", SwingConstants.CENTER);
            lNum.setFont(new Font("Arial", Font.BOLD, 12));
            lNum.setForeground(AdeptoMainView.AMARELO);
            lNum.setBounds(4, 8, 30, 20);
            linha.add(lNum);

            // Nome (índice 0)
            JLabel lNome = new JLabel(jogador[0]);
            lNome.setFont(new Font("Arial", Font.PLAIN, 12));
            lNome.setForeground(AdeptoMainView.BRANCO);
            lNome.setBounds(38, 8, 148, 20);
            linha.add(lNome);

            // Posição (índice 2)
            JLabel lPos = new JLabel(jogador.length > 2 ? jogador[2] : "—");
            lPos.setFont(new Font("Arial", Font.PLAIN, 11));
            lPos.setForeground(AdeptoMainView.CINZA_TEXTO);
            lPos.setBounds(190, 8, 36, 20);
            linha.add(lPos);

            // Golos (índice 3)
            JLabel lG = new JLabel(jogador.length > 3 ? jogador[3] : "0", SwingConstants.CENTER);
            lG.setFont(new Font("Arial", Font.BOLD, 11));
            lG.setForeground(AdeptoMainView.AMARELO);
            lG.setBounds(230, 8, 28, 20);
            linha.add(lG);

            // Assistências (índice 4)
            JLabel lA = new JLabel(jogador.length > 4 ? jogador[4] : "0", SwingConstants.CENTER);
            lA.setFont(new Font("Arial", Font.PLAIN, 11));
            lA.setForeground(AdeptoMainView.CINZA_TEXTO);
            lA.setBounds(260, 8, 28, 20);
            linha.add(lA);

            // Cartões amarelos (índice 5)
            JLabel lCA = new JLabel(jogador.length > 5 ? jogador[5] : "0", SwingConstants.CENTER);
            lCA.setFont(new Font("Arial", Font.PLAIN, 11));
            lCA.setForeground(new Color(255, 180, 0));
            lCA.setBounds(292, 8, 28, 20);
            linha.add(lCA);

            p.add(linha);
            p.add(Box.createRigidArea(new Dimension(0, 4)));
        }

        JScrollPane scroll = new JScrollPane(p);
        scroll.setBackground(AdeptoMainView.AZUL_FUNDO);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AdeptoMainView.AZUL_FUNDO);
        dialog.add(scroll);
        dialog.setVisible(true);
    }
}