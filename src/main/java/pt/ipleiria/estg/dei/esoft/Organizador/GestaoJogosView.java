package pt.ipleiria.estg.dei.esoft.Organizador;

import pt.ipleiria.estg.dei.esoft.SistemaTorneio;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collections;
/**
 * Vista de Gestão de Jogos do Organizador
 */
public class GestaoJogosView extends OrganizadorBaseView {
    //SORTEIO FIXME
    // Grupos atuais: chave = nome do grupo, valor = lista de equipas
    /*private final Map<String, List<String>> grupos = new LinkedHashMap<>();

    // Equipas ainda não sorteadas
    private final List<String> equipasPorSortear = new ArrayList<>(List.of(
            "Portugal", "Brasil", "França", "Espanha",
            "Alemanha", "Japão", "EUA", "Marrocos",
            "Argentina", "Inglaterra", "Itália", "Holanda",
            "Bélgica", "Croácia", "Senegal", "Austrália"
    ));*/

    private static final int EQUIPAS_POR_GRUPO = 4;
    private static final String[] NOMES_GRUPOS = {"A","B","C","D","E","F","G","H"};
    //----------------------------------------

    /*// {equipaCasa, equipaFora, data, hora, estádio, árbitro, estado, resultCasa, resultFora}
    private final List<String[]> jogos = new ArrayList<>(List.of(
            new String[]{"Portugal",  "Brasil",  "22 Jun 2026", "21:00", "Lusail Stadium",   "M. Oliver",    "TERMINADO", "2", "1"},
            new String[]{"França",    "Espanha", "23 Jun 2026", "18:00", "Al Bayt Stadium",  "C. Turpin",    "TERMINADO", "1", "1"},
            new String[]{"Portugal",  "França",  "27 Jun 2026", "21:00", "Education City",   "S. Marciniak", "AGENDADO",  "-", "-"}
    ));*/

    // {nome, equipa, posição, golos, assistências, cartõesA, cartõesV}
    private final List<String[]> jogadores = new ArrayList<>(List.of(
            new String[]{"Cristiano Ronaldo", "Portugal",  "AV", "4", "1", "0", "0"},
            new String[]{"K. Mbappé",         "França",    "AV", "3", "2", "1", "0"},
            new String[]{"Vinicius Jr.",       "Brasil",    "EX", "2", "3", "0", "0"},
            new String[]{"B. Fernandes",       "Portugal",  "MC", "1", "3", "1", "0"},
            new String[]{"L. Modrić",          "Croácia",   "MC", "2", "1", "2", "0"}
    ));
    // {nome, cidade, capacidade, disponível}
    /*private final List<String[]> estadios = new ArrayList<>(List.of(
            new String[]{"Lusail Stadium",  "Lusail",   "89000", "Sim"},
            new String[]{"Al Bayt Stadium", "Al Khor",  "60000", "Sim"},
            new String[]{"Education City",  "Al Rayyan","45000", "Não"},
            new String[]{"Khalifa Stadium", "Doha",     "45000", "Sim"}
    ));*/

    private final Map<String, List<String>> grupos = SistemaTorneio.getInstance().getGruposSorteados();
    private final List<String> equipasPorSortear = SistemaTorneio.getInstance().getEquipasPorSortear();
    private final List<String[]> jogos = SistemaTorneio.getInstance().getJogos();
    private final List<String[]> estadios = SistemaTorneio.getInstance().getEstadios();
    private final List<String[]> equipas = SistemaTorneio.getInstance().getEquipas();

    public GestaoJogosView() {
        super("Gestão de Jogos", 580, 700);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {

        // ── Calendário & Resultados ────────────────────────────────────────
        contentPanel.add(secaoTitulo("Calendário & Resultados"));
        contentPanel.add(botaoAdicionar("+ Agendar Jogo", this::dialogAgendarJogo));
        contentPanel.add(espacamento(8));

        for (String[] jogo : jogos) {
            contentPanel.add(cardJogo(jogo));
            contentPanel.add(espacamento(8));
        }
        //SORTEIOS FIXME ---------------------------
        contentPanel.add(secaoTitulo("Sorteio"));
        contentPanel.add(painelSorteio());
        contentPanel.add(espacamento(12));

        // Se já houver grupos sorteados, mostrá-los
        if (!grupos.isEmpty()) {
            contentPanel.add(secaoTitulo("Grupos Atuais"));
            contentPanel.add(painelGrupos());
        }
        
        //───────────────────
        // ── Estádios ──────────────────────────────────────────────────────
        contentPanel.add(secaoTitulo("Estádios"));
        contentPanel.add(botaoAdicionar("+ Adicionar Estádio", this::dialogAdicionarEstadio));
        contentPanel.add(espacamento(8));
        for (String[] est : estadios) {
            contentPanel.add(cardEstadio(est));
            contentPanel.add(espacamento(6));
        }
    }

    // ── Botão auxiliar de topo de secção ──────────────────────────────────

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

    // ── Card de jogo (calendário + resultado + ações) ──────────────────────

    private JPanel cardJogo(String[] jogo) {
        boolean terminado = jogo[6].equals("TERMINADO");
        boolean emCurso   = jogo[6].equals("EM CURSO");

        JPanel card = novoCard(120);

        // Badge estado
        Color badgeFundo = emCurso   ? new Color(220, 80, 60)
                : terminado ? new Color(30, 90, 50)
                :             new Color(30, 50, 90);
        JLabel lBadge = badge(jogo[6], badgeFundo, OrganizadorMainView.CINZA_TEXTO);
        lBadge.setBounds(12, 8, 90, 20);
        card.add(lBadge);

        // Data + estádio
        JLabel lData = new JLabel(jogo[2] + "  " + jogo[3] + "  ·  " + jogo[4]);
        lData.setFont(new Font("Arial", Font.PLAIN, 10));
        lData.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lData.setBounds(112, 10, 280, 16);
        card.add(lData);

        // Equipa 1
        JLabel lCasa = new JLabel(jogo[0], SwingConstants.RIGHT);
        lCasa.setFont(new Font("Arial", Font.BOLD, 14));
        lCasa.setForeground(OrganizadorMainView.BRANCO);
        lCasa.setBounds(12, 34, 140, 24);
        card.add(lCasa);

        // Resultado ou placeholder
        String resultado = (terminado || emCurso) ? jogo[7] + " – " + jogo[8] : "– – –";
        JLabel lRes = new JLabel(resultado, SwingConstants.CENTER);
        lRes.setFont(new Font("Arial", Font.BOLD, 18));
        lRes.setForeground(OrganizadorMainView.AMARELO);
        lRes.setBounds(156, 32, 90, 28);
        card.add(lRes);

        // Equipa 2
        JLabel lFora = new JLabel(jogo[1], SwingConstants.LEFT);
        lFora.setFont(new Font("Arial", Font.BOLD, 14));
        lFora.setForeground(OrganizadorMainView.BRANCO);
        lFora.setBounds(252, 34, 140, 24);
        card.add(lFora);

        // Árbitro
        JLabel lArb = new JLabel("Árb: " + jogo[5]);
        lArb.setFont(new Font("Arial", Font.PLAIN, 10));
        lArb.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lArb.setBounds(12, 64, 260, 16);
        card.add(lArb);

        // Botões lado direito (empilhados)
        JButton btnResultado = botaoAmarelo("Resultado", 400, 8, 110, 26);
        btnResultado.addActionListener(e -> dialogEditarResultado(jogo));
        card.add(btnResultado);

        JButton btnOcorr = botaoAmarelo("Ocorrências", 400, 38, 110, 26);
        btnOcorr.addActionListener(e -> dialogOcorrencias(jogo));
        card.add(btnOcorr);

        JButton btnEditar = botaoAmarelo("Editar Jogo", 400, 68, 110, 26);
        btnEditar.addActionListener(e -> dialogEditarJogo(jogo));
        card.add(btnEditar);

        JButton btnArbitro = botaoAmarelo("Árbitro", 400, 94, 110, 26);  // mesmo y não cabe — ajustar baixo
        // Reorganizar: 4 botões numa altura de 120px → usar 2 colunas
        // Coluna esquerda (400): Resultado, Ocorrências  |  Coluna direita (não há espaço)
        // → usar 2 linhas de 2 botões com largura menor
        card.remove(btnResultado); card.remove(btnOcorr);
        card.remove(btnEditar);    card.remove(btnArbitro);

        // 2 × 2 grid de botões (cada 80px largura, gap 4px)
        int bx1 = 396, bx2 = 482, bh = 24;
        JButton b1 = botaoAmarelo("Resultado",   bx1,  8, 92, bh); b1.addActionListener(e -> dialogEditarResultado(jogo)); card.add(b1);
        JButton b2 = botaoAmarelo("Estatísticas",bx1, 36, 92, bh); b2.addActionListener(e -> dialogEditarEstatisticas(jogo)); card.add(b2);
        JButton b3 = botaoAmarelo("Ocorrências", bx1, 64, 92, bh); b3.addActionListener(e -> dialogOcorrencias(jogo)); card.add(b3);
        JButton b4 = botaoAmarelo("Árbitro",     bx1, 92, 92, bh); b4.addActionListener(e -> dialogAtribuirArbitro(jogo)); card.add(b4);

        return card;
    }

    // ── Tabela de jogadores ────────────────────────────────────────────────

    private JPanel cabecalhoJogadores() {
        JPanel p = new JPanel(null);
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
        p.setPreferredSize(new Dimension(0, 20));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] cols = {"Jogador", "Equipa", "Pos", "G", "A", "CA", "CV"};
        int[]    xs   = {12, 160, 240, 280, 310, 340, 370};
        int[]    ws   = {145, 76, 36, 26, 26, 26, 26};

        for (int i = 0; i < cols.length; i++) {
            JLabel l = new JLabel(cols[i], i < 3 ? SwingConstants.LEFT : SwingConstants.CENTER);
            l.setFont(new Font("Arial", Font.BOLD, 10));
            l.setForeground(OrganizadorMainView.AMARELO);
            l.setBounds(xs[i], 0, ws[i], 20);
            p.add(l);
        }
        return p;
    }

    private JPanel linhaJogador(String[] j) {
        JPanel card = novoCard(42);

        JLabel lNome = new JLabel(j[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 12));
        lNome.setForeground(OrganizadorMainView.BRANCO);
        lNome.setBounds(12, 10, 145, 22);
        card.add(lNome);

        JLabel lEq = new JLabel(j[1]);
        lEq.setFont(new Font("Arial", Font.PLAIN, 11));
        lEq.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lEq.setBounds(160, 10, 76, 22);
        card.add(lEq);

        JLabel lPos = new JLabel(j[2]);
        lPos.setFont(new Font("Arial", Font.PLAIN, 11));
        lPos.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lPos.setBounds(240, 10, 36, 22);
        card.add(lPos);

        int[] campos = {3, 4, 5, 6};
        int[] xs     = {280, 310, 340, 370};
        for (int i = 0; i < campos.length; i++) {
            JLabel l = new JLabel(j[campos[i]], SwingConstants.CENTER);
            l.setFont(new Font("Arial", Font.BOLD, 12));
            l.setForeground(OrganizadorMainView.AMARELO);
            l.setBounds(xs[i], 10, 26, 22);
            card.add(l);
        }

        JButton btnEditar = botaoAmarelo("Editar", 420, 8, 90, 26);
        btnEditar.addActionListener(e -> dialogEditarJogador(j));
        card.add(btnEditar);

        return card;
    }

    //SORTEIO FIXME
    private JPanel painelSorteio() {
        JPanel card = novoCard(90);

        JLabel lDesc = new JLabel("Distribui aleatoriamente as equipas pelos grupos.");
        lDesc.setFont(new Font("Arial", Font.PLAIN, 12));
        lDesc.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lDesc.setBounds(16, 10, 400, 18);
        card.add(lDesc);

        JLabel lEquipas = new JLabel("Equipas por sortear: " + equipasPorSortear.size());
        lEquipas.setFont(new Font("Arial", Font.PLAIN, 11));
        lEquipas.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lEquipas.setBounds(16, 30, 300, 16);
        card.add(lEquipas);

        JButton btnSortear = botaoAmarelo("Realizar Sorteio", 16, 52, 150, 30);
        btnSortear.addActionListener(e -> realizarSorteio());
        card.add(btnSortear);

        JButton btnReset = botaoVermelho("Reiniciar", 180, 52, 100, 30);
        btnReset.addActionListener(e -> {
            int conf = JOptionPane.showConfirmDialog(this,
                    "Tens a certeza que queres reiniciar o sorteio?\nTodos os grupos serão apagados.",
                    "Confirmar Reinício", JOptionPane.YES_NO_OPTION);
            if (conf == JOptionPane.YES_OPTION) {
                grupos.clear();
                equipasPorSortear.addAll(List.of(
                        "Portugal", "Brasil", "França", "Espanha",
                        "Alemanha", "Japão", "EUA", "Marrocos",
                        "Argentina", "Inglaterra", "Itália", "Holanda",
                        "Bélgica", "Croácia", "Senegal", "Austrália"
                ));
                recarregar();
            }
        });
        card.add(btnReset);

        return card;
    }
    private void realizarSorteio() {
        if (equipasPorSortear.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Todas as equipas já foram sorteadas!",
                    "Sorteio", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int conf = JOptionPane.showConfirmDialog(this,
                "Realizar sorteio com " + equipasPorSortear.size() + " equipas?\n" +
                        "Serão criados " + (equipasPorSortear.size() / EQUIPAS_POR_GRUPO) + " grupos de " + EQUIPAS_POR_GRUPO + " equipas.",
                "Confirmar Sorteio", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;

        // Baralhamento aleatório
        List<String> copia = new ArrayList<>(equipasPorSortear);
        Collections.shuffle(copia);

        // Distribuir pelos grupos
        grupos.clear();
        int grupoIdx = 0;
        for (int i = 0; i < copia.size(); i++) {
            if (i % EQUIPAS_POR_GRUPO == 0) {
                grupos.put("Grupo " + NOMES_GRUPOS[grupoIdx], new ArrayList<>());
                grupoIdx++;
            }
            String nomeGrupo = "Grupo " + NOMES_GRUPOS[grupoIdx - 1];
            grupos.get(nomeGrupo).add(copia.get(i));
        }

        equipasPorSortear.clear();

        // Mostrar resultado do sorteio
        StringBuilder sb = new StringBuilder("Resultado do Sorteio:\n\n");
        for (Map.Entry<String, List<String>> entry : grupos.entrySet()) {
            sb.append("▸ ").append(entry.getKey()).append(":\n");
            for (String eq : entry.getValue()) {
                sb.append("     • ").append(eq).append("\n");
            }
            sb.append("\n");
        }

        JTextArea ta = new JTextArea(sb.toString());
        ta.setFont(new Font("Monospaced", Font.PLAIN, 12));
        ta.setEditable(false);
        ta.setBackground(new Color(15, 32, 65));
        ta.setForeground(new Color(200, 200, 200));

        JScrollPane scroll = new JScrollPane(ta);
        scroll.setPreferredSize(new Dimension(340, 300));

        JOptionPane.showMessageDialog(this, scroll, "Sorteio Realizado ✓", JOptionPane.PLAIN_MESSAGE);

        recarregar();
    }
    private JPanel painelGrupos() {
        int altura = grupos.size() * (20 + EQUIPAS_POR_GRUPO * 22 + 16);
        JPanel card = novoCard(altura);

        int y = 10;
        for (Map.Entry<String, List<String>> entry : grupos.entrySet()) {
            // Título do grupo
            JLabel lGrupo = new JLabel(entry.getKey());
            lGrupo.setFont(new Font("Arial", Font.BOLD, 12));
            lGrupo.setForeground(OrganizadorMainView.AMARELO);
            lGrupo.setBounds(16, y, 200, 18);
            card.add(lGrupo);
            y += 20;

            // Equipas do grupo
            for (String eq : entry.getValue()) {
                JLabel lEq = new JLabel("• " + eq);
                lEq.setFont(new Font("Arial", Font.PLAIN, 12));
                lEq.setForeground(OrganizadorMainView.BRANCO);
                lEq.setBounds(32, y, 300, 20);
                card.add(lEq);
                y += 22;
            }
            y += 10;
        }

        return card;
    }
 //----------------------------------
    // ── Diálogos ──────────────────────────────────────────────────────────

    private void dialogEditarResultado(String[] jogo) {
        JDialog d = novoDialog("Resultado — " + jogo[0] + " vs " + jogo[1], 380, 280);
        JPanel p = getPainel(d);

        JTextField tfCasa = campoTexto(jogo[7].equals("-") ? "0" : jogo[7], 20, 20, 80, 34);
        JTextField tfFora = campoTexto(jogo[8].equals("-") ? "0" : jogo[8], 200, 20, 80, 34);
        tfCasa.setFont(new Font("Arial", Font.BOLD, 18));
        tfCasa.setForeground(OrganizadorMainView.AMARELO);
        tfFora.setFont(new Font("Arial", Font.BOLD, 18));
        tfFora.setForeground(OrganizadorMainView.AMARELO);

        JLabel lVs = new JLabel("–", SwingConstants.CENTER);
        lVs.setFont(new Font("Arial", Font.BOLD, 22));
        lVs.setForeground(OrganizadorMainView.AMARELO);
        lVs.setBounds(110, 18, 80, 38);
        p.add(lVs);

        p.add(labelCampo(jogo[0], 20, 5));
        p.add(labelCampo(jogo[1], 200, 5));
        p.add(tfCasa); p.add(tfFora);

        String[] estados = {"AGENDADO", "EM CURSO", "TERMINADO"};
        JComboBox<String> cbEstado = new JComboBox<>(estados);
        cbEstado.setSelectedItem(jogo[6]);
        cbEstado.setBackground(new Color(30, 55, 100));
        cbEstado.setForeground(OrganizadorMainView.BRANCO);
        cbEstado.setBounds(20, 90, 160, 30);
        p.add(labelCampo("Estado", 20, 75)); p.add(cbEstado);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 140, 120, 32);
        btnGuardar.addActionListener(e -> {
            try {
                String txtCasa = tfCasa.getText().trim();
                String txtFora = tfFora.getText().trim();

                if (txtCasa.isEmpty() || txtFora.isEmpty()) {
                    JOptionPane.showMessageDialog(d, "Erro: Os campos de golos não podem ficar em branco!", "Validação", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int golosCasa = Integer.parseInt(txtCasa);
                int golosFora = Integer.parseInt(txtFora);

                if (golosCasa < 0 || golosFora < 0) {
                    JOptionPane.showMessageDialog(d, "Erro: Os golos não podem ser negativos!", "Valores Inválidos", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                jogo[7] = String.valueOf(golosCasa);
                jogo[8] = String.valueOf(golosFora);
                jogo[6] = (String) cbEstado.getSelectedItem();
                d.dispose();
                recarregar();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(d, "Erro: Insere apenas números inteiros válidos nos golos!", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
            }
        });
        p.add(btnGuardar);
        d.setVisible(true);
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
            // 1.2.1: O sistema apresenta a janela "Confirmar Eliminação"
            int opc = JOptionPane.showConfirmDialog(
                    this,
                    "Tem a certeza de que deseja remover o estádio " + est[0] + "?",
                    "Confirmar Eliminação",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            // 1.2.2: O colaborador seleciona "Yes" e o sistema remove da lista
            if (opc == JOptionPane.YES_OPTION) {
                estadios.remove(est);
                recarregar();
            }
        });
        card.add(btnEliminar);

        return card;
    }

    private void dialogAdicionarEstadio() {
        JDialog d = novoDialog("Adicionar Estádio", 380, 300);
        JPanel p = getPainel(d);

        JTextField tfNome   = campoTexto("", 20, 20, 300, 30);
        JTextField tfCidade = campoTexto("", 20, 70, 200, 30);
        JTextField tfCap    = campoTexto("", 20, 120, 140, 30);

        p.add(labelCampo("Nome do Estádio", 20, 5));     p.add(tfNome);
        p.add(labelCampo("Cidade", 20, 55));             p.add(tfCidade);
        p.add(labelCampo("Capacidade Máxima", 20, 105)); p.add(tfCap);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 170, 120, 32);
        btnGuardar.addActionListener(e -> {
            try {
                String nome = tfNome.getText().trim();
                String cidade = tfCidade.getText().trim();
                String txtCap = tfCap.getText().trim();

                if (nome.isEmpty() || cidade.isEmpty() || txtCap.isEmpty()) {
                    JOptionPane.showMessageDialog(d, "Erro: Todos os campos do estádio são de preenchimento obrigatório!", "Campos Vazios", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int capacidade = Integer.parseInt(txtCap);
                if (capacidade <= 0) {
                    JOptionPane.showMessageDialog(d, "Erro: A capacidade do estádio tem de ser superior a zero!", "Capacidade Inválida", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                estadios.add(new String[]{nome, cidade, String.valueOf(capacidade), "Disponível"});
                d.dispose();
                recarregar();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(d, "Erro: A capacidade deve ser um número inteiro válido!", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
            }
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogEditarEstadio(String[] est) {
        JDialog d = novoDialog("Editar — " + est[0], 380, 280);
        JPanel p = getPainel(d);

        JTextField tfCidade = campoTexto(est[1], 20, 20, 200, 30); tfCidade.setText(est[1]);
        JTextField tfCap    = campoTexto(est[2], 20, 70, 140, 30); tfCap.setText(est[2]);

        String[] dispOpc = {"Disponível", "Ocupado", "Em Manutenção"};
        JComboBox<String> cbDisp = new JComboBox<>(dispOpc);
        cbDisp.setSelectedItem(est[3]);
        cbDisp.setBackground(new Color(30, 55, 100));
        cbDisp.setForeground(OrganizadorMainView.BRANCO);
        cbDisp.setBounds(20, 120, 120, 30);

        p.add(labelCampo("Cidade", 20, 5));       p.add(tfCidade);
        p.add(labelCampo("Capacidade", 20, 55));  p.add(tfCap);
        p.add(labelCampo("Disponível", 20, 105)); p.add(cbDisp);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 170, 120, 32);
        btnGuardar.addActionListener(e -> {
            try {
                String cidade = tfCidade.getText().trim();
                String txtCap = tfCap.getText().trim();

                if (cidade.isEmpty() || txtCap.isEmpty()) {
                    JOptionPane.showMessageDialog(d, "Erro: A cidade e a capacidade não podem ficar vazias!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int capacidade = Integer.parseInt(txtCap);
                if (capacidade <= 0) {
                    JOptionPane.showMessageDialog(d, "Erro: A capacidade do estádio tem de ser um valor positivo!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int maxVendidos = 0;
                List<String[]> listaJogos = SistemaTorneio.getInstance().getJogos();
                for (String[] jogo : listaJogos) {
                    // guarda o nome do Estádio, guarda os Bilhetes Vendidos (ou o índice de vendas)
                    if (jogo[4].equalsIgnoreCase(est[0])) {
                        try {
                            int vendidos = Integer.parseInt(jogo[6].replaceAll("[^0-9]", ""));
                            if (vendidos > maxVendidos) maxVendidos = vendidos;
                        } catch (Exception ex) {  }
                    }
                }

                if (capacidade < maxVendidos) {
                    JOptionPane.showMessageDialog(d,
                            "Erro: A nova capacidade (" + capacidade + ") não pode ser inferior aos bilhetes já vendidos para este estádio (" + maxVendidos + ")!",
                            "Capacidade Inválida",
                            JOptionPane.ERROR_MESSAGE);
                    return; // 1.1.3: Bloqueia a atualização
                }

                est[1] = cidade;
                est[2] = String.valueOf(capacidade);
                est[3] = (String) cbDisp.getSelectedItem();
                d.dispose();
                recarregar();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(d, "Erro: Insere uma capacidade numérica inteira válida!", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
            }
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogEditarEstatisticas(String[] jogo) {
        JDialog d = novoDialog("Estatísticas — " + jogo[0] + " vs " + jogo[1], 420, 440);
        JPanel p = getPainel(d);

        String[] labels = {"Posse Equipa 1 (%)", "Posse Equipa 2 (%)", "Remates Equipa 1", "Remates Equipa 2",
                "Passes Equipa 1", "Passes Equipa 2", "Cantos Equipa 1", "Cantos Equipa 2"};
        String[] defaults = {"58", "42", "14", "9", "487", "312", "5", "3"};

        JTextField[] campos = new JTextField[labels.length];

        // Se o array do jogo for expandido para guardar estatísticas, carregamos os valores reais
        // Caso contrário, usamos os defaults
        boolean temEstatisticas = jogo.length > 9;

        for (int i = 0; i < labels.length; i++) {
            int col = i % 2, row = i / 2;
            int x = col == 0 ? 20 : 220;
            int y = 20 + row * 60;
            p.add(labelCampo(labels[i], x, y - 14));

            // Se já tiver dados guardados no jogo (índices 9 a 16), carrega-os, senão usa o default
            String valorInicial = (temEstatisticas && jogo.length > (9 + i)) ? jogo[9 + i] : defaults[i];

            campos[i] = campoTexto(valorInicial, x, y, 160, 30);
            campos[i].setText(valorInicial);
            p.add(campos[i]);
        }

        JButton btnGuardar = botaoAmarelo("Guardar Estatísticas", 20, 265, 180, 32);
        btnGuardar.addActionListener(e -> {
            try {
                // 1. Validação de negócio (RF105)
                for (JTextField campo : campos) {
                    String texto = campo.getText().trim();
                    if (texto.isEmpty()) {
                        JOptionPane.showMessageDialog(d, "Erro: Todos os campos de estatísticas têm de ser preenchidos!", "Campos Vazios", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    int valor = Integer.parseInt(texto);
                    if (valor < 0) {
                        JOptionPane.showMessageDialog(d, "Erro: As estatísticas não podem conter valores negativos!", "Valores Inválidos", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                // 2. Validação da regra de negócio da Posse de Bola (4.1)
                int posse1 = Integer.parseInt(campos[0].getText().trim());
                int posse2 = Integer.parseInt(campos[1].getText().trim());

                if ((posse1 + posse2) != 100) {
                    JOptionPane.showMessageDialog(d,
                            "Erro: A soma da posse de bola deve ser exatamente 100%. Soma atual: " + (posse1 + posse2) + "%.",
                            "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                    return; // Impede o registo até a soma ser corrigida
                }

                // 3. Persistência real: Expandir o array em tempo de execução para injetar os dados salvos
                // Criamos um novo array expandido com espaço para os 9 campos base + 8 estatísticas
                String[] jogoExpandido = new String[17];
                System.arraycopy(jogo, 0, jogoExpandido, 0, Math.min(jogo.length, 9));

                // Guardar os novos inputs textuais nos índices de 9 a 16
                for (int i = 0; i < campos.length; i++) {
                    jogoExpandido[9 + i] = campos[i].getText().trim();
                }
                // Atualizar a referência do jogo na lista global do SistemaTorneio
                int indiceJogo = jogos.indexOf(jogo);
                if (indiceJogo != -1) {
                    jogos.set(indiceJogo, jogoExpandido);
                }

                JOptionPane.showMessageDialog(d, "Estatísticas guardadas com sucesso no torneio!", "✓", JOptionPane.INFORMATION_MESSAGE);
                d.dispose();
                recarregar();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(d, "Erro: Todas as estatísticas devem ser números inteiros válidos!", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
            }
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    private void dialogOcorrencias(String[] jogo) {
        JDialog d = novoDialog("Ocorrências — " + jogo[0] + " vs " + jogo[1], 420, 320);
        JPanel p = getPainel(d);

        String[] tipos = {"Golo", "Cartão Amarelo", "Cartão Vermelho", "Substituição"};
        JComboBox<String> cbTipo = new JComboBox<>(tipos);
        cbTipo.setBackground(new Color(30, 55, 100));
        cbTipo.setForeground(OrganizadorMainView.BRANCO);
        cbTipo.setBounds(20, 20, 220, 30);

        String[] equipas = {jogo[0], jogo[1]};
        JComboBox<String> cbEquipa = new JComboBox<>(equipas);
        cbEquipa.setBackground(new Color(30, 55, 100));
        cbEquipa.setForeground(OrganizadorMainView.BRANCO);
        cbEquipa.setBounds(260, 20, 120, 30);

        String phJogador = "Nome do jogador";
        String phMinuto  = "Minuto";

        JTextField tfJogador = campoTexto(phJogador, 20, 80, 240, 30);
        JTextField tfMinuto  = campoTexto(phMinuto, 280, 80, 80, 30);

        tfJogador.setForeground(OrganizadorMainView.CINZA_TEXTO);
        tfMinuto.setForeground(OrganizadorMainView.CINZA_TEXTO);

        //Listeners
        tfJogador.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (tfJogador.getText().equals(phJogador)) {
                    tfJogador.setText("");
                    tfJogador.setForeground(OrganizadorMainView.BRANCO);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (tfJogador.getText().trim().isEmpty()) {
                    tfJogador.setText(phJogador);
                    tfJogador.setForeground(OrganizadorMainView.CINZA_TEXTO);
                }
            }
        });

        tfMinuto.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (tfMinuto.getText().equals(phMinuto)) {
                    tfMinuto.setText("");
                    tfMinuto.setForeground(OrganizadorMainView.BRANCO);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (tfMinuto.getText().trim().isEmpty()) {
                    tfMinuto.setText(phMinuto);
                    tfMinuto.setForeground(OrganizadorMainView.CINZA_TEXTO);
                }
            }
        });

        p.add(labelCampo("Tipo de ocorrência", 20, 5));
        p.add(labelCampo("Equipa", 260, 5));
        p.add(cbTipo); p.add(cbEquipa);
        p.add(labelCampo("Jogador", 20, 65));
        p.add(labelCampo("Minuto", 280, 65));
        p.add(tfJogador); p.add(tfMinuto);

        JButton btnRegistar = botaoAmarelo("Registar", 20, 140, 120, 32);
        btnRegistar.addActionListener(e -> {
            String estadoJogo = jogo[6]; // Índice 6 guarda o estado no array de jogos
            if (estadoJogo.equals("AGENDADO") || estadoJogo.equals("TERMINADO")) {
                JOptionPane.showMessageDialog(d,
                        "Erro: Não é permitido registar ocorrências! O jogo encontra-se com o estado \"" + estadoJogo + "\". O registo só é válido se estiver \"EM CURSO\".",
                        "Registo Bloqueado",
                        JOptionPane.ERROR_MESSAGE);
                return; // 4.1.1: Bloqueia o avanço da gravação
            }

            try {
                String nomeJogador = tfJogador.getText().trim();
                String minutoStr = tfMinuto.getText().trim();

                if (nomeJogador.isBlank() || nomeJogador.equals("Nome do jogador")) {
                    JOptionPane.showMessageDialog(d, "Erro: O nome do jogador é obrigatório!", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (minutoStr.isBlank() || minutoStr.equals(phMinuto)) {
                    JOptionPane.showMessageDialog(d, "Erro: O minuto de jogo é obrigatório!", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Só depois de validado é que fazemos o parse para Integer com segurança
                int minuto = Integer.parseInt(minutoStr);
                if (minuto < 1 || minuto > 120) {
                    JOptionPane.showMessageDialog(d, "Erro: O minuto de jogo deve estar entre 1 e 120!", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                JOptionPane.showMessageDialog(d,
                        "Registado: " + cbTipo.getSelectedItem() +
                                "\nJogador: " + nomeJogador +
                                "\nEquipa: " + cbEquipa.getSelectedItem() +
                                "\nMinuto: " + minuto + "'",
                        "Ocorrência Registada ✓", JOptionPane.INFORMATION_MESSAGE);
                d.dispose();
                recarregar();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(d, "Erro: O campo Minuto deve ser um número inteiro válido!", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
            }
        });
        p.add(btnRegistar);
        d.setVisible(true);
    }

    private void dialogAgendarJogo() {
        JDialog d = novoDialog("Agendar Jogo", 400, 460);
        JPanel p = getPainel(d);

        List<String[]> equipasAtualizadas = SistemaTorneio.getInstance().getEquipas();
        List<String> nomesDasEquipas = new ArrayList<>();

        for (String[] eq : equipasAtualizadas) {
            if (eq != null && eq.length > 0 && !eq[0].isBlank()) {
                nomesDasEquipas.add(eq[0]);
            }
        }
        if (nomesDasEquipas.isEmpty()) {
            nomesDasEquipas.addAll(List.of("Portugal", "Brasil", "França", "Marrocos", "Espanha", "Alemanha", "Japão", "EUA"));
        }

        String[] eqNomes = nomesDasEquipas.toArray(new String[0]);
        String[] estadiosOficiais = {"Lusail Stadium", "Al Bayt Stadium", "Education City", "Khalifa Stadium", "Ahmad Bin Ali"};

        Color azulInput = new Color(30, 55, 100);

        JComboBox<String> cbCasa = new JComboBox<>(eqNomes);
        cbCasa.setBounds(20, 25, 340, 30);
        cbCasa.setBackground(azulInput); cbCasa.setForeground(Color.WHITE);

        JComboBox<String> cbFora = new JComboBox<>(eqNomes);
        cbFora.setBounds(20, 85, 340, 30);
        cbFora.setBackground(azulInput); cbFora.setForeground(Color.WHITE);

        // Dropdown com os estádios oficiais garantidos
        String phData = "Ex: dd-mm-yyyy hh:mm";
        JTextField tfData = campoTexto(phData, 20, 145, 340, 30);
        tfData.setBackground(azulInput); tfData.setCaretColor(Color.WHITE);
        tfData.setForeground(OrganizadorMainView.CINZA_TEXTO);

        JComboBox<String> cbEstadio = new JComboBox<>(estadiosOficiais);
        cbEstadio.setBounds(20, 205, 340, 30);
        cbEstadio.setBackground(azulInput); cbEstadio.setForeground(Color.WHITE);

        String phArbitro = "Árbitro";
        JTextField tfArbitro = campoTexto(phArbitro, 20, 265, 340, 30);
        tfArbitro.setBackground(azulInput); tfArbitro.setCaretColor(Color.WHITE);
        tfArbitro.setForeground(OrganizadorMainView.CINZA_TEXTO);

        String phFase = "Ex: Fase de Grupos, Quartos...";
        JTextField tfFase = campoTexto(phFase, 20, 265, 340, 30);
        tfFase.setBackground(azulInput); tfFase.setCaretColor(Color.WHITE);
        tfFase.setForeground(OrganizadorMainView.CINZA_TEXTO);

        // Listeners de Foco para os Placeholders restantes
        tfData.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (tfData.getText().equals(phData)) {
                    tfData.setText("");
                    tfData.setForeground(OrganizadorMainView.BRANCO);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (tfData.getText().trim().isEmpty()) {
                    tfData.setText(phData);
                    tfData.setForeground(OrganizadorMainView.CINZA_TEXTO);
                }
            }
        });

        tfArbitro.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (tfArbitro.getText().equals(phArbitro)) {
                    tfArbitro.setText("");
                    tfArbitro.setForeground(OrganizadorMainView.BRANCO);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (tfArbitro.getText().trim().isEmpty()) {
                    tfArbitro.setText(phArbitro);
                    tfArbitro.setForeground(OrganizadorMainView.CINZA_TEXTO);
                }
            }
        });

        tfFase.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (tfFase.getText().equals(phFase)) {
                    tfFase.setText("");
                    tfFase.setForeground(OrganizadorMainView.BRANCO);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (tfFase.getText().trim().isEmpty()) {
                    tfFase.setText(phFase);
                    tfFase.setForeground(OrganizadorMainView.CINZA_TEXTO);
                }
            }
        });

        p.add(labelCampo("Equipa 1", 20, 5));          p.add(cbCasa);
        p.add(labelCampo("Equipa 2", 20, 65));         p.add(cbFora);
        p.add(labelCampo("Data e Hora", 20, 125));     p.add(tfData);
        p.add(labelCampo("Estádio", 20, 185));         p.add(cbEstadio);
        p.add(labelCampo("Árbitro", 20, 245)); p.add(tfArbitro);
        p.add(labelCampo("Fase do Torneio", 20, 245)); p.add(tfFase);

        JButton btnSave = botaoAmarelo("Agendar", 20, 320, 120, 32);
        btnSave.addActionListener(e -> {
            String c = (String) cbCasa.getSelectedItem();
            String f = (String) cbFora.getSelectedItem();
            String estStr = (String) cbEstadio.getSelectedItem();

            String dataStr = tfData.getText().trim();
            String arbitroStr = tfArbitro.getText().trim();
            String faseStr = tfFase.getText().trim();

            if (dataStr.isEmpty() || dataStr.equals(phData) ||
                    arbitroStr.isEmpty() || arbitroStr.equals(phArbitro) ||
                    faseStr.isEmpty() || faseStr.equals(phFase)) {
                JOptionPane.showMessageDialog(d, "Erro: Todos os campos do formulário devem ser preenchidos corretamente!", "Campos Inválidos", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (c != null && c.equals(f)) {
                JOptionPane.showMessageDialog(d, "Erro: Uma equipa não pode jogar contra si própria!", "Confronto Inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }

            for (String[] jogoExistente : jogos) {
                // jogoExistente = Data/Hora, jogoExistente = Estádio
                String dataExistente = jogoExistente[3];
                String estadioExistente = jogoExistente[4];

                if (estStr.equals(estadioExistente) && dataStr.equalsIgnoreCase(dataExistente)) {
                    // 4.1: O estádio já está ocupado no mesmo dia e hora. Mostra erro e interrompe.
                    JOptionPane.showMessageDialog(d,
                            "Erro: O estádio \"" + estStr + "\" já se encontra ocupado no dia e hora inseridos (" + dataStr + ")!\nPor favor, altere o estádio ou o horário.",
                            "Estádio Ocupado",
                            JOptionPane.ERROR_MESSAGE);
                    return; // Bloqueia e deixa a janela aberta para o colaborador alterar (4.1.1)
                }
            }

            jogos.add(new String[]{c, "– – –", f, dataStr, estStr, faseStr, "AGENDADO"});

            JOptionPane.showMessageDialog(this, "Jogo registado e adicionado ao calendário desportivo com sucesso!", "Sucesso ✓", JOptionPane.INFORMATION_MESSAGE);

            d.dispose();
            recarregar();
        });
        p.add(btnSave);
        d.setVisible(true);
    }

    private void dialogEditarJogo(String[] jogo) {
        JDialog d = novoDialog("Editar Jogo — " + jogo[0] + " vs " + jogo[1], 400, 340);
        JPanel p = getPainel(d);

        JTextField tfData = campoTexto(jogo[2], 20, 20, 160, 30);  tfData.setText(jogo[2]);
        JTextField tfHora = campoTexto(jogo[3], 200, 20, 100, 30); tfHora.setText(jogo[3]);
        JTextField tfEst  = campoTexto(jogo[4], 20, 70, 300, 30);  tfEst.setText(jogo[4]);

        String[] estados = {"AGENDADO", "EM CURSO", "TERMINADO"};
        JComboBox<String> cbEstado = new JComboBox<>(estados);
        cbEstado.setSelectedItem(jogo[6]);
        cbEstado.setBackground(new Color(30, 55, 100));
        cbEstado.setForeground(OrganizadorMainView.BRANCO);
        cbEstado.setBounds(20, 120, 160, 30);

        p.add(labelCampo("Data", 20, 5));      p.add(labelCampo("Hora", 200, 5));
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
        String novo = JOptionPane.showInputDialog(this,
                "Árbitro para " + jogo[0] + " vs " + jogo[1] + ":", jogo[5]);
        if (novo != null && !novo.isBlank()) { jogo[5] = novo; recarregar(); }
    }

    private void dialogEditarJogador(String[] j) {
        JDialog d = novoDialog("Editar — " + j[0], 380, 360);
        JPanel p = getPainel(d);

        JTextField tfNome   = campoTexto(j[0], 20, 20, 300, 30);  tfNome.setText(j[0]);
        JTextField tfEquipa = campoTexto(j[1], 20, 70, 200, 30);  tfEquipa.setText(j[1]);
        JTextField tfPos    = campoTexto(j[2], 240, 70, 80, 30);  tfPos.setText(j[2]);
        JTextField tfGolos  = campoTexto(j[3], 20, 130, 60, 30);  tfGolos.setText(j[3]);
        JTextField tfAssist = campoTexto(j[4], 100, 130, 60, 30); tfAssist.setText(j[4]);
        JTextField tfCA     = campoTexto(j[5], 180, 130, 60, 30); tfCA.setText(j[5]);
        JTextField tfCV     = campoTexto(j[6], 260, 130, 60, 30); tfCV.setText(j[6]);

        p.add(labelCampo("Nome", 20, 5));         p.add(tfNome);
        p.add(labelCampo("Equipa", 20, 55));       p.add(tfEquipa);
        p.add(labelCampo("Posição", 240, 55));     p.add(tfPos);
        p.add(labelCampo("Golos", 20, 115));
        p.add(labelCampo("Assist.", 100, 115));
        p.add(labelCampo("Cart.A", 180, 115));
        p.add(labelCampo("Cart.V", 260, 115));
        p.add(tfGolos); p.add(tfAssist); p.add(tfCA); p.add(tfCV);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 190, 120, 32);
        btnGuardar.addActionListener(e -> {
            j[0] = tfNome.getText();   j[1] = tfEquipa.getText(); j[2] = tfPos.getText();
            j[3] = tfGolos.getText();  j[4] = tfAssist.getText();
            j[5] = tfCA.getText();     j[6] = tfCV.getText();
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