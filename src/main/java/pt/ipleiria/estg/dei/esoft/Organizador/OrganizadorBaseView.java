package pt.ipleiria.estg.dei.esoft.Organizador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Classe base para todas as vistas do Organizador.
 */
public abstract class OrganizadorBaseView extends JFrame {

    protected JPanel contentPanel;

    public OrganizadorBaseView(String titulo, int largura, int altura) {
        setTitle("Torneios — " + titulo);
        setSize(largura, altura);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);
        setShape(new RoundRectangle2D.Double(0, 0, largura, altura, 20, 20));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(OrganizadorMainView.AZUL_FUNDO);

        // ── Barra de topo ──────────────────────────────────────────────────
        JPanel topBar = new JPanel(null);
        topBar.setBackground(OrganizadorMainView.AZUL_CARD);
        topBar.setPreferredSize(new Dimension(largura, 56));
        topBar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, OrganizadorMainView.AMARELO));

        JLabel btnVoltar = new JLabel("‹  Voltar");
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 13));
        btnVoltar.setForeground(OrganizadorMainView.AMARELO);
        btnVoltar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVoltar.setBounds(16, 16, 90, 24);
        btnVoltar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { dispose(); }
        });
        topBar.add(btnVoltar);

        JLabel lTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lTitulo.setForeground(OrganizadorMainView.BRANCO);
        lTitulo.setBounds(0, 15, largura, 26);
        topBar.add(lTitulo);

        root.add(topBar, BorderLayout.NORTH);

        // ── Área de conteúdo com scroll ────────────────────────────────────
        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(OrganizadorMainView.AZUL_FUNDO);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JScrollPane scroll = new JScrollPane(contentPanel);
        scroll.setBackground(OrganizadorMainView.AZUL_FUNDO);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(OrganizadorMainView.AZUL_FUNDO);
        scroll.getVerticalScrollBar().setUnitIncrement(12);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        root.add(scroll, BorderLayout.CENTER);

        // Arrastar janela
        Point[] drag = {new Point()};
        topBar.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) { drag[0] = e.getPoint(); }
        });
        topBar.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                setLocation(getX() + e.getX() - drag[0].x,
                        getY() + e.getY() - drag[0].y);
            }
        });

        add(root);
    }

    protected abstract void construirConteudo();

    // ── Helpers de UI ──────────────────────────────────────────────────────

    protected JLabel secaoTitulo(String texto) {
        JLabel l = new JLabel(texto.toUpperCase());
        l.setFont(new Font("Arial", Font.BOLD, 11));
        l.setForeground(OrganizadorMainView.AMARELO);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        l.setBorder(BorderFactory.createEmptyBorder(12, 0, 6, 0));
        return l;
    }

    protected JPanel novoCard(int altura) {
        JPanel card = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBackground(OrganizadorMainView.AZUL_CARD);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, altura));
        card.setPreferredSize(new Dimension(0, altura));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        return card;
    }

    protected Component espacamento(int h) {
        return Box.createRigidArea(new Dimension(0, h));
    }

    /** Botão de ação amarelo padrão */
    protected JButton botaoAmarelo(String texto, int x, int y, int w, int h) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 11));
        btn.setBackground(OrganizadorMainView.AMARELO);
        btn.setForeground(OrganizadorMainView.AZUL_FUNDO);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBounds(x, y, w, h);
        return btn;
    }

    /** Botão de ação vermelho (apagar/cancelar) */
    protected JButton botaoVermelho(String texto, int x, int y, int w, int h) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 11));
        btn.setBackground(OrganizadorMainView.VERMELHO);
        btn.setForeground(OrganizadorMainView.BRANCO);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBounds(x, y, w, h);
        return btn;
    }

    /** Campo de texto estilizado */
    protected JTextField campoTexto(String placeholder, int x, int y, int w, int h) {
        JTextField tf = new JTextField(placeholder);
        tf.setFont(new Font("Arial", Font.PLAIN, 12));
        tf.setBackground(new Color(30, 55, 100));
        tf.setForeground(OrganizadorMainView.CINZA_TEXTO);
        tf.setCaretColor(OrganizadorMainView.BRANCO);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 80, 130), 1),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        tf.setBounds(x, y, w, h);
        return tf;
    }

    /** Label de campo */
    protected JLabel labelCampo(String texto, int x, int y) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("Arial", Font.BOLD, 11));
        l.setForeground(OrganizadorMainView.CINZA_TEXTO);
        l.setBounds(x, y, 200, 16);
        return l;
    }

    /** Badge colorido */
    protected JLabel badge(String texto, Color fundo, Color cor) {
        JLabel l = new JLabel(texto, SwingConstants.CENTER) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        l.setOpaque(false);
        l.setBackground(fundo);
        l.setForeground(cor);
        l.setFont(new Font("Arial", Font.BOLD, 10));
        return l;
    }
}