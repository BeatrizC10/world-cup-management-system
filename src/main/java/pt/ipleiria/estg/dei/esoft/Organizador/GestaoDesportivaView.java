package pt.ipleiria.estg.dei.esoft.Organizador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Vista de Gestão Desportiva e de Equipas do Organizador.
 */
public class GestaoDesportivaView extends OrganizadorBaseView {

    // {nome, grupo, selecionador, jogadores}
    private final List<String[]> equipas = new ArrayList<>(List.of(
            new String[]{"Portugal",   "A", "Roberto Martínez", "7"},
            new String[]{"Brasil",     "A", "Dorival Júnior",   "7"},
            new String[]{"França",     "B", "Didier Deschamps", "7"},
            new String[]{"Espanha",    "B", "Luis de la Fuente","7"}
    ));

    // {equipaCasa, equipaFora, data, hora, estádio, árbitro, estado}<- ter atencao
    private final List<String[]> jogos = new ArrayList<>(List.of(
            new String[]{"Portugal",  "Brasil",  "22 Jun 2026", "21:00", "Lusail Stadium",   "M. Oliver",    "AGENDADO"},
            new String[]{"França",    "Espanha", "23 Jun 2026", "18:00", "Al Bayt Stadium",  "C. Turpin",    "AGENDADO"},
            new String[]{"Portugal",  "França",  "27 Jun 2026", "21:00", "Education City",   "S. Marciniak", "AGENDADO"}
    ));

    // {nome, cidade, capacidade, disponível}
    private final List<String[]> estadios = new ArrayList<>(List.of(
            new String[]{"Lusail Stadium",   "Lusail",   "89000", "Sim"},
            new String[]{"Al Bayt Stadium",  "Al Khor",  "60000", "Sim"},
            new String[]{"Education City",   "Al Rayyan","45000", "Não"},
            new String[]{"Khalifa Stadium",  "Doha",     "45000", "Sim"}
    ));

    public GestaoDesportivaView() {
        super("Gestão Desportiva e de Equipas", 580, 700);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        // ── Equipas ────────────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Equipas Participantes"));
        contentPanel.add(botaoAdicionar("+ Adicionar Equipa", () -> dialogAdicionarEquipa()));
        contentPanel.add(espacamento(8));

        for (String[] eq : equipas) {
            contentPanel.add(cardEquipa(eq));
            contentPanel.add(espacamento(6));
        }

        // ── Jogos / Calendario de jogos ─────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Calendário de Jogos"));
        contentPanel.add(botaoAdicionar("+ Agendar Jogo", () -> dialogAgendarJogo()));
        contentPanel.add(espacamento(8));

        for (String[] jogo : jogos) {
            contentPanel.add(cardJogo(jogo));
            contentPanel.add(espacamento(6));
        }

        // ── Estadios ───────────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Estádios"));
        contentPanel.add(botaoAdicionar("+ Adicionar Estádio", () -> dialogAdicionarEstadio()));
        contentPanel.add(espacamento(8));

        for (String[] est : estadios) {
            contentPanel.add(cardEstadio(est));
            contentPanel.add(espacamento(6));
        }
    }

    // ── Cards ( Equipa, JOgo e Estadios ) ──────────────────────────────────────────────────────────────

    private JPanel cardEquipa(String[] eq) {
        JPanel card = novoCard(80);

        JLabel lNome = new JLabel(eq[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 14));
        lNome.setForeground(OrganizadorMainView.BRANCO);
        lNome.setBounds(16, 8, 200, 22);
        card.add(lNome);

        JLabel lGrupo = new JLabel("Grupo " + eq[1]);
        lGrupo.setFont(new Font("Arial", Font.PLAIN, 11));
        lGrupo.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lGrupo.setBounds(16, 30, 100, 16);
        card.add(lGrupo);

        JLabel lSel = new JLabel("Sel: " + eq[2]);
        lSel.setFont(new Font("Arial", Font.PLAIN, 11));
        lSel.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lSel.setBounds(16, 48, 250, 16);
        card.add(lSel);

        JLabel lJog = new JLabel(eq[3] + " jogadores");
        lJog.setFont(new Font("Arial", Font.PLAIN, 11));
        lJog.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lJog.setBounds(220, 30, 140, 16);
        card.add(lJog);

        JButton btnEditar = botaoAmarelo("Editar", 360, 12, 110, 26);
        btnEditar.addActionListener(e -> dialogEditarEquipa(eq));
        card.add(btnEditar);

        JButton btnPlantel = botaoAmarelo("Plantel", 360, 42, 110, 26);
        btnPlantel.addActionListener(e -> dialogPlantel(eq));
        card.add(btnPlantel);

        return card;
    }

    private JPanel cardJogo(String[] jogo) {
        JPanel card = novoCard(115);

        // Badge estado
        Color badgeFundo = jogo[6].equals("EM CURSO") ? new Color(220, 80, 60) : new Color(30, 50, 90);
        JLabel lBadge = badge(jogo[6], badgeFundo, OrganizadorMainView.CINZA_TEXTO);
        lBadge.setBounds(12, 8, 80, 20);
        card.add(lBadge);

        JLabel lEquipas = new JLabel(jogo[0] + "  vs  " + jogo[1]);
        lEquipas.setFont(new Font("Arial", Font.BOLD, 14));
        lEquipas.setForeground(OrganizadorMainView.BRANCO);
        lEquipas.setBounds(16, 30, 280, 22);
        card.add(lEquipas);

        JLabel lData = new JLabel(jogo[2] + "  " + jogo[3]);
        lData.setFont(new Font("Arial", Font.PLAIN, 11));
        lData.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lData.setBounds(16, 54, 200, 16);
        card.add(lData);

        JLabel lEst = new JLabel(jogo[4]);
        lEst.setFont(new Font("Arial", Font.PLAIN, 11));
        lEst.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lEst.setBounds(16, 72, 220, 16);
        card.add(lEst);

        JLabel lArb = new JLabel(jogo[5]);
        lArb.setFont(new Font("Arial", Font.PLAIN, 11));
        lArb.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lArb.setBounds(220, 54, 180, 16);
        card.add(lArb);

        JButton btnOcorrencias = botaoAmarelo("Ocorrências", 360, 12, 110, 25);
        btnOcorrencias.addActionListener(e -> dialogOcorrencias(jogo));
        card.add(btnOcorrencias);

        JButton btnEditar = botaoAmarelo("Editar", 360, 42, 110, 25);
        btnEditar.addActionListener(e -> dialogEditarJogo(jogo));
        card.add(btnEditar);

        JButton btnArbitro = botaoAmarelo("Árbitro", 360, 72, 110, 25);
        btnArbitro.addActionListener(e -> dialogAtribuirArbitro(jogo));
        card.add(btnArbitro);

        return card;
    }

    private JPanel cardEstadio(String[] est) {
        JPanel card = novoCard(72);

        JLabel lNome = new JLabel(est[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 13));
        lNome.setForeground(OrganizadorMainView.BRANCO);
        lNome.setBounds(16, 8, 250, 22);
        card.add(lNome);

        JLabel lCidade = new JLabel(est[1]);
        lCidade.setFont(new Font("Arial", Font.PLAIN, 11));
        lCidade.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lCidade.setBounds(16, 30, 180, 16);
        card.add(lCidade);

        JLabel lCap = new JLabel("Cap: " + est[2]);
        lCap.setFont(new Font("Arial", Font.PLAIN, 11));
        lCap.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lCap.setBounds(16, 50, 140, 16);
        card.add(lCap);

        Color dispCor = est[3].equals("Sim") ? new Color(30, 160, 80) : new Color(220, 80, 60);
        JLabel lDisp = new JLabel("● " + (est[3].equals("Sim") ? "Disponível" : "Indisponível"));
        lDisp.setFont(new Font("Arial", Font.BOLD, 11));
        lDisp.setForeground(dispCor);
        lDisp.setBounds(200, 30, 140, 16);
        card.add(lDisp);

        JButton btnEditar = botaoAmarelo("Editar", 360, 22, 110, 28);
        btnEditar.addActionListener(e -> dialogEditarEstadio(est));
        card.add(btnEditar);

        return card;
    }

    // ── Helper botão adicionar ─────────────────────────────────────────────

    private JPanel botaoAdicionar(String texto, Runnable acao) {
        JPanel p = new JPanel(null);
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        p.setPreferredSize(new Dimension(0, 36));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btn = botaoAmarelo(texto, 0, 4, 180, 28);
        btn.addActionListener(e -> acao.run());
        p.add(btn);
        return p;
    }

    // ── Dialogos ──────────────────────────────────────────────────────────

    private void dialogAdicionarEquipa() {
        JDialog d = novoDialog("Adicionar Equipa", 360, 300);
        JPanel p = (JPanel) ((JScrollPane) d.getContentPane().getComponent(0)).getViewport().getView();

        JTextField tfNome = campoTexto("Nome da equipa", 20, 20, 300, 30);
        JTextField tfGrupo = campoTexto("Grupo (A, B, C...)", 20, 70, 140, 30);
        JTextField tfSel = campoTexto("Selecionador", 20, 120, 300, 30);

        p.add(labelCampo("Nome", 20, 5)); p.add(tfNome);
        p.add(labelCampo("Grupo", 20, 55)); p.add(tfGrupo);
        p.add(labelCampo("Selecionador", 20, 105)); p.add(tfSel);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 170, 120, 32);
        btnGuardar.addActionListener(e -> {
            if (!tfNome.getText().isBlank()) {
                equipas.add(new String[]{tfNome.getText(), tfGrupo.getText(), tfSel.getText(), "0"});
                d.dispose();
                recarregar();
            }
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogEditarEquipa(String[] eq) {
        JDialog d = novoDialog("Editar — " + eq[0], 360, 280);
        JPanel p = (JPanel) ((JScrollPane) d.getContentPane().getComponent(0)).getViewport().getView();

        JTextField tfNome = campoTexto(eq[0], 20, 20, 300, 30);
        JTextField tfGrupo = campoTexto(eq[1], 20, 70, 140, 30);
        JTextField tfSel = campoTexto(eq[2], 20, 120, 300, 30);
        tfNome.setText(eq[0]); tfGrupo.setText(eq[1]); tfSel.setText(eq[2]);

        p.add(labelCampo("Nome", 20, 5)); p.add(tfNome);
        p.add(labelCampo("Grupo", 20, 55)); p.add(tfGrupo);
        p.add(labelCampo("Selecionador", 20, 105)); p.add(tfSel);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 165, 120, 32);
        btnGuardar.addActionListener(e -> {
            eq[0] = tfNome.getText(); eq[1] = tfGrupo.getText(); eq[2] = tfSel.getText();
            d.dispose(); recarregar();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogPlantel(String[] eq) {
        JOptionPane.showMessageDialog(this,
                "Gestão do plantel de " + eq[0] + "\n(Funcionalidade a implementar com dados reais)",
                "Plantel — " + eq[0], JOptionPane.INFORMATION_MESSAGE);
    }

    private void dialogAgendarJogo() {
        JDialog d = novoDialog("Agendar Jogo", 400, 380);
        JPanel p = (JPanel) ((JScrollPane) d.getContentPane().getComponent(0)).getViewport().getView();

        JTextField tfCasa  = campoTexto("Equipa Casa", 20, 20, 160, 30);
        JTextField tfFora  = campoTexto("Equipa Fora", 200, 20, 160, 30);
        JTextField tfData  = campoTexto("DD Mmm AAAA", 20, 70, 160, 30);
        JTextField tfHora  = campoTexto("HH:MM", 200, 70, 100, 30);
        JTextField tfEst   = campoTexto("Estádio", 20, 120, 300, 30);
        JTextField tfArb   = campoTexto("Árbitro", 20, 170, 300, 30);

        p.add(labelCampo("Equipa Casa", 20, 5));
        p.add(labelCampo("Equipa Fora", 200, 5));
        p.add(tfCasa); p.add(tfFora);
        p.add(labelCampo("Data", 20, 55));
        p.add(labelCampo("Hora", 200, 55));
        p.add(tfData); p.add(tfHora);
        p.add(labelCampo("Estádio", 20, 105)); p.add(tfEst);
        p.add(labelCampo("Árbitro", 20, 155)); p.add(tfArb);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 220, 120, 32);
        btnGuardar.addActionListener(e -> {
            jogos.add(new String[]{tfCasa.getText(), tfFora.getText(), tfData.getText(),
                    tfHora.getText(), tfEst.getText(), tfArb.getText(), "AGENDADO"});
            d.dispose(); recarregar();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogEditarJogo(String[] jogo) {
        JDialog d = novoDialog("Editar Jogo", 400, 340);
        JPanel p = (JPanel) ((JScrollPane) d.getContentPane().getComponent(0)).getViewport().getView();

        JTextField tfData = campoTexto(jogo[2], 20, 20, 160, 30);
        JTextField tfHora = campoTexto(jogo[3], 200, 20, 100, 30);
        JTextField tfEst  = campoTexto(jogo[4], 20, 70, 300, 30);

        String[] estados = {"AGENDADO", "EM CURSO", "TERMINADO"};
        JComboBox<String> cbEstado = new JComboBox<>(estados);
        cbEstado.setSelectedItem(jogo[6]);
        cbEstado.setBackground(new Color(30, 55, 100));
        cbEstado.setForeground(OrganizadorMainView.BRANCO);
        cbEstado.setBounds(20, 120, 160, 30);

        tfData.setText(jogo[2]); tfHora.setText(jogo[3]); tfEst.setText(jogo[4]);

        p.add(labelCampo("Data", 20, 5));
        p.add(labelCampo("Hora", 200, 5));
        p.add(tfData); p.add(tfHora);
        p.add(labelCampo("Estádio", 20, 55)); p.add(tfEst);
        p.add(labelCampo("Estado", 20, 105)); p.add(cbEstado);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 170, 120, 32);
        btnGuardar.addActionListener(e -> {
            jogo[2] = tfData.getText(); jogo[3] = tfHora.getText();
            jogo[4] = tfEst.getText();  jogo[6] = (String) cbEstado.getSelectedItem();
            d.dispose(); recarregar();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogAtribuirArbitro(String[] jogo) {
        String novoArbitro = JOptionPane.showInputDialog(this,
                "Árbitro para " + jogo[0] + " vs " + jogo[1] + ":",
                jogo[5]);
        if (novoArbitro != null && !novoArbitro.isBlank()) {
            jogo[5] = novoArbitro;
            recarregar();
        }
    }

    private void dialogOcorrencias(String[] jogo) {
        JDialog d = novoDialog("Ocorrências — " + jogo[0] + " vs " + jogo[1], 400, 300);
        JPanel p = (JPanel) ((JScrollPane) d.getContentPane().getComponent(0)).getViewport().getView();

        String[] tipos = {"Golo", "Cartão Amarelo", "Cartão Vermelho", "Substituição"};
        JComboBox<String> cbTipo = new JComboBox<>(tipos);
        cbTipo.setBackground(new Color(30, 55, 100));
        cbTipo.setForeground(OrganizadorMainView.BRANCO);
        cbTipo.setBounds(20, 20, 200, 30);

        JTextField tfJogador = campoTexto("Nome do jogador", 20, 70, 240, 30);
        JTextField tfMinuto  = campoTexto("Minuto (ex: 45)", 280, 70, 80, 30);

        p.add(labelCampo("Tipo", 20, 5)); p.add(cbTipo);
        p.add(labelCampo("Jogador", 20, 55));
        p.add(labelCampo("Minuto", 280, 55));
        p.add(tfJogador); p.add(tfMinuto);

        JButton btnRegistar = botaoAmarelo("Registar", 20, 130, 120, 32);
        btnRegistar.addActionListener(e -> {
            JOptionPane.showMessageDialog(d,
                    "Ocorrência registada!\n" + cbTipo.getSelectedItem() +
                            " — " + tfJogador.getText() + " (" + tfMinuto.getText() + "')",
                    "Registado ✓", JOptionPane.INFORMATION_MESSAGE);
            d.dispose();
        });
        p.add(btnRegistar);
        d.setVisible(true);
    }

    private void dialogAdicionarEstadio() {
        JDialog d = novoDialog("Adicionar Estádio", 380, 300);
        JPanel p = (JPanel) ((JScrollPane) d.getContentPane().getComponent(0)).getViewport().getView();

        JTextField tfNome = campoTexto("Nome do estádio", 20, 20, 300, 30);
        JTextField tfCidade = campoTexto("Cidade", 20, 70, 200, 30);
        JTextField tfCap = campoTexto("Capacidade", 20, 120, 140, 30);

        p.add(labelCampo("Nome", 20, 5)); p.add(tfNome);
        p.add(labelCampo("Cidade", 20, 55)); p.add(tfCidade);
        p.add(labelCampo("Capacidade", 20, 105)); p.add(tfCap);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 170, 120, 32);
        btnGuardar.addActionListener(e -> {
            estadios.add(new String[]{tfNome.getText(), tfCidade.getText(), tfCap.getText(), "Sim"});
            d.dispose(); recarregar();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogEditarEstadio(String[] est) {
        JDialog d = novoDialog("Editar — " + est[0], 380, 280);
        JPanel p = (JPanel) ((JScrollPane) d.getContentPane().getComponent(0)).getViewport().getView();

        JTextField tfCidade = campoTexto(est[1], 20, 20, 200, 30);
        JTextField tfCap    = campoTexto(est[2], 20, 70, 140, 30);
        tfCidade.setText(est[1]); tfCap.setText(est[2]);

        String[] dispOpcoes = {"Sim", "Não"};
        JComboBox<String> cbDisp = new JComboBox<>(dispOpcoes);
        cbDisp.setSelectedItem(est[3]);
        cbDisp.setBackground(new Color(30, 55, 100));
        cbDisp.setForeground(OrganizadorMainView.BRANCO);
        cbDisp.setBounds(20, 120, 120, 30);

        p.add(labelCampo("Cidade", 20, 5)); p.add(tfCidade);
        p.add(labelCampo("Capacidade", 20, 55)); p.add(tfCap);
        p.add(labelCampo("Disponível", 20, 105)); p.add(cbDisp);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 170, 120, 32);
        btnGuardar.addActionListener(e -> {
            est[1] = tfCidade.getText(); est[2] = tfCap.getText();
            est[3] = (String) cbDisp.getSelectedItem();
            d.dispose(); recarregar();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    // ── Utilitários ───────────────────────────────────────────────────────

    private void recarregar() {
        contentPanel.removeAll();
        construirConteudo();
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private JDialog novoDialog(String titulo, int w, int h) {
        JDialog d = new JDialog(this, titulo, true);
        d.setSize(w, h);
        d.setLocationRelativeTo(this);
        d.setResizable(false);

        JPanel p = new JPanel(null);
        p.setBackground(OrganizadorMainView.AZUL_FUNDO);
        p.setPreferredSize(new Dimension(w - 20, h + 50));

        JScrollPane scroll = new JScrollPane(p);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(OrganizadorMainView.AZUL_FUNDO);
        d.add(scroll);
        return d;
    }
}