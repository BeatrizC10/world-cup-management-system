package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Classe base para todas as vistas do Adepto.
 * Fornece: fundo, barra de topo com título e botão voltar,
 * e um painel de conteúdo com scroll.
 */
public abstract class AdeptoBaseView extends JFrame {

    protected JPanel contentPanel;

    public AdeptoBaseView(String titulo, int largura, int altura) {
        setTitle("Torneios — " + titulo);
        setSize(largura, altura);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);
        setShape(new RoundRectangle2D.Double(0, 0, largura, altura, 20, 20));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(AdeptoMainView.AZUL_FUNDO);

        // ── Navbar ────────────────────────────────────────────
        JPanel topBar = new JPanel(null);
        topBar.setBackground(AdeptoMainView.AZUL_CARD);
        topBar.setPreferredSize(new Dimension(largura, 56));
        topBar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, AdeptoMainView.AMARELO));

        JLabel btnVoltar = new JLabel("‹  Voltar");
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 13));
        btnVoltar.setForeground(AdeptoMainView.AMARELO);
        btnVoltar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVoltar.setBounds(16, 16, 90, 24);
        btnVoltar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { dispose(); }
        });
        topBar.add(btnVoltar);

        JLabel lTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lTitulo.setForeground(AdeptoMainView.BRANCO);
        lTitulo.setBounds(0, 15, largura, 26);
        topBar.add(lTitulo);

        root.add(topBar, BorderLayout.NORTH);

        // ── Área de conteúdo com scroll ────────────────────────────────────
        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(AdeptoMainView.AZUL_FUNDO);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JScrollPane scroll = new JScrollPane(contentPanel);
        scroll.setBackground(AdeptoMainView.AZUL_FUNDO);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AdeptoMainView.AZUL_FUNDO);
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
//        construirConteudo();
//        setVisible(true);
    }

    /** Cada subclasse implementa aqui o seu conteúdo. */
    protected abstract void construirConteudo();

    // ── Helpers de UI ──────────────────────────────────────────────────────

    /** Título de secção dentro da vista */
    protected JLabel secaoTitulo(String texto) {
        JLabel l = new JLabel(texto.toUpperCase());
        l.setFont(new Font("Arial", Font.BOLD, 11));
        l.setForeground(AdeptoMainView.AMARELO);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        l.setBorder(BorderFactory.createEmptyBorder(12, 0, 6, 0));
        return l;
    }

    /** Card genérico arredondado */
    protected JPanel novoCard(int altura) {
        JPanel card = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBackground(AdeptoMainView.AZUL_CARD);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, altura));
        card.setPreferredSize(new Dimension(0, altura));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        return card;
    }

    /** Espaçamento vertical */
    protected Component espacamento(int h) {
        return Box.createRigidArea(new Dimension(0, h));
    }

    /** Label de valor destacado (ex: resultado "2 – 1") */
    protected JLabel labelDestaque(String texto) {
        JLabel l = new JLabel(texto, SwingConstants.CENTER);
        l.setFont(new Font("Arial", Font.BOLD, 20));
        l.setForeground(AdeptoMainView.AMARELO);
        return l;
    }

    /** Label normal branca */
    protected JLabel labelBranco(String texto, int size, boolean bold) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("Arial", bold ? Font.BOLD : Font.PLAIN, size));
        l.setForeground(AdeptoMainView.BRANCO);
        return l;
    }

    /** Label cinzenta (info secundária) */
    protected JLabel labelCinza(String texto, int size) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("Arial", Font.PLAIN, size));
        l.setForeground(AdeptoMainView.CINZA_TEXTO);
        return l;
    }

    /** Badge colorido (ex: fase, estado do jogo) */
    protected JLabel badge(String texto, Color fundo, Color texto2) {
        JLabel l = new JLabel(texto, SwingConstants.CENTER) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        l.setOpaque(false);
        l.setBackground(fundo);
        l.setForeground(texto2);
        l.setFont(new Font("Arial", Font.BOLD, 10));
        l.setPreferredSize(new Dimension(90, 20));
        l.setMaximumSize(new Dimension(90, 20));
        return l;
    }
}