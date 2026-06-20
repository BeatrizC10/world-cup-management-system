package pt.ipleiria.estg.dei.esoft.Editor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Vista de Resultados & Estatísticas do Editor.
 */
public class EditorResultadosView extends EditorBaseView {

    // {equipaCasa, equipaFora, data, hora, estádio, resultadoCasa, resultadoFora, estado}
    private final List<String[]> jogos = new ArrayList<>(List.of(
            new String[]{"Portugal",  "Brasil",  "22 Jun 2026", "21:00", "Lusail Stadium",  "2", "1", "TERMINADO"},
            new String[]{"França",    "Espanha", "23 Jun 2026", "18:00", "Al Bayt Stadium", "1", "1", "TERMINADO"},
            new String[]{"Portugal",  "França",  "27 Jun 2026", "21:00", "Education City",  "-", "-", "AGENDADO"}
    ));

    // {nome, equipa, posição, golos, assistências, cartõesA, cartõesV}
    private final List<String[]> jogadores = new ArrayList<>(List.of(
            new String[]{"Cristiano Ronaldo", "Portugal",  "AV", "4", "1", "0", "0"},
            new String[]{"K. Mbappé",         "França",    "AV", "3", "2", "1", "0"},
            new String[]{"Vinicius Jr.",       "Brasil",    "EX", "2", "3", "0", "0"},
            new String[]{"B. Fernandes",       "Portugal",  "MC", "1", "3", "1", "0"},
            new String[]{"L. Modrić",          "Croácia",   "MC", "2", "1", "2", "0"}
    ));

    public EditorResultadosView() {
        super("Resultados & Estatísticas", 560, 700);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        // ── Resultados ────────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Resultados dos Jogos"));
        for (String[] jogo : jogos) {
            contentPanel.add(cardJogo(jogo));
            contentPanel.add(espacamento(6));
        }

        // ── Jogadores ─────────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Dados de Jogadores"));
        contentPanel.add(cabecalhoJogadores());
        contentPanel.add(espacamento(4));
        for (String[] j : jogadores) {
            contentPanel.add(linhaJogador(j));
            contentPanel.add(espacamento(4));
        }
        // ── Legenda da Tabela de Jogadores ────────────────────────────────
        contentPanel.add(espacamento(2));

        JLabel lLegenda = new JLabel("Legenda:  G – Golos  |  A – Assistências  |  CS – Clean Sheets  |  C – Cartões");
        lLegenda.setFont(new Font("Arial", Font.ITALIC, 10));
        lLegenda.setForeground(EditorMainView.CINZA_TEXTO);
        lLegenda.setAlignmentX(Component.LEFT_ALIGNMENT);

        lLegenda.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));

        contentPanel.add(lLegenda);
    }


    // ── Cards ──────────────────────────────────────────────────────────────

    private JPanel cardJogo(String[] jogo) {
        boolean terminado = jogo[7].equals("TERMINADO");
        boolean emCurso   = jogo[7].equals("EM CURSO");

        JPanel card = novoCard(100);

        // Badge estado
        Color badgeFundo = emCurso ? new Color(220, 80, 60)
                : terminado ? new Color(30, 90, 50)
                : new Color(30, 50, 90);
        JLabel lBadge = badge(jogo[7], badgeFundo, EditorMainView.CINZA_TEXTO);
        lBadge.setBounds(12, 8, 86, 20);
        card.add(lBadge);

        JLabel lData = new JLabel(jogo[2] + "  " + jogo[3] + "  ·  " + jogo[4]);
        lData.setFont(new Font("Arial", Font.PLAIN, 10));
        lData.setForeground(EditorMainView.CINZA_TEXTO);
        lData.setBounds(108, 10, 280, 16);
        card.add(lData);

        // Equipa 1
        JLabel lCasa = new JLabel(jogo[0], SwingConstants.RIGHT);
        lCasa.setFont(new Font("Arial", Font.BOLD, 14));
        lCasa.setForeground(EditorMainView.BRANCO);
        lCasa.setBounds(12, 36, 140, 24);
        card.add(lCasa);

        // Resultado
        String resultado = terminado || emCurso
                ? jogo[5] + " – " + jogo[6]
                : "– – –";
        JLabel lRes = new JLabel(resultado, SwingConstants.CENTER);
        lRes.setFont(new Font("Arial", Font.BOLD, 18));
        lRes.setForeground(EditorMainView.AMARELO);
        lRes.setBounds(155, 34, 90, 28);
        card.add(lRes);

        // Equipa 2
        JLabel lFora = new JLabel(jogo[1], SwingConstants.LEFT);
        lFora.setFont(new Font("Arial", Font.BOLD, 14));
        lFora.setForeground(EditorMainView.BRANCO);
        lFora.setBounds(250, 36, 140, 24);
        card.add(lFora);

        // Botões
        JButton btnResultado = botaoAmarelo("Resultado", 430, 10, 100, 28);
        btnResultado.addActionListener(e -> dialogEditarResultado(jogo));
        card.add(btnResultado);

        JButton btnStats = botaoAmarelo("Estatísticas", 430, 44, 100, 28);
        btnStats.addActionListener(e -> dialogEditarEstatisticas(jogo));
        card.add(btnStats);

        JButton btnOcorr = botaoAmarelo("Ocorrências", 430, 66, 100, 28);
        btnOcorr.addActionListener(e -> dialogOcorrencias(jogo));
        card.add(btnOcorr);

        return card;
    }

    private JPanel cabecalhoJogadores() {
        JPanel p = new JPanel(null);
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
        p.setPreferredSize(new Dimension(0, 20));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] cols = {"Jogador",  "Equipa", "Pos", "G", "A", "CS", "C"};
        int[]    xs   = {12,          160,       240,   280,  310,  340,  370};
        int[]    ws   = {145,          76,         36,    26,   26,   26,   26};

        for (int i = 0; i < cols.length; i++) {
            JLabel l = new JLabel(cols[i], i < 3 ? SwingConstants.LEFT : SwingConstants.CENTER);
            l.setFont(new Font("Arial", Font.BOLD, 10));
            l.setForeground(EditorMainView.AMARELO);
            l.setBounds(xs[i], 0, ws[i], 20);
            p.add(l);
        }
        return p;
    }

    private JPanel linhaJogador(String[] j) {
        JPanel card = novoCard(42);

        JLabel lNome = new JLabel(j[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 12));
        lNome.setForeground(EditorMainView.BRANCO);
        lNome.setBounds(12, 10, 145, 22);
        card.add(lNome);

        JLabel lEq = new JLabel(j[1]);
        lEq.setFont(new Font("Arial", Font.PLAIN, 11));
        lEq.setForeground(EditorMainView.CINZA_TEXTO);
        lEq.setBounds(160, 10, 76, 22);
        card.add(lEq);

        JLabel lPos = new JLabel(j[2]);
        lPos.setFont(new Font("Arial", Font.PLAIN, 11));
        lPos.setForeground(EditorMainView.CINZA_TEXTO);
        lPos.setBounds(240, 10, 36, 22);
        card.add(lPos);

        // Golos, assist, cartões
        int[] vals = {3, 4, 5, 6};
        int[] xs   = {280, 310, 340, 370};
        for (int i = 0; i < vals.length; i++) {
            JLabel l = new JLabel(j[vals[i]], SwingConstants.CENTER);
            l.setFont(new Font("Arial", Font.BOLD, 12));
            l.setForeground(EditorMainView.AMARELO);
            l.setBounds(xs[i], 10, 26, 22);
            card.add(l);
        }

        JButton btnEditar = botaoAmarelo("Editar", 420, 8, 90, 26);
        btnEditar.addActionListener(e -> dialogEditarJogador(j));
        card.add(btnEditar);

        return card;
    }

    // ── Diálogos ──────────────────────────────────────────────────────────

    private void dialogEditarResultado(String[] jogo) {
        JDialog d = novoDialog("Resultado — " + jogo[0] + " vs " + jogo[1], 380, 280);
        JPanel p = getPainelDialog(d);

        JTextField tfCasa = campoTexto(jogo[5], 20, 20, 80, 34);
        JTextField tfFora = campoTexto(jogo[6], 200, 20, 80, 34);
        tfCasa.setFont(new Font("Arial", Font.BOLD, 18));
        tfCasa.setForeground(EditorMainView.AMARELO);
        tfFora.setFont(new Font("Arial", Font.BOLD, 18));
        tfFora.setForeground(EditorMainView.AMARELO);
        tfCasa.setText(jogo[5]); tfFora.setText(jogo[6]);

        JLabel lVs = new JLabel("–", SwingConstants.CENTER);
        lVs.setFont(new Font("Arial", Font.BOLD, 22));
        lVs.setForeground(EditorMainView.AMARELO);
        lVs.setBounds(110, 18, 80, 38);
        p.add(lVs);

        p.add(labelCampo(jogo[0], 20, 5));
        p.add(labelCampo(jogo[1], 200, 5));
        p.add(tfCasa); p.add(tfFora);

        String[] estados = {"AGENDADO", "EM CURSO", "TERMINADO"};
        JComboBox<String> cbEstado = new JComboBox<>(estados);
        cbEstado.setSelectedItem(jogo[7]);
        cbEstado.setBackground(new Color(30, 55, 100));
        cbEstado.setForeground(EditorMainView.BRANCO);
        cbEstado.setBounds(20, 90, 160, 30);

        p.add(labelCampo("Estado", 20, 75)); p.add(cbEstado);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 140, 120, 32);
        btnGuardar.addActionListener(e -> {
            jogo[5] = tfCasa.getText(); jogo[6] = tfFora.getText();
            jogo[7] = (String) cbEstado.getSelectedItem();
            d.dispose(); recarregar();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogEditarEstatisticas(String[] jogo) {
        JDialog d = novoDialog("Estatísticas — " + jogo[0] + " vs " + jogo[1], 420, 440);
        JPanel p = getPainelDialog(d);

        // Estatísticas: posse, remates, passes, cantos
        String[] labels = {"Posse Equipa 1 (%)", "Posse Equipa 2 (%)", "Remates Equipa 1", "Remates Equipa 2",
                "Passes Equipa 1", "Passes Equipa 2", "Cantos Equipa 1", "Cantos Equipa 2"};
        String[] defaults = {"58", "42", "14", "9", "487", "312", "5", "3"};

        JTextField[] campos = new JTextField[labels.length];
        for (int i = 0; i < labels.length; i++) {
            int col = i % 2;
            int row = i / 2;
            int x = col == 0 ? 20 : 220;
            int y = 20 + row * 60;
            p.add(labelCampo(labels[i], x, y - 14));
            campos[i] = campoTexto(defaults[i], x, y, 160, 30);
            campos[i].setText(defaults[i]);
            p.add(campos[i]);
        }

        JButton btnGuardar = botaoAmarelo("Guardar Estatísticas", 20, 265, 180, 32);
        btnGuardar.addActionListener(e -> {
            JOptionPane.showMessageDialog(d, "Estatísticas guardadas!", "✓", JOptionPane.INFORMATION_MESSAGE);
            d.dispose();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogOcorrencias(String[] jogo) {
        JDialog d = novoDialog("Ocorrências — " + jogo[0] + " vs " + jogo[1], 420, 320);
        JPanel p = getPainelDialog(d);

        String[] tipos = {"⚽ Golo", "🟨 Cartão Amarelo", "🟥 Cartão Vermelho", "🔄 Substituição"};
        JComboBox<String> cbTipo = new JComboBox<>(tipos);
        cbTipo.setBackground(new Color(30, 55, 100));
        cbTipo.setForeground(EditorMainView.BRANCO);
        cbTipo.setBounds(20, 20, 220, 30);

        String[] equipas = {jogo[0], jogo[1]};
        JComboBox<String> cbEquipa = new JComboBox<>(equipas);
        cbEquipa.setBackground(new Color(30, 55, 100));
        cbEquipa.setForeground(EditorMainView.BRANCO);
        cbEquipa.setBounds(260, 20, 120, 30);

        JTextField tfJogador = campoTexto("Nome do jogador", 20, 80, 240, 30);
        JTextField tfMinuto  = campoTexto("Minuto", 280, 80, 80, 30);

        p.add(labelCampo("Tipo de ocorrência", 20, 5));
        p.add(labelCampo("Equipa", 260, 5));
        p.add(cbTipo); p.add(cbEquipa);
        p.add(labelCampo("Jogador", 20, 65));
        p.add(labelCampo("Minuto", 280, 65));
        p.add(tfJogador); p.add(tfMinuto);

        JButton btnRegistar = botaoAmarelo("Registar", 20, 140, 120, 32);
        btnRegistar.addActionListener(e -> {
            JOptionPane.showMessageDialog(d,
                    "Registado: " + cbTipo.getSelectedItem() +
                            "\nJogador: " + tfJogador.getText() +
                            "\nEquipa: " + cbEquipa.getSelectedItem() +
                            "\nMinuto: " + tfMinuto.getText() + "'",
                    "Ocorrência Registada ✓", JOptionPane.INFORMATION_MESSAGE);
            d.dispose();
        });
        p.add(btnRegistar);
        d.setVisible(true);
    }

    private void dialogEditarJogador(String[] j) {
        JDialog d = novoDialog("Editar — " + j[0], 380, 360);
        JPanel p = getPainelDialog(d);

        JTextField tfNome  = campoTexto(j[0], 20, 20, 300, 30); tfNome.setText(j[0]);
        JTextField tfEquipa = campoTexto(j[1], 20, 70, 200, 30); tfEquipa.setText(j[1]);
        JTextField tfPos   = campoTexto(j[2], 240, 70, 80, 30);  tfPos.setText(j[2]);
        JTextField tfGolos = campoTexto(j[3], 20, 130, 60, 30);  tfGolos.setText(j[3]);
        JTextField tfAssist = campoTexto(j[4], 100, 130, 60, 30); tfAssist.setText(j[4]);
        JTextField tfCA    = campoTexto(j[5], 180, 130, 60, 30);  tfCA.setText(j[5]);
        JTextField tfCV    = campoTexto(j[6], 260, 130, 60, 30);  tfCV.setText(j[6]);

        p.add(labelCampo("Nome", 20, 5));          p.add(tfNome);
        p.add(labelCampo("Equipa", 20, 55));        p.add(tfEquipa);
        p.add(labelCampo("Posição", 240, 55));      p.add(tfPos);
        p.add(labelCampo("Golos", 20, 115));
        p.add(labelCampo("Assist.", 100, 115));
        p.add(labelCampo("Cart.A", 180, 115));
        p.add(labelCampo("Cart.V", 260, 115));
        p.add(tfGolos); p.add(tfAssist); p.add(tfCA); p.add(tfCV);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 190, 120, 32);
        btnGuardar.addActionListener(e -> {
            j[0] = tfNome.getText(); j[1] = tfEquipa.getText(); j[2] = tfPos.getText();
            j[3] = tfGolos.getText(); j[4] = tfAssist.getText();
            j[5] = tfCA.getText(); j[6] = tfCV.getText();
            d.dispose(); recarregar();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }
}