package pt.ipleiria.estg.dei.esoft.Adepto;

import pt.ipleiria.estg.dei.esoft.SistemaTorneio;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Vista de Notícias e Eventos do Adepto.
 * Lê as notícias do SistemaTorneio — as mesmas que o Editor gere.
 * Só mostra notícias com estado "PUBLICADO".
 */
public class NoticiasEventosView extends AdeptoBaseView {

    private final List<String[]> noticias = SistemaTorneio.getInstance().getNoticias();
    private static final int IDX_ESTADO = 6;

    private String filtroAtivo = "Todos";

    public NoticiasEventosView() {
        super("Notícias & Eventos", 460, 640);
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {
        contentPanel.add(secaoTitulo("Filtrar por"));
        contentPanel.add(painelFiltros());
        contentPanel.add(espacamento(12));
        contentPanel.add(secaoTitulo("Últimas Notícias"));
        mostrarNoticias();
    }

    /**
     * Constrói os botões de filtro dinamicamente a partir dos temas
     * das notícias publicadas — nao fixos.
     */
    private JPanel painelFiltros() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Sempre "Todos" primeiro
        adicionarBotaoFiltro(p, "Todos");

        // Temas únicos das notícias publicadas, por ordem de aparição
        for (String[] n : noticias) {
            if (!n[IDX_ESTADO].equals("PUBLICADO")) continue;
            String tema = n[1];
            // Verificar se já existe botão para este tema
            boolean jaExiste = false;
            for (Component c : p.getComponents()) {
                if (c instanceof JButton && ((JButton) c).getText().equals(tema)) {
                    jaExiste = true;
                    break;
                }
            }
            if (!jaExiste) adicionarBotaoFiltro(p, tema);
        }

        return p;
    }

    private void adicionarBotaoFiltro(JPanel p, String filtro) {
        JButton btn = new JButton(filtro);
        btn.setFont(new Font("Arial", Font.BOLD, 11));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        actualizarEstilo(btn, filtro);
        btn.addActionListener(e -> {
            filtroAtivo = filtro;
            contentPanel.removeAll();
            construirConteudo();
            contentPanel.revalidate();
            contentPanel.repaint();
        });
        p.add(btn);
    }

    private void actualizarEstilo(JButton btn, String filtro) {
        if (filtro.equals(filtroAtivo)) {
            btn.setBackground(AdeptoMainView.AMARELO);
            btn.setForeground(AdeptoMainView.AZUL_FUNDO);
        } else {
            btn.setBackground(AdeptoMainView.AZUL_CARD);
            btn.setForeground(AdeptoMainView.CINZA_TEXTO);
        }
    }

    private void mostrarNoticias() {
        boolean alguma = false;
        for (String[] n : noticias) {
            // Só mostra notícias PUBLICADAS
            if (!n[IDX_ESTADO].equals("PUBLICADO")) continue;
            // Aplica filtro de tema
            if (!filtroAtivo.equals("Todos") && !n[1].equals(filtroAtivo)) continue;

            contentPanel.add(cardNoticia(n));
            contentPanel.add(espacamento(8));
            alguma = true;
        }

        if (!alguma) {
            JLabel lVazio = new JLabel("Sem notícias para este filtro.");
            lVazio.setFont(new Font("Arial", Font.PLAIN, 12));
            lVazio.setForeground(AdeptoMainView.CINZA_TEXTO);
            lVazio.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(lVazio);
        }
    }

    private JPanel cardNoticia(String[] n) {
        // n: {título, tema, data, corpo, redator, caminhoImagem, estado}
        boolean temRedator = n.length > 4 && n[4] != null && !n[4].isBlank();
        JPanel card = novoCard(temRedator ? 110 : 96);

        // Tema
        JLabel lTema = new JLabel(n[1]);
        lTema.setFont(new Font("Arial", Font.BOLD, 10));
        lTema.setForeground(AdeptoMainView.AMARELO);
        lTema.setBounds(16, 10, 140, 14);
        card.add(lTema);

        // Data
        JLabel lData = new JLabel(n[2]);
        lData.setFont(new Font("Arial", Font.PLAIN, 10));
        lData.setForeground(AdeptoMainView.CINZA_TEXTO);
        lData.setBounds(300, 10, 110, 14);
        card.add(lData);

        // Título
        JLabel lTitulo = new JLabel("<html><b>" + n[0] + "</b></html>");
        lTitulo.setFont(new Font("Arial", Font.BOLD, 13));
        lTitulo.setForeground(AdeptoMainView.BRANCO);
        lTitulo.setBounds(16, 26, 400, 34);
        card.add(lTitulo);

        // Resumo (primeiros 120 caracteres do corpo)
        String resumo = n[3].length() > 120 ? n[3].substring(0, 120) + "…" : n[3];
        JLabel lResumo = new JLabel("<html>" + resumo + "</html>");
        lResumo.setFont(new Font("Arial", Font.PLAIN, 11));
        lResumo.setForeground(AdeptoMainView.CINZA_TEXTO);
        lResumo.setBounds(16, 62, 400, 28);
        card.add(lResumo);

        // Redator (se existir)
        if (temRedator) {
            JLabel lRed = new JLabel("Por " + n[4]);
            lRed.setFont(new Font("Arial", Font.PLAIN, 10));
            lRed.setForeground(new Color(140, 140, 160));
            lRed.setBounds(16, 92, 300, 14);
            card.add(lRed);
        }

        // Clique abre detalhe completo (NoticiaDetalheView se existir, senão dialog)
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new NoticiaDetalheView(n);
            }
        });

        return card;
    }
}