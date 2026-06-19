package pt.ipleiria.estg.dei.esoft.Editor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Vista de Noticias e Eventos do Editor. ATENCAO
 *
 * Estrutura de cada noticia (6 campos):
 *   0 - titulo
 *   1 - tema
 *   2 - data
 *   3 - corpo
 *   4 - redator       -> OPCIONAL
 *   5 - caminhoImagem  -> OpciOnal
 *   6 - estado         RASCUNHO / PUBLICADO
 *
 * .
 */
public class EditorNoticiasView extends EditorBaseView {

    private final List<String[]> noticias = new ArrayList<>(List.of(
            new String[]{"Portugal vence Brasil com bis de Ronaldo",
                    "Portugal", "15 Jun 2026",
                    "Cristiano Ronaldo marcou dois golos e liderou Portugal a vitoria frente ao Brasil na fase de grupos.",
                    "Joao Silva",
                    "",
                    "PUBLICADO"},
            new String[]{"Espanha goleia na estreia",
                    "Espanha", "16 Jun 2026",
                    "A selecao espanhola venceu por 3-0 e mostrou o melhor futebol da jornada.",
                    "Maria Costa",
                    "src/main/resources/messi_imgArg.jpg",
                    "PUBLICADO"},
            new String[]{"Analise tatica: Franca vs Alemanha",
                    "Franca", "17 Jun 2026",
                    "Um olhar aprofundado sobre as escolhas taticas de ambos os selecionadores.",
                    "",
                    "",
                    "RASCUNHO"},
            new String[]{"Cerimonia de abertura do Mundial 2026",
                    "Eventos", "14 Jun 2026",
                    "A cerimonia de abertura decorreu no Lusail Stadium com um espetaculo de luz e som.",
                    "Ana Ferreira",
                    "",
                    "PUBLICADO"}
    ));

    private String filtroAtivo = "Todos";
    private static final String[] FILTROS = {"Todos", "Rascunhos", "Publicados"};

    // Indice do campo de estado no array de noticia
    private static final int IDX_ESTADO = 6;

    public EditorNoticiasView() {
        super("Noticias & Eventos", 560, 700);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        // Botao nova noticia
        JPanel topoAcoes = new JPanel(null);
        topoAcoes.setOpaque(false);
        topoAcoes.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        topoAcoes.setPreferredSize(new Dimension(0, 44));
        topoAcoes.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnNova = botaoAmarelo("+ Nova Noticia", 0, 8, 150, 30);
        btnNova.addActionListener(e -> dialogEditarNoticia(null));
        topoAcoes.add(btnNova);

        contentPanel.add(topoAcoes);

        // Filtros
        contentPanel.add(secaoTitulo("Filtrar"));
        contentPanel.add(painelFiltros());
        contentPanel.add(espacamento(8));

        // Lista de noticias
        contentPanel.add(secaoTitulo("Artigos"));
        boolean algum = false;
        for (String[] n : noticias) {
            boolean mostrar = filtroAtivo.equals("Todos")
                    || (filtroAtivo.equals("Rascunhos")  && n[IDX_ESTADO].equals("RASCUNHO"))
                    || (filtroAtivo.equals("Publicados") && n[IDX_ESTADO].equals("PUBLICADO"));
            if (mostrar) {
                contentPanel.add(cardNoticia(n));
                contentPanel.add(espacamento(8));
                algum = true;
            }
        }
        if (!algum) {
            JLabel lVazio = new JLabel("Sem artigos para este filtro.");
            lVazio.setFont(new Font("Arial", Font.PLAIN, 12));
            lVazio.setForeground(EditorMainView.CINZA_TEXTO);
            lVazio.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(lVazio);
        }
    }


    private JPanel painelFiltros() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        for (String filtro : FILTROS) {
            JButton btn = new JButton(filtro);
            btn.setFont(new Font("Arial", Font.BOLD, 11));
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            if (filtro.equals(filtroAtivo)) {
                btn.setBackground(EditorMainView.AMARELO);
                btn.setForeground(EditorMainView.AZUL_FUNDO);
            } else {
                btn.setBackground(EditorMainView.AZUL_CARD);
                btn.setForeground(EditorMainView.CINZA_TEXTO);
            }
            btn.addActionListener(e -> {
                filtroAtivo = filtro;
                recarregar();
            });
            p.add(btn);
        }
        return p;
    }

    private JPanel cardNoticia(String[] n) {
        // Altura base 112; +14 se tiver redator; +14 se tiver imagem associada
        boolean temRedator = n[4] != null && !n[4].isBlank();
        boolean temImagem  = n[5] != null && !n[5].isBlank();
        int alturaExtra = (temRedator ? 14 : 0) + (temImagem ? 14 : 0);
        JPanel card = novoCard(112 + alturaExtra);

        boolean publicado = n[IDX_ESTADO].equals("PUBLICADO");

        // Badge estado
        Color badgeFundo = publicado ? new Color(30, 90, 50) : new Color(60, 50, 20);
        Color badgeCor   = publicado ? new Color(120, 230, 140) : new Color(255, 200, 80);
        JLabel lBadge = badge(n[IDX_ESTADO], badgeFundo, badgeCor);
        lBadge.setBounds(16, 10, 90, 20);
        card.add(lBadge);

        // Tema e data
        JLabel lTema = new JLabel(n[1]);
        lTema.setFont(new Font("Arial", Font.BOLD, 10));
        lTema.setForeground(EditorMainView.AMARELO);
        lTema.setBounds(116, 12, 140, 14);
        card.add(lTema);

        JLabel lData = new JLabel(n[2]);
        lData.setFont(new Font("Arial", Font.PLAIN, 10));
        lData.setForeground(EditorMainView.CINZA_TEXTO);
        lData.setBounds(340, 12, 110, 14);
        card.add(lData);

        // Titulo
        JLabel lTitulo = new JLabel("<html><b>" + n[0] + "</b></html>");
        lTitulo.setFont(new Font("Arial", Font.BOLD, 13));
        lTitulo.setForeground(EditorMainView.BRANCO);
        lTitulo.setBounds(16, 30, 430, 36);
        card.add(lTitulo);

        // Resumo
        JLabel lResumo = new JLabel("<html>" + n[3] + "</html>");
        lResumo.setFont(new Font("Arial", Font.PLAIN, 11));
        lResumo.setForeground(EditorMainView.CINZA_TEXTO);
        lResumo.setBounds(16, 68, 340, 36);
        card.add(lResumo);

        // Redator (linha abaixo do resumo)
        int yExtra = 104;
        if (temRedator) {
            JLabel lRed = new JLabel("Redator: " + n[4]);
            lRed.setFont(new Font("Arial", Font.PLAIN, 10));
            lRed.setForeground(new Color(140, 140, 160));
            lRed.setBounds(16, yExtra, 280, 12);
            card.add(lRed);
            yExtra += 14;
        }

        // Indicador de imagem associada
        if (temImagem) {
            JLabel lImg = new JLabel("Imagem: " + truncarCaminho(n[5]));
            lImg.setFont(new Font("Arial", Font.PLAIN, 10));
            lImg.setForeground(new Color(100, 130, 180));
            lImg.setBounds(16, yExtra, 340, 12);
            card.add(lImg);
        }

        // Botao editar
        JButton btnEditar = botaoAmarelo("Editar", 370, 68, 80, 26);
        btnEditar.addActionListener(e -> dialogEditarNoticia(n));
        card.add(btnEditar);

        // Botao publicar / despublicar
        if (!publicado) {
            JButton btnPublicar = botaoAmarelo("Publicar", 370, 36, 80, 26);
            btnPublicar.addActionListener(e -> {
                n[IDX_ESTADO] = "PUBLICADO";
                recarregar();
            });
            card.add(btnPublicar);
        } else {
            JButton btnDespublicar = botaoVermelho("Retirar", 370, 36, 80, 26);
            btnDespublicar.addActionListener(e -> {
                n[IDX_ESTADO] = "RASCUNHO";
                recarregar();
            });
            card.add(btnDespublicar);
        }

        return card;
    }

    // ── Dialogo de criar/editar noticia ──────────────────────────────────

    private void dialogEditarNoticia(String[] noticia) {
        boolean nova = (noticia == null);
        String tituloDialog = nova ? "Nova Noticia" : "Editar — " + noticia[0];

        JDialog d = novoDialog(tituloDialog, 480, 560);
        JPanel p = getPainelDialog(d);

        // Definição dos Placeholders para uma NOVA notícia
        String phTitulo  = "Insira o título do artigo...";
        String phTema    = "Ex: Portugal, Espanha, Eventos...";
        String phData    = "DD MM AAAA";
        String phRedator = "Nome do redator responsável...";
        String phCorpo   = "Escreva aqui o corpo completo do artigo informativo...";

        // Inicialização dos campos com o texto real ou com o Placeholder
        JTextField tfTitulo  = campoTexto(nova ? phTitulo : noticia[0],           20,  20, 420, 32);
        JTextField tfTema    = campoTexto(nova ? phTema : noticia[1],             20,  80, 200, 30);
        JTextField tfData    = campoTexto(nova ? phData : noticia[2],            240,  80, 140, 30);
        JTextField tfRedator = campoTexto(nova ? phRedator : noticia[4],          20, 140, 260, 30);

        JTextArea taCorpo = new JTextArea(nova ? phCorpo : noticia[3]);
        taCorpo.setFont(new Font("Arial", Font.PLAIN, 12));
        taCorpo.setBackground(new Color(30, 55, 100));
        taCorpo.setLineWrap(true);
        taCorpo.setWrapStyleWord(true);
        taCorpo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 80, 130), 1),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));

        // Configuração visual inicial dos placeholders (Cinzento se for nova)
        if (nova) {
            tfTitulo.setForeground(EditorMainView.CINZA_TEXTO);
            tfTema.setForeground(EditorMainView.CINZA_TEXTO);
            tfData.setForeground(EditorMainView.CINZA_TEXTO);
            tfRedator.setForeground(EditorMainView.CINZA_TEXTO);
            taCorpo.setForeground(EditorMainView.CINZA_TEXTO);
        } else {
            tfTitulo.setForeground(EditorMainView.BRANCO);
            tfTema.setForeground(EditorMainView.BRANCO);
            tfData.setForeground(EditorMainView.BRANCO);
            tfRedator.setForeground(EditorMainView.BRANCO);
            taCorpo.setForeground(EditorMainView.BRANCO);
        }

        // ── FOCUS LISTENERS PARA OS COMPONENTES ─────────────────────────────
        tfTitulo.addFocusListener(criarFocusListener(tfTitulo, phTitulo));
        tfTema.addFocusListener(criarFocusListener(tfTema, phTema));
        tfData.addFocusListener(criarFocusListener(tfData, phData));
        tfRedator.addFocusListener(criarFocusListener(tfRedator, phRedator));

        taCorpo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (taCorpo.getText().equals(phCorpo)) {
                    taCorpo.setText("");
                    taCorpo.setForeground(EditorMainView.BRANCO);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (taCorpo.getText().trim().isEmpty()) {
                    taCorpo.setText(phCorpo);
                    taCorpo.setForeground(EditorMainView.CINZA_TEXTO);
                }
            }
        });

        JScrollPane scrollCorpo = new JScrollPane(taCorpo);
        scrollCorpo.setBounds(20, 210, 420, 110);
        scrollCorpo.setBorder(null);

        // Campo de caminho da imagem (so leitura — preenchido pelo JFileChooser)
        JTextField tfImagem = campoTexto(nova || noticia[5].isBlank() ? "Sem imagem selecionada" : noticia[5], 20, 350, 320, 30);
        tfImagem.setEditable(false);

        // Botao importar imagem
        JButton btnImagem = new JButton("Import");
        btnImagem.setFont(new Font("Arial", Font.BOLD, 11));
        btnImagem.setBackground(new Color(40, 70, 130));
        btnImagem.setForeground(EditorMainView.BRANCO);
        btnImagem.setBounds(350, 350, 90, 30);
        btnImagem.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Selecionar imagem");
            fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Imagens (JPG, PNG, GIF)", "jpg", "jpeg", "png", "gif"));
            if (fc.showOpenDialog(d) == JFileChooser.APPROVE_OPTION) {
                tfImagem.setText(fc.getSelectedFile().getAbsolutePath());
            }
        });

        // Estado
        String[] estadosOpc = {"RASCUNHO", "PUBLICADO"};
        JComboBox<String> cbEstado = new JComboBox<>(estadosOpc);
        cbEstado.setBackground(new Color(30, 55, 100));
        cbEstado.setForeground(EditorMainView.BRANCO);
        cbEstado.setBounds(20, 410, 160, 30);

        // Preenche se for edicao
        if (!nova) {
            cbEstado.setSelectedItem(noticia[IDX_ESTADO]);
        }

        // Labels
        p.add(labelCampo("Titulo", 20,  5));       p.add(tfTitulo);
        p.add(labelCampo("Tema", 20, 65));         p.add(tfTema);
        p.add(labelCampo("Data", 240, 65));        p.add(tfData);
        p.add(labelCampo("Redator", 20, 125));     p.add(tfRedator);
        p.add(labelCampo("Corpo do artigo", 20, 195)); p.add(scrollCorpo);
        p.add(labelCampo("Imagem", 20, 335));      p.add(tfImagem); p.add(btnImagem);
        p.add(labelCampo("Estado", 20, 395));      p.add(cbEstado);

        // Botao guardar
        JButton btnGuardar = botaoAmarelo("Guardar", 20, 460, 130, 34);
        btnGuardar.addActionListener(e -> {
            String tituloStr = tfTitulo.getText().trim();
            String corpoStr = taCorpo.getText().trim();
            String temaStr = tfTema.getText().trim();
            String redatorStr = tfRedator.getText().trim();
            String dataStr = tfData.getText().trim();
            String estadoStr = (String) cbEstado.getSelectedItem();
            String imagemPath = tfImagem.getText().equals("Sem imagem selecionada") ? "" : tfImagem.getText();

            // CORREÇÃO 5.1
            if (tituloStr.isEmpty() || tituloStr.equals(phTitulo) ||
                    corpoStr.isEmpty() || corpoStr.equals(phCorpo) ||
                    temaStr.isEmpty() || temaStr.equals(phTema) ||
                    dataStr.isEmpty() || dataStr.equals(phData) ||
                    redatorStr.isEmpty() || redatorStr.equals(phRedator)) {

                JOptionPane.showMessageDialog(d, "Erro: Todos os campos textuais (Título, Tema, Data, Redator e Corpo) devem ser preenchidos validamente!", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (nova) {
                noticias.add(0, new String[]{tituloStr, temaStr, dataStr, corpoStr, redatorStr, imagemPath, estadoStr});
            } else {
                noticia[0] = tituloStr;
                noticia[1] = temaStr;
                noticia[2] = dataStr;
                noticia[3] = corpoStr;
                noticia[4] = redatorStr;
                noticia[5] = imagemPath;
                noticia[IDX_ESTADO] = estadoStr;
            }
            d.dispose();
            recarregar();
        });

        // Botao eliminar (apenas em edicao)
        JButton btnEliminar = nova ? null : botaoVermelho("Eliminar", 170, 460, 100, 34);
        if (btnEliminar != null) {
            btnEliminar.addActionListener(e -> {
                if (JOptionPane.showConfirmDialog(d, "Tens a certeza que queres eliminar este artigo?", "Eliminar Artigo", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    noticias.remove(noticia);
                    d.dispose();
                    recarregar();
                }
            });
            p.add(btnEliminar);
        }

        p.add(btnGuardar);
        d.setVisible(true);
    }

    @Override
    protected void recarregar() {
        contentPanel.removeAll();
        construirConteudo();
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ── Auxiliar ─────────────────────────────────────────────────────────

    //FocusListeners reutilizáveis para os JTextFields
    private FocusListener criarFocusListener(JTextField tf, String placeholder) {
        return new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (tf.getText().equals(placeholder)) {
                    tf.setText("");
                    tf.setForeground(EditorMainView.BRANCO);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (tf.getText().trim().isEmpty()) {
                    tf.setText(placeholder);
                    tf.setForeground(EditorMainView.CINZA_TEXTO);
                }
            }
        };
    }

    /** Mostra apenas o nome do ficheiro em vez do caminho completo no card. */
    private String truncarCaminho(String caminho) {
        if (caminho == null || caminho.isBlank()) return "";
        File f = new File(caminho);
        return f.getName();
    }
}