package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import pt.ipleiria.estg.dei.esoft.*;

public class AdeptoMainView extends JFrame {

    // ── Paleta (igual ao Login) ─────────────────────────────────────────────
    static final Color AZUL_FUNDO   = new Color(15,  32,  65);
    static final Color AZUL_CARD    = new Color(22,  45,  90);
    static final Color AMARELO      = new Color(255, 200,   0);
    static final Color BRANCO       = new Color(255, 255, 255);
    static final Color CINZA_TEXTO  = new Color(180, 180, 180);
    static final Color AZUL_HOVER   = new Color(30,  58, 110);

    public AdeptoMainView() {
        setTitle("Torneios — Adepto");
        setSize(460, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);
        setShape(new RoundRectangle2D.Double(0, 0, 460, 620, 20, 20));

        JPanel root = new JPanel(null);
        root.setBackground(AZUL_FUNDO);

        // ── Cabeçalho ──────────────────────────────────────────────────────
        JLabel titulo = new JLabel("Torneios", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(AMARELO);
        titulo.setBounds(60, 40, 340, 36);
        root.add(titulo);

        JLabel subtitulo = new JLabel("Bem-vindo, Adepto", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitulo.setForeground(CINZA_TEXTO);
        subtitulo.setBounds(60, 82, 340, 22);
        root.add(subtitulo);

        JSeparator sep = new JSeparator();
        sep.setForeground(AZUL_CARD);
        sep.setBounds(40, 116, 380, 2);
        root.add(sep);

        // ── Botões de navegação ────────────────────────────────────────────
        String[][] opcoes = {
                {" Pontuação & Jogos",   "Resultados, calendário e detalhe"},
                {" Classificações",      "Tabelas de grupo e eliminatórias"},
                {" Equipas",             "Plantéis e histórico das seleções"},
                {" Estatísticas",        "Goleadores, assistências e mais"},
                {" Bilheteira",          "Comprar e gerir bilhetes"},
                {" Notícias & Eventos",  "Feed de notícias do campeonato"},
        };

        int y = 136;
        for (int i = 0; i < opcoes.length; i++) {
            final int idx = i;
            JPanel card = criarCard(opcoes[i][0], opcoes[i][1], idx);
            card.setBounds(40, y, 380, 58);
            root.add(card);
            y += 70;
        }

        // ── Rodapé / logout ────────────────────────────────────────────────
        JLabel logout = new JLabel("← Sair da conta", SwingConstants.LEFT);
        logout.setFont(new Font("Arial", Font.PLAIN, 12));
        logout.setForeground(CINZA_TEXTO);
        logout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logout.setBounds(40, 578, 180, 24);
        logout.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                dispose();
                new LoginView_v2();
            }
            public void mouseEntered(MouseEvent e) { logout.setForeground(AMARELO); }
            public void mouseExited(MouseEvent e)  { logout.setForeground(CINZA_TEXTO); }
        });
        root.add(logout);

        // Arrastar janela sem barra de título
        Point[] drag = {new Point()};
        root.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) { drag[0] = e.getPoint(); }
        });
        root.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                setLocation(getX() + e.getX() - drag[0].x,
                        getY() + e.getY() - drag[0].y);
            }
        });

        add(root);
        setVisible(true);
    }

    // ── Fábrica de card de navegação ────────────────────────────────────────
    private JPanel criarCard(String titulo, String subtitulo, int idx) {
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
        card.setBackground(AZUL_CARD);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lTitulo = new JLabel(titulo);
        lTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lTitulo.setForeground(BRANCO);
        lTitulo.setBounds(16, 8, 320, 22);
        card.add(lTitulo);

        JLabel lSub = new JLabel(subtitulo);
        lSub.setFont(new Font("Arial", Font.PLAIN, 11));
        lSub.setForeground(CINZA_TEXTO);
        lSub.setBounds(16, 30, 320, 18);
        card.add(lSub);

        JLabel seta = new JLabel("›");
        seta.setFont(new Font("Arial", Font.BOLD, 22));
        seta.setForeground(AMARELO);
        seta.setBounds(348, 14, 24, 30);
        card.add(seta);

        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { card.setBackground(AZUL_HOVER); card.repaint(); }
            public void mouseExited(MouseEvent e)  { card.setBackground(AZUL_CARD);  card.repaint(); }
            public void mouseClicked(MouseEvent e) { abrirVista(idx); }
        });
        return card;
    }

    private void abrirVista(int idx) {
        switch (idx) {
            case 0 -> new PontuacaoJogosView();
            case 1 -> new ClassificacoesView();
            case 2 -> new EquipasView();
            case 3 -> new EstatisticasView();
            case 4 -> new BilheteiraView();
            case 5 -> new NoticiasEventosView();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AdeptoMainView::new);
    }
}