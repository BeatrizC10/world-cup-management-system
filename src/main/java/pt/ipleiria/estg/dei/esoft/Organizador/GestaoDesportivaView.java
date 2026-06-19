package pt.ipleiria.estg.dei.esoft.Organizador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * GestaoDesportivaView — Equipas e Estádios.
 * (A gestão de jogos, resultados e ocorrências foi movida para GestaoJogosView.)
 */
public class GestaoDesportivaView extends OrganizadorBaseView {

    // {nome, grupo, selecionador, jogadores}
    //private final List<String[]> equipas = new ArrayList<>(List.of(
    //        new String[]{"Portugal",   "A", "Roberto Martínez", "7"},
    //        new String[]{"Brasil",     "A", "Dorival Júnior",   "7"},
    //        new String[]{"França",     "B", "Didier Deschamps", "7"},
    //        new String[]{"Espanha",    "B", "Luis de la Fuente","7"}
    //));

    // Chave = nome da equipa, valor = lista de jogadores
// Cada jogador: {nome, número, posição, golos, assistências, cartõesA, cartõesV}

    private final List<String[]> equipas = SistemaTorneio.getInstance().getEquipas();
    private final Map<String, List<String[]>> jogadoresPorEquipa = SistemaTorneio.getInstance().getJogadoresPorEquipa();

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
        // ── Jogadores por Equipa ──────────────────────────────────────────
        contentPanel.add(secaoTitulo("Jogadores por Equipa"));
        contentPanel.add(painelSelecionarEquipa());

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

    private JPanel painelSelecionarEquipa() {
        JPanel card = novoCard(50 + equipas.size() * 40);

        int y = 10;
        for (String[] eq : equipas) {
            String nomeEquipa = eq[0];

            JLabel lNome = new JLabel(nomeEquipa);
            lNome.setFont(new Font("Arial", Font.BOLD, 13));
            lNome.setForeground(OrganizadorMainView.BRANCO);
            lNome.setBounds(16, y + 8, 220, 22);
            card.add(lNome);

            // CORREÇÃO: Lê dinamicamente do mapa partilhado para atualizar os contadores
            List<String[]> plantel = jogadoresPorEquipa.getOrDefault(nomeEquipa, new ArrayList<>());
            JLabel lNum = new JLabel(plantel.size() + " jogadores");
            lNum.setFont(new Font("Arial", Font.PLAIN, 11));
            lNum.setForeground(OrganizadorMainView.CINZA_TEXTO);
            lNum.setBounds(240, y + 10, 120, 18);
            card.add(lNum);

            JButton btnVer = botaoAmarelo("Ver Plantel", 390, y + 6, 110, 26);
            btnVer.addActionListener(e -> dialogPlantelJogadores(nomeEquipa));
            card.add(btnVer);

            y += 44;
        }
        return card;
    }
    /*private JPanel botaoAdicionar(String texto, Runnable acao) {
        JPanel p = new JPanel(null);
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        p.setPreferredSize(new Dimension(0, 36));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton btn = botaoAmarelo(texto, 0, 4, 160, 28);
        btn.addActionListener(e -> acao.run());
        p.add(btn);
        return p;
    }*/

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

        // Atualiza a contagem superior com base no mapa real de atletas
        List<String[]> plantel = jogadoresPorEquipa.getOrDefault(eq[0], new ArrayList<>());
        JLabel lJog = new JLabel(plantel.size() + " jogadores");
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
        btnPlantel.addActionListener(e -> dialogPlantelJogadores(eq[0]));
        card.add(btnPlantel);

        JButton btnEliminar = botaoVermelho("X", 470, 8, 44, 56);
        btnEliminar.addActionListener(e -> {
            int conf = JOptionPane.showConfirmDialog(this,
                    "Eliminar a equipa \"" + eq[0] + "\"?",
                    "Confirmar Eliminação", JOptionPane.YES_NO_OPTION);
            if (conf == JOptionPane.YES_OPTION) {
                equipas.remove(eq);
                jogadoresPorEquipa.remove(eq[0]);
                recarregar();
            }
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

        File ficheiroSelecionado = fc.getSelectedFile();
        String nomeFicheiro = ficheiroSelecionado.getName().toLowerCase();

        //5.1 & 5.1.1: Detetar se o ficheiro NÃO possui a extensão ".csv"
        if (!nomeFicheiro.endsWith(".csv")) {
            JOptionPane.showMessageDialog(this,
                    "Erro: O ficheiro selecionado não possui a extensão \".csv\". A aplicação apenas suporta esse formato!",
                    "Formato Inválido",
                    JOptionPane.ERROR_MESSAGE);
            return; // Interrompe o processo e regressa ao ecrã principal (5.1.1)
        }

        try (BufferedReader br = new BufferedReader(new FileReader(fc.getSelectedFile()))) {
            String linha;

            equipas.clear();
            jogadoresPorEquipa.clear();

            // Ignorar a linha de cabeçalho (id,team_name,fifa_code,group_letter,is_placeholder)
            br.readLine();

            while ((linha = br.readLine()) != null) {
                if (linha.isBlank()) continue;

                // O teu ficheiro usa vírgulas: id,team_name,fifa_code,group_letter,is_placeholder
                String[] campos = linha.split(",");
                if (campos.length >= 4) {
                    String nomeEquipa = campos[1].trim();
                    String grupo = campos[3].trim();
                    String selecionador = "Selecionador Oficial";
                    String numJogadores = "11"; // Vamos gerar 11 jogadores titulares por defeito

                    // 2. Adicionar a equipa à lista global do Torneio
                    equipas.add(new String[]{ nomeEquipa, grupo, selecionador, numJogadores });

                    // 3. Gerar automaticamente o Plantel Real para esta equipa não ficar vazia
                    List<String[]> plantelGerado = new ArrayList<>();

                    // Formato do teu array de Jogador: {nome, número, posição, golos, assistências, cartõesA, cartõesV}
                    plantelGerado.add(new String[]{"Jogador 1", "1", "Guarda-Redes", "0", "0", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 2", "2", "Defesa", "0", "0", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 3", "3", "Defesa", "0", "0", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 4", "4", "Defesa", "0", "0", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 5", "5", "Médio", "0", "0", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 6", "6", "Médio", "0", "1", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 7", "7", "Médio", "0", "0", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 8", "8", "Avançado", "2", "0", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 9", "9", "Avançado", "1", "1", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 10", "10", "Avançado", "0", "0", "0", "0"});
                    plantelGerado.add(new String[]{"Jogador 11", "11", "Médio", "0", "0", "0", "0"});

                    // Guardar no Map associando ao nome exato da equipa importada
                    jogadoresPorEquipa.put(nomeEquipa, plantelGerado);
                }
            }

            recarregar();
            JOptionPane.showMessageDialog(this, "Equipas e plantéis completos importados com sucesso!", "Sucesso ✓", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao ler o ficheiro CSV.", "Erro", JOptionPane.ERROR_MESSAGE);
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
            String nome = tfNome.getText().trim();
            String grupo = tfGrupo.getText().trim().toUpperCase();
            String selecionador = tfSel.getText().trim();

            if (nome.isEmpty() || nome.equals("Nome da equipa") ||
                    grupo.isEmpty() || grupo.equals("Grupo (ex: A)") ||
                    selecionador.isEmpty() || selecionador.equals("Selecionador")) {

                JOptionPane.showMessageDialog(d, "Erro: Nome, Grupo e Selecionador são todos de preenchimento obrigatório!", "Campos Inválidos", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validação de texto para Nome e Selecionador (Sem números)
            if (!nome.matches("^[a-zA-ZÀ-ÿ\\s]+$") || !selecionador.matches("^[a-zA-ZÀ-ÿ\\s]+$")) {
                JOptionPane.showMessageDialog(d, "Erro: O Nome da equipa e o Selecionador devem conter apenas letras e espaços!", "Dados Inválidos", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validação estrita para o Grupo (Apenas uma letra de A a Z)
            if (!grupo.matches("^[A-Z]$")) {
                JOptionPane.showMessageDialog(d, "Erro: O Grupo deve ser constituído por apenas uma única letra (ex: A, B, C)!", "Grupo Inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }

            equipas.add(new String[]{nome, grupo, selecionador, "0"});
            jogadoresPorEquipa.computeIfAbsent(nome, k -> new ArrayList<>());
            d.dispose();
            recarregar();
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
            String antigoNome = eq[0];
            String novoNome = tfNome.getText().trim();
            String novoGrupo = tfGrupo.getText().trim().toUpperCase();
            String novoSelecionador = tfSel.getText().trim();

            if (novoNome.isEmpty() || novoGrupo.isEmpty() || novoSelecionador.isEmpty()) {
                JOptionPane.showMessageDialog(d, "Erro: Não é permitido deixar o Nome, o Grupo ou o Selecionador em branco!", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validação de texto para Nome e Selecionador (Sem números)
            if (!novoNome.matches("^[a-zA-ZÀ-ÿ\\s]+$") || !novoSelecionador.matches("^[a-zA-ZÀ-ÿ\\s]+$")) {
                JOptionPane.showMessageDialog(d, "Erro: O Nome da equipa e o Selecionador devem conter apenas letras e espaços!", "Dados Inválidos", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validação estrita para o Grupo (Apenas uma letra de A a Z)
            if (!novoGrupo.matches("^[A-Z]$")) {
                JOptionPane.showMessageDialog(d, "Erro: O Grupo deve ser constituído por apenas uma única letra (ex: A, B, C)!", "Grupo Inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }

            eq[0] = novoNome;
            eq[1] = novoGrupo;
            eq[2] = novoSelecionador;

            if (!antigoNome.equals(novoNome)) {
                List<String[]> listaAtletas = jogadoresPorEquipa.remove(antigoNome);
                jogadoresPorEquipa.put(novoNome, listaAtletas != null ? listaAtletas : new ArrayList<>());
            }

            d.dispose();
            recarregar();
        });
        p.add(btnGuardar);
        d.setVisible(true);
    }

    /*private void dialogPlantel(String[] eq) {
        JOptionPane.showMessageDialog(this,
                "Gestão do plantel de " + eq[0] + "\n(A implementar com dados reais)",
                "Plantel — " + eq[0], JOptionPane.INFORMATION_MESSAGE);
    }*/
    private void dialogPlantelJogadores(String nomeEquipa) {
        List<String[]> plantel = jogadoresPorEquipa.computeIfAbsent(nomeEquipa, k -> new ArrayList<>());

        JDialog d = novoDialog("Plantel — " + nomeEquipa, 580, 500);
        JPanel p = getPainel(d);

        // Botão adicionar jogador
        JButton btnAdd = botaoAmarelo("+ Adicionar Jogador", 20, 10, 160, 28);
        btnAdd.addActionListener(e -> {
            dialogEditarJogadorPlantel(null, nomeEquipa, plantel, d);
        });
        p.add(btnAdd);

        // Cabeçalho
        String[] colsHeader = {"Nº", "Nome", "Pos", "G", "A", "CA", "CV"};
        int[]    colsX      = {20, 60, 240, 285, 315, 345, 375};
        int[]    colsW      = {35, 175, 40, 26, 26, 26, 26};
        int yH = 48;
        for (int i = 0; i < colsHeader.length; i++) {
            JLabel lH = new JLabel(colsHeader[i], i == 0 ? SwingConstants.CENTER : SwingConstants.LEFT);
            lH.setFont(new Font("Arial", Font.BOLD, 10));
            lH.setForeground(OrganizadorMainView.AMARELO);
            lH.setBounds(colsX[i], yH, colsW[i], 18);
            p.add(lH);
        }

        // Linhas de jogadores
        int[] yRef = {yH + 24};
        for (String[] j : plantel) {
            adicionarLinhaJogador(p, j, nomeEquipa, plantel, d, yRef[0]);
            yRef[0] += 36;
        }

        d.setVisible(true);
    }

    private void adicionarLinhaJogador(JPanel p, String[] j, String nomeEquipa,
                                       List<String[]> plantel, JDialog d, int y) {
        // j: {nome, número, posição, golos, assistências, cartõesA, cartõesV}
        JLabel lNum  = new JLabel(j[1], SwingConstants.CENTER);
        lNum.setFont(new Font("Arial", Font.BOLD, 11));
        lNum.setForeground(OrganizadorMainView.AMARELO);
        lNum.setBounds(20, y, 35, 24);
        p.add(lNum);

        JLabel lNome = new JLabel(j[0]);
        lNome.setFont(new Font("Arial", Font.PLAIN, 12));
        lNome.setForeground(OrganizadorMainView.BRANCO);
        lNome.setBounds(60, y, 175, 24);
        p.add(lNome);

        JLabel lPos  = new JLabel(j[2]);
        lPos.setFont(new Font("Arial", Font.PLAIN, 11));
        lPos.setForeground(OrganizadorMainView.CINZA_TEXTO);
        lPos.setBounds(240, y, 40, 24);
        p.add(lPos);

        int[] statsIdx = {3, 4, 5, 6};
        int[] statsX   = {285, 315, 345, 375};
        for (int i = 0; i < statsIdx.length; i++) {
            JLabel lS = new JLabel(j[statsIdx[i]], SwingConstants.CENTER);
            lS.setFont(new Font("Arial", Font.PLAIN, 11));
            lS.setForeground(OrganizadorMainView.CINZA_TEXTO);
            lS.setBounds(statsX[i], y, 26, 24);
            p.add(lS);
        }

        JButton btnEditar = botaoAmarelo("Editar", 410, y, 70, 24);
        btnEditar.addActionListener(e -> dialogEditarJogadorPlantel(j, nomeEquipa, plantel, d));
        p.add(btnEditar);

        JButton btnRemover = botaoVermelho("x", 488, y, 40, 24);
        btnRemover.addActionListener(e -> {
            int conf = JOptionPane.showConfirmDialog(d,
                    "Remover " + j[0] + " do plantel?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);
            if (conf == JOptionPane.YES_OPTION) {
                plantel.remove(j);
                d.dispose();
                dialogPlantelJogadores(nomeEquipa);
            }
        });
        p.add(btnRemover);
    }

    private void dialogEditarJogadorPlantel(String[] j, String nomeEquipa,
                                            List<String[]> plantel, JDialog dPai) {
        boolean novo = (j == null);
        JDialog d = novoDialog(novo ? "Adicionar Jogador" : "Editar — " + j[0], 400, 340);
        JPanel p = getPainel(d);

        JTextField tfNome   = campoTexto(novo ? "" : j[0], 20, 20, 240, 30);
        JTextField tfNum    = campoTexto(novo ? "" : j[1], 280, 20, 60, 30);
        JTextField tfPos    = campoTexto(novo ? "" : j[2], 20, 70, 180, 30);
        JTextField tfGolos  = campoTexto(novo ? "0" : j[3], 20, 130, 60, 30);
        JTextField tfAssist = campoTexto(novo ? "0" : j[4], 100, 130, 60, 30);
        JTextField tfCA     = campoTexto(novo ? "0" : j[5], 180, 130, 60, 30);
        JTextField tfCV     = campoTexto(novo ? "0" : j[6], 260, 130, 60, 30);

        p.add(labelCampo("Nome", 20, 5));         p.add(tfNome);
        p.add(labelCampo("Nº Camisola", 280, 5)); p.add(tfNum);
        p.add(labelCampo("Posição", 20, 55));      p.add(tfPos);
        p.add(labelCampo("Golos", 20, 115));
        p.add(labelCampo("Assist.", 100, 115));
        p.add(labelCampo("Cart.A", 180, 115));
        p.add(labelCampo("Cart.V", 260, 115));
        p.add(tfGolos); p.add(tfAssist); p.add(tfCA); p.add(tfCV);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 185, 120, 32);
        btnGuardar.addActionListener(e -> {
            String nome = tfNome.getText().trim();
            String numRaw = tfNum.getText().trim();
            String pos = tfPos.getText().trim().toUpperCase();

            // 1. Validação de Campos Obrigatórios
            if (nome.isEmpty() || numRaw.isEmpty() || pos.isEmpty()) {
                JOptionPane.showMessageDialog(d, "Erro: Nome, Número e Posição são obrigatórios!", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // CORREÇÃO: Validar que o Nome do Atleta NÃO contém números ou símbolos
            if (!nome.matches("^[a-zA-ZÀ-ÿ\\s]+$")) {
                JOptionPane.showMessageDialog(d, "Erro: O nome do jogador deve conter apenas letras e espaços!", "Nome Inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 2. Validar o intervalo do número da camisola (Entre 1 e 99)
            int numCamisola;
            try {
                numCamisola = Integer.parseInt(numRaw);
                if (numCamisola < 1 || numCamisola > 99) {
                    JOptionPane.showMessageDialog(d, "Erro: O número da camisola deve estar compreendido entre 1 e 99!", "Número Inválido", JOptionPane.ERROR_MESSAGE);
                    return;
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(d, "Erro: O campo Nº Camisola deve ser um número inteiro válido!", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String num = String.valueOf(numCamisola);

            // 3. Validação do Caminho Alternativo 6.1 (Unicidade de Número de Camisola por Equipa)
            if (novo || !num.equals(j[1])) {
                for (String[] jogador : plantel) {
                    if (jogador[1].equals(num)) {
                        JOptionPane.showMessageDialog(d, "Erro: O número de camisola " + num + " já está atribuído a outro atleta neste plantel!", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }

            // 4. Validação do Caminho Alternativo 6.2 (Siglas de Posição Válidas - RF97)
            if (!pos.equals("GR") && !pos.equals("DC") && !pos.equals("LD") && !pos.equals("MC") && !pos.equals("AV") && !pos.equals("EX")) {
                JOptionPane.showMessageDialog(d, "Erro: Posição inválida! Introduza uma das seguintes siglas: GR, DC, LD, MC, AV, EX", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (novo || (j != null && !nome.equalsIgnoreCase(j[0].trim()))) {
                for (String[] jogador : plantel) {
                    // Se não for o próprio jogador que estamos a editar e o nome for igual
                    if (jogador != j && jogador[0].trim().equalsIgnoreCase(nome)) {
                        JOptionPane.showMessageDialog(d, "Erro: Já existe um jogador registado com o nome \"" + nome + "\" nesta equipa!", "Nome Duplicado", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }

            try {
                // Validar e processar as estatísticas numéricas
                int g = Integer.parseInt(tfGolos.getText().trim());
                int a = Integer.parseInt(tfAssist.getText().trim());
                int ca = Integer.parseInt(tfCA.getText().trim());
                int cv = Integer.parseInt(tfCV.getText().trim());

                if (g < 0 || a < 0 || ca < 0 || cv < 0) {
                    JOptionPane.showMessageDialog(d, "Erro: As estatísticas dos jogadores não podem ser negativas!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 5. Salvar os dados de forma persistente no Plantel do Singleton (RF49 / RF50)
                if (novo) {
                    plantel.add(new String[]{nome, num, pos, String.valueOf(g), String.valueOf(a), String.valueOf(ca), String.valueOf(cv)});
                } else {
                    j[0] = nome; j[1] = num; j[2] = pos;
                    j[3] = String.valueOf(g); j[4] = String.valueOf(a);
                    j[5] = String.valueOf(ca); j[6] = String.valueOf(cv);
                }


                // 6. Fechar diálogos e recarregar a árvore visual de componentes
                d.dispose();
                dPai.dispose();
                dialogPlantelJogadores(nomeEquipa);
                recarregar(); // Força o ecrã principal a recontar o número de atletas
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(d, "Erro: Certifique-se de que inseriu apenas números inteiros válidos nos campos de estatísticas!", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
            }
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