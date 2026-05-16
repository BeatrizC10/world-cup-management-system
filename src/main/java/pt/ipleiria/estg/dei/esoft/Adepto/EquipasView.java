package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EquipasView extends AdeptoBaseView {

    // {nome, grupo, selecionador, golos, sofridos, cartões}
    private static final String[][] EQUIPAS = {
            {"Portugal",   "A", "Roberto Martínez", "5", "2", "3"},
            {"Brasil",     "A", "Dorival Júnior",   "4", "3", "2"},
            {"França",     "A", "Didier Deschamps", "3", "3", "4"},
            {"Marrocos",   "A", "Walid Regragui",   "1", "5", "5"},
            {"Espanha",    "B", "Luis de la Fuente","7", "1", "1"},
            {"Alemanha",   "B", "Julian Nagelsmann","4", "4", "3"},
            {"Japão",      "B", "Hajime Moriyasu",  "3", "5", "2"},
            {"EUA",        "B", "Gregg Berhalter",  "2", "6", "4"},
    };

    // Plantel simplificado por equipa (apenas Portugal como exemplo)
    private static final String[][] PLANTEL_PORTUGAL = {
            {"1",  "Diogo Costa",     "GR"},
            {"5",  "Rúben Dias",      "DC"},
            {"20", "João Cancelo",    "LD"},
            {"8",  "Bruno Fernandes", "MC"},
            {"10", "Bernardo Silva",  "MC"},
            {"7",  "Cristiano Ronaldo","AV"},
            {"17", "Rafael Leão",     "EX"},
    };

    public EquipasView() {
        super("Equipas", 460, 640);
        construirConteudo();
        setVisible(true);

    }

    @Override
    protected void construirConteudo() {
        contentPanel.add(secaoTitulo("Grupo A"));
        for (String[] eq : EQUIPAS) {
            if (eq[1].equals("A")) {
                contentPanel.add(cardEquipa(eq));
                contentPanel.add(espacamento(8));
            }
        }

        contentPanel.add(secaoTitulo("Grupo B"));
        for (String[] eq : EQUIPAS) {
            if (eq[1].equals("B")) {
                contentPanel.add(cardEquipa(eq));
                contentPanel.add(espacamento(8));
            }
        }
    }

    private JPanel cardEquipa(String[] eq) {
        JPanel card = novoCard(88);

        // Nome da equipa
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

        // Stats
        JLabel lStats = new JLabel("Golos Marcados:" + eq[3] + "   Golos Sofridos:" + eq[4]);
        lStats.setFont(new Font("Arial", Font.PLAIN, 11));
        lStats.setForeground(AdeptoMainView.CINZA_TEXTO);
        lStats.setBounds(180, 30, 240, 16);

        JLabel lStats2 = new JLabel("Assistencias:" + eq[5]);
        lStats2.setFont(new Font("Arial", Font.PLAIN, 11));
        lStats2.setForeground(AdeptoMainView.CINZA_TEXTO);
        lStats2.setBounds(180, 50, 240, 16);



        card.add(lStats);
        card.add(lStats2);


        // Ver plantel (apenas Portugal como demo)
        if (eq[0].equals("Portugal")) {
            JLabel lVer = new JLabel("Ver plantel ›");
            lVer.setFont(new Font("Arial", Font.BOLD, 11));
            lVer.setForeground(AdeptoMainView.AMARELO);
            lVer.setCursor(new Cursor(Cursor.HAND_CURSOR));
            lVer.setBounds(294, 54, 100, 16);
            lVer.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    mostrarPlantel();
                }
            });
            card.add(lVer);
        }

        return card;
    }

    private void mostrarPlantel() {
        JDialog dialog = new JDialog(this, "Plantel — Portugal", true);
        dialog.setSize(360, 380);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(AdeptoMainView.AZUL_FUNDO);
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        for (String[] jogador : PLANTEL_PORTUGAL) {
            JPanel linha = new JPanel(null);
            linha.setBackground(AdeptoMainView.AZUL_CARD);
            linha.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
            linha.setPreferredSize(new Dimension(320, 36));
            linha.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel lNum = new JLabel(jogador[0], SwingConstants.CENTER);
            lNum.setFont(new Font("Arial", Font.BOLD, 12));
            lNum.setForeground(AdeptoMainView.AMARELO);
            lNum.setBounds(8, 8, 30, 20);
            linha.add(lNum);

            JLabel lNome = new JLabel(jogador[1]);
            lNome.setFont(new Font("Arial", Font.PLAIN, 13));
            lNome.setForeground(AdeptoMainView.BRANCO);
            lNome.setBounds(46, 8, 100, 20);
            linha.add(lNome);

            JLabel lPos = new JLabel(jogador[2], SwingConstants.RIGHT);
            lPos.setFont(new Font("Arial", Font.PLAIN, 11));
            lPos.setForeground(AdeptoMainView.CINZA_TEXTO);
            lPos.setBounds(200, 8, 70, 20);
            linha.add(lPos);

            p.add(linha);
            p.add(Box.createRigidArea(new Dimension(0, 6)));
        }

        dialog.add(new JScrollPane(p));
        dialog.setVisible(true);
    }
}