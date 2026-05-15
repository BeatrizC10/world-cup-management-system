package pt.ipleiria.estg.dei.esoft;

import pt.ipleiria.estg.dei.esoft.Adepto.AdeptoMainView;
import pt.ipleiria.estg.dei.esoft.Editor.EditorMainView;
import pt.ipleiria.estg.dei.esoft.Organizador.OrganizadorMainView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Vista de seleção de torneio — aparece após o login para todos os perfis.
 * O perfil é passado como parâmetro: "adepto", "editor", "organizador"
 */
public class TorneioSelectorView extends JFrame {

    private static final Color AZUL_FUNDO  = new Color(15,  32,  65);
    private static final Color AZUL_CARD   = new Color(22,  45,  90);
    private static final Color AMARELO     = new Color(255, 200,   0);
    private static final Color BRANCO      = new Color(255, 255, 255);
    private static final Color CINZA_TEXTO = new Color(180, 180, 180);
    private static final Color AZUL_HOVER  = new Color(30,  58, 110);

    // {nome, pais, ano, equipas, estado}
    private static final String[][] TORNEIOS = {
            {"FIFA World Cup 2026", "EUA / Canadá / México", "2026", "48", "A DECORRER"},
            // Adicionar mais torneios aqui no futuro
    };

    private final String perfil;

    public TorneioSelectorView(String perfil) {
        this.perfil = perfil;

        setTitle("Torneios — Selecionar Torneio");
        setSize(460, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);
        setShape(new RoundRectangle2D.Double(0, 0, 460, 480, 20, 20));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(AZUL_FUNDO);

        // ── Topo ──────────────────────────────────────────────────────────
        JPanel topBar = new JPanel(null);
        topBar.setBackground(AZUL_CARD);
        topBar.setPreferredSize(new Dimension(460, 56));
        topBar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, AMARELO));

        JLabel lTitulo = new JLabel("Selecionar Torneio", SwingConstants.CENTER);
        lTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lTitulo.setForeground(BRANCO);
        lTitulo.setBounds(0, 15, 460, 26);
        topBar.add(lTitulo);


        root.add(topBar, BorderLayout.NORTH);

        // ── Conteúdo ──────────────────────────────────────────────────────
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(AZUL_FUNDO);
        content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lSub = new JLabel("Escolhe o torneio a que te pretendes dirigir:");
        lSub.setFont(new Font("Arial", Font.PLAIN, 12));
        lSub.setForeground(CINZA_TEXTO);
        lSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(lSub);
        content.add(Box.createRigidArea(new Dimension(0, 16)));

        for (String[] t : TORNEIOS) {
            content.add(cardTorneio(t));
            content.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AZUL_FUNDO);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        root.add(scroll, BorderLayout.CENTER);

        // ── Rodapé ────────────────────────────────────────────────────────
        JLabel logout = new JLabel("← Sair da conta");
        logout.setFont(new Font("Arial", Font.PLAIN, 12));
        logout.setForeground(CINZA_TEXTO);
        logout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logout.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 0));
        logout.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { dispose(); new LoginView_v2(); }
            public void mouseEntered(MouseEvent e) { logout.setForeground(AMARELO); }
            public void mouseExited(MouseEvent e)  { logout.setForeground(CINZA_TEXTO); }
        });
        root.add(logout, BorderLayout.SOUTH);

        // Arrastar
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
        setVisible(true);
    }

    private JPanel cardTorneio(String[] t) {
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
        card.setBackground(AZUL_CARD);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        card.setPreferredSize(new Dimension(0, 100));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Badge estado
        Color badgeCor = t[4].equals("A DECORRER") ? new Color(30, 160, 80) : new Color(30, 50, 90);
        JLabel lBadge = new JLabel(t[4]) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        lBadge.setOpaque(false);
        lBadge.setBackground(badgeCor);
        lBadge.setForeground(BRANCO);
        lBadge.setFont(new Font("Arial", Font.BOLD, 10));
        lBadge.setHorizontalAlignment(SwingConstants.CENTER);
        lBadge.setBounds(16, 10, 100, 20);
        card.add(lBadge);

        JLabel lNome = new JLabel(t[0]);
        lNome.setFont(new Font("Arial", Font.BOLD, 15));
        lNome.setForeground(AMARELO);
        lNome.setBounds(16, 32, 340, 24);
        card.add(lNome);

        JLabel lLocal = new JLabel(t[1]);
        lLocal.setFont(new Font("Arial", Font.PLAIN, 11));
        lLocal.setForeground(CINZA_TEXTO);
        lLocal.setBounds(16, 56, 240, 16);
        card.add(lLocal);

        JLabel lEquipas = new JLabel(t[3] + " equipas");
        lEquipas.setFont(new Font("Arial", Font.PLAIN, 11));
        lEquipas.setForeground(CINZA_TEXTO);
        lEquipas.setBounds(16, 74, 140, 16);
        card.add(lEquipas);

        JLabel seta = new JLabel("›");
        seta.setFont(new Font("Arial", Font.BOLD, 26));
        seta.setForeground(AMARELO);
        seta.setBounds(400, 34, 30, 36);
        card.add(seta);

        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { card.setBackground(AZUL_HOVER); card.repaint(); }
            public void mouseExited(MouseEvent e)  { card.setBackground(AZUL_CARD);  card.repaint(); }
            public void mouseClicked(MouseEvent e) { entrarTorneio(t[0]); }
        });

        return card;
    }

    private void entrarTorneio(String nomeTorneio) {
        dispose();
        switch (perfil) {
            case "editor"      -> {
                EditorMainView v =
                        new EditorMainView();
                v.setTorneio(nomeTorneio);
            }
            case "organizador" -> {
               OrganizadorMainView v =
                        new OrganizadorMainView();
                v.setTorneio(nomeTorneio);
            }
            default -> {
                AdeptoMainView v =
                        new AdeptoMainView();
                v.setTorneio(nomeTorneio);
            }
        }
    }
}