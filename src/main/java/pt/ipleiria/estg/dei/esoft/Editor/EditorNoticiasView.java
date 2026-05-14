package pt.ipleiria.estg.dei.esoft.Editor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Vista de Notícias & Eventos do Editor.
 */
public class EditorNoticiasView extends EditorBaseView {

    // {título, tema, data, resumo, estado} — estado: RASCUNHO / PUBLICADO
    private final List<String[]> noticias = new ArrayList<>(List.of(
            new String[]{"Portugal vence Brasil com bis de Ronaldo",
                    "Portugal", "15 Jun 2026",
                    "Cristiano Ronaldo marcou dois golos e liderou Portugal à vitória frente ao Brasil na fase de grupos.",
                    "PUBLICADO"},
            new String[]{"Espanha goleia na estreia",
                    "Espanha", "16 Jun 2026",
                    "A seleção espanhola venceu por 3-0 e mostrou o melhor futebol da jornada.",
                    "PUBLICADO"},
            new String[]{"Análise tática: França vs Alemanha",
                    "França", "17 Jun 2026",
                    "Um olhar aprofundado sobre as escolhas táticas de ambos os selecionadores.",
                    "RASCUNHO"},
            new String[]{"Cerimónia de abertura do Mundial 2026",
                    "Eventos", "14 Jun 2026",
                    "A cerimónia de abertura decorreu no Lusail Stadium com um espetáculo de luz e som.",
                    "PUBLICADO"}
    ));

    private String filtroAtivo = "Todos";
    private static final String[] FILTROS = {"Todos", "Rascunhos", "Publicados"};

    public EditorNoticiasView() {
        super("Notícias & Eventos", 540, 700);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        // Botão nova notícia
        JPanel topoAcoes = new JPanel(null);
        topoAcoes.setOpaque(false);
        topoAcoes.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        topoAcoes.setPreferredSize(new Dimension(0, 44));
        topoAcoes.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnNova = botaoAmarelo("+ Nova Notícia", 0, 8, 150, 30);
        btnNova.addActionListener(e -> dialogEditarNoticia(null));
        topoAcoes.add(btnNova);

        contentPanel.add(topoAcoes);

        // Filtros
        contentPanel.add(secaoTitulo("Filtrar"));
        contentPanel.add(painelFiltros());
        contentPanel.add(espacamento(8));

        // Lista de notícias
        contentPanel.add(secaoTitulo("Artigos"));
        boolean algum = false;
        for (String[] n : noticias) {
            boolean mostrar = filtroAtivo.equals("Todos")
                    || (filtroAtivo.equals("Rascunhos")  && n[4].equals("RASCUNHO"))
                    || (filtroAtivo.equals("Publicados") && n[4].equals("PUBLICADO"));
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
        JPanel card = novoCard(112);

        // Badge estado
        boolean publicado = n[4].equals("PUBLICADO");
        Color badgeFundo = publicado ? new Color(30, 90, 50) : new Color(60, 50, 20);
        Color badgeCor   = publicado ? new Color(120, 230, 140) : new Color(255, 200, 80);
        JLabel lBadge = badge(n[4], badgeFundo, badgeCor);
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

        // Título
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

        // Botão editar
        JButton btnEditar = botaoAmarelo("Editar", 370, 68, 80, 26);
        btnEditar.addActionListener(e -> dialogEditarNoticia(n));
        card.add(btnEditar);

        // Botão publicar / despublicar
        if (!publicado) {
            JButton btnPublicar = botaoAmarelo("Publicar", 370, 36, 80, 26);
            btnPublicar.addActionListener(e -> {
                n[4] = "PUBLICADO";
                recarregar();
            });
            card.add(btnPublicar);
        } else {
            JButton btnDespublicar = botaoVermelho("Retirar", 370, 36, 80, 26);
            btnDespublicar.addActionListener(e -> {
                n[4] = "RASCUNHO";
                recarregar();
            });
            card.add(btnDespublicar);
        }

        return card;
    }

    // ── Diálogo de criar/editar notícia ───────────────────────────────────

    private void dialogEditarNoticia(String[] noticia) {
        boolean nova = (noticia == null);
        String tituloDialog = nova ? "Nova Notícia" : "Editar — " + noticia[0];

        JDialog d = novoDialog(tituloDialog, 480, 500);
        JPanel p = getPainelDialog(d);

        JTextField tfTitulo = campoTexto("Título do artigo", 20, 20, 420, 32);
        JTextField tfTema   = campoTexto("Tema (ex: Portugal, Eventos...)", 20, 80, 200, 30);
        JTextField tfData   = campoTexto("DD Mmm AAAA", 240, 80, 140, 30);

        JTextArea taResumo = new JTextArea();
        taResumo.setFont(new Font("Arial", Font.PLAIN, 12));
        taResumo.setBackground(new Color(30, 55, 100));
        taResumo.setForeground(EditorMainView.CINZA_TEXTO);
        taResumo.setCaretColor(EditorMainView.BRANCO);
        taResumo.setLineWrap(true);
        taResumo.setWrapStyleWord(true);
        taResumo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 80, 130), 1),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        JScrollPane scrollResumo = new JScrollPane(taResumo);
        scrollResumo.setBounds(20, 150, 420, 120);
        scrollResumo.setBorder(null);

        String[] estadosOpc = {"RASCUNHO", "PUBLICADO"};
        JComboBox<String> cbEstado = new JComboBox<>(estadosOpc);
        cbEstado.setBackground(new Color(30, 55, 100));
        cbEstado.setForeground(EditorMainView.BRANCO);
        cbEstado.setBounds(20, 300, 160, 30);

        // Preenche se for edição
        if (!nova) {
            tfTitulo.setText(noticia[0]);
            tfTema.setText(noticia[1]);
            tfData.setText(noticia[2]);
            taResumo.setText(noticia[3]);
            cbEstado.setSelectedItem(noticia[4]);
        }

        p.add(labelCampo("Título", 20, 5));           p.add(tfTitulo);
        p.add(labelCampo("Tema", 20, 65));             p.add(tfTema);
        p.add(labelCampo("Data", 240, 65));            p.add(tfData);
        p.add(labelCampo("Corpo do artigo", 20, 135)); p.add(scrollResumo);
        p.add(labelCampo("Estado", 20, 285));          p.add(cbEstado);

        JButton btnGuardar = botaoAmarelo("Guardar", 20, 350, 130, 34);
        btnGuardar.addActionListener(e -> {
            if (tfTitulo.getText().isBlank()) return;
            if (nova) {
                noticias.add(0, new String[]{
                        tfTitulo.getText(), tfTema.getText(), tfData.getText(),
                        taResumo.getText(), (String) cbEstado.getSelectedItem()
                });
            } else {
                noticia[0] = tfTitulo.getText(); noticia[1] = tfTema.getText();
                noticia[2] = tfData.getText();   noticia[3] = taResumo.getText();
                noticia[4] = (String) cbEstado.getSelectedItem();
            }
            d.dispose(); recarregar();
        });

        JButton btnEliminar = nova ? null : botaoVermelho("Eliminar", 170, 350, 100, 34);
        if (btnEliminar != null) {
            btnEliminar.addActionListener(e -> {
                int conf = JOptionPane.showConfirmDialog(d,
                        "Tens a certeza que queres eliminar este artigo?",
                        "Eliminar Artigo", JOptionPane.YES_NO_OPTION);
                if (conf == JOptionPane.YES_OPTION) {
                    noticias.remove(noticia);
                    d.dispose(); recarregar();
                }
            });
            p.add(btnEliminar);
        }

        p.add(btnGuardar);
        d.setVisible(true);
    }
}