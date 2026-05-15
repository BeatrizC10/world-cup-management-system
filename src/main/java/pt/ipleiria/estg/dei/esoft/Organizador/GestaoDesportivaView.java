package pt.ipleiria.estg.dei.esoft.Organizador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * GestaoDesportivaView — Equipas e Estádios.
 * (A gestão de jogos, resultados e ocorrências foi movida para GestaoJogosView.)
 */
public class GestaoDesportivaView extends OrganizadorBaseView {

    // {nome, grupo, selecionador, jogadores}
    private final List<String[]> equipas = new ArrayList<>(List.of(
            new String[]{"Portugal",   "A", "Roberto Martínez", "7"},
            new String[]{"Brasil",     "A", "Dorival Júnior",   "7"},
            new String[]{"França",     "B", "Didier Deschamps", "7"},
            new String[]{"Espanha",    "B", "Luis de la Fuente","7"}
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
        contentPanel.add(painelAcoesEquipas());
        contentPanel.add(espacamento(8));

        for (String[] eq : equipas) {
            contentPanel.add(cardEquipa(eq));
            contentPanel.add(espacamento(6));
        }

        // ── Estádios ──────────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Estádios"));
        contentPanel.add(botaoAdicionar("+ Adicionar Estádio", this::dialogAdicionarEstadio));
        contentPanel.add(espacamento(8));

        for (String[] est : estadios) {
            contentPanel.add(cardEstadio(est));
            contentPanel.add(espacamento(6));
        }
    }

    // ── Painel de ações das equipas ───────────────────────────────────────

    private JPanel painelAcoesEquipas() {
        JPanel p = new JPanel(null);
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        p.setPreferredSize(new Dimension(0, 36));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnAdd = botaoAmarelo("+ Adicionar Equipa", 0, 4, 160, 28);
        btnAdd.addActionListener(e -> dialogAdicionarEquipa());
        p.add(btnAdd);

        JButton btnImport = botaoAmarelo("→ Importar CSV", 168, 4, 130, 28);
        btnImport.addActionListener(e -> importarEquipasFicheiro());
        p.add(btnImport);

        return p;
    }

    private JPanel botaoAdicionar(String texto, Runnable acao) {
        JPanel p = new JPanel(null);
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        p.setPreferredSize(new Dimension(0, 36));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton btn = botaoAmarelo(texto, 0, 4, 160, 28);
        btn.addActionListener(e -> acao.run());
        p.add(btn);
        return p;
    }

    // ── Cards ──────────────────────────────────────────────────────────────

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
        lGrupo.setBounds(16, 32, 100, 16);
        card.add(lGrupo);

        JLabel lJog = new JLabel(eq[3] + " jogadores");
        lJog.setFont(new Font("Arial", Font.PLAIN, 11));
        lJog.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lJog.setBounds(200, 32, 140, 16);
        card.add(lJog);

        JLabel lSel = new JLabel("Sel: " + eq[2]);
        lSel.setFont(new Font("Arial", Font.PLAIN, 11));
        lSel.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lSel.setBounds(16, 52, 280, 16);
        card.add(lSel);

        JButton btnEditar = botaoAmarelo("Editar", 380, 8, 80, 26);
        btnEditar.addActionListener(e -> dialogEditarEquipa(eq));
        card.add(btnEditar);

        JButton btnPlantel = botaoAmarelo("Plantel", 380, 38, 80, 26);
        btnPlantel.addActionListener(e -> dialogPlantel(eq));
        card.add(btnPlantel);

        JButton btnEliminar = botaoVermelho("X", 470, 8, 44, 56);
        btnEliminar.addActionListener(e -> {
            int conf = JOptionPane.showConfirmDialog(this,
                    "Eliminar a equipa \"" + eq[0] + "\"?",
                    "Confirmar Eliminação", JOptionPane.YES_NO_OPTION);
            if (conf == JOptionPane.YES_OPTION) { equipas.remove(eq); recarregar(); }
        });
        card.add(btnEliminar);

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

        JButton btnEditar = botaoAmarelo("Editar", 380, 22, 80, 28);
        btnEditar.addActionListener(e -> dialogEditarEstadio(est));
        card.add(btnEditar);

        JButton btnEliminar = botaoVermelho("X", 470, 22, 44, 28);
        btnEliminar.addActionListener(e -> {
            int conf = JOptionPane.showConfirmDialog(this,
                    "Eliminar o estádio \"" + est[0] + "\"?",
                    "Confirmar Eliminação", JOptionPane.YES_NO_OPTION);
            if (conf == JOptionPane.YES_OPTION) { estadios.remove(est); recarregar(); }
        });
        card.add(btnEliminar);

        return card;
    }

    // ── Diálogos de Equipas ───────────────────────────────────────────────

    private void importarEquipasFicheiro() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Importar equipas (CSV)");
        fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("CSV", "csv"));
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try (BufferedReader br = new BufferedReader(new FileReader(fc.getSelectedFile()))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] campos = linha.split(",");
                if (campos.length >= 3) {
                    equipas.add(new String[]{
                            campos[0].trim(), campos[1].trim(), campos[2].trim(),
                            campos.length > 3 ? campos[3].trim() : "0"
                    });
                }
            }
            recarregar();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao ler o ficheiro.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void dialogAdicionarEquipa() {
        JDialog d = novoDialog("Adicionar Equipa", 380, 280);
        JPanel p = getPainel(d);

        JTextField tfNome  = campoTexto("Nome da equipa", 20, 20, 300, 30);
        JTextField tfGrupo = campoTexto("Grupo (ex: A)", 20, 70, 140, 30);
        JTextField tfSel   = campoTexto("Selecionador",  20, 120, 300, 30);

        p.add(labelCampo("Nome", 20, 5));          p.add(tfNome);
        p.add(labelCampo("Grupo", 20, 55));         p.add(tfGrupo);
        p.add(labelCampo("Selecionador", 20, 105)); p.add(tfSel);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 165, 120, 32);
        btnGuardar.addActionListener(e -> {
            if (tfNome.getText().isBlank()) return;
            equipas.add(new String[]{tfNome.getText(), tfGrupo.getText(), tfSel.getText(), "0"});
            d.dispose(); recarregar();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogEditarEquipa(String[] eq) {
        JDialog d = novoDialog("Editar — " + eq[0], 380, 280);
        JPanel p = getPainel(d);

        JTextField tfNome  = campoTexto(eq[0], 20, 20, 300, 30); tfNome.setText(eq[0]);
        JTextField tfGrupo = campoTexto(eq[1], 20, 70, 140, 30); tfGrupo.setText(eq[1]);
        JTextField tfSel   = campoTexto(eq[2], 20, 120, 300, 30); tfSel.setText(eq[2]);

        p.add(labelCampo("Nome", 20, 5));          p.add(tfNome);
        p.add(labelCampo("Grupo", 20, 55));         p.add(tfGrupo);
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
                "Gestão do plantel de " + eq[0] + "\n(A implementar com dados reais)",
                "Plantel — " + eq[0], JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Diálogos de Estádios ──────────────────────────────────────────────

    private void dialogAdicionarEstadio() {
        JDialog d = novoDialog("Adicionar Estádio", 380, 300);
        JPanel p = getPainel(d);

        JTextField tfNome   = campoTexto("Nome", 20, 20, 300, 30);
        JTextField tfCidade = campoTexto("Cidade", 20, 70, 200, 30);
        JTextField tfCap    = campoTexto("Capacidade", 20, 120, 140, 30);

        p.add(labelCampo("Nome", 20, 5));       p.add(tfNome);
        p.add(labelCampo("Cidade", 20, 55));    p.add(tfCidade);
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
        JPanel p = getPainel(d);

        JTextField tfCidade = campoTexto(est[1], 20, 20, 200, 30); tfCidade.setText(est[1]);
        JTextField tfCap    = campoTexto(est[2], 20, 70, 140, 30); tfCap.setText(est[2]);

        String[] dispOpc = {"Sim", "Não"};
        JComboBox<String> cbDisp = new JComboBox<>(dispOpc);
        cbDisp.setSelectedItem(est[3]);
        cbDisp.setBackground(new Color(30, 55, 100));
        cbDisp.setForeground(OrganizadorMainView.BRANCO);
        cbDisp.setBounds(20, 120, 120, 30);

        p.add(labelCampo("Cidade", 20, 5));    p.add(tfCidade);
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
        d.setSize(w, h); d.setLocationRelativeTo(this); d.setResizable(false);
        JPanel p = new JPanel(null);
        p.setBackground(OrganizadorMainView.AZUL_FUNDO);
        p.setPreferredSize(new Dimension(w - 20, h + 50));
        JScrollPane scroll = new JScrollPane(p);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(OrganizadorMainView.AZUL_FUNDO);
        d.add(scroll);
        return d;
    }

    private JPanel getPainel(JDialog d) {
        return (JPanel) ((JScrollPane) d.getContentPane().getComponent(0)).getViewport().getView();
    }
}