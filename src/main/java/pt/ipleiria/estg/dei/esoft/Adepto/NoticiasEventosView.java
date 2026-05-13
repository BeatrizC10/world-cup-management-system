package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NoticiasEventosView extends AdeptoBaseView {

    // {título, tema, data, resumo}
    private static final String[][] NOTICIAS = {
            {"Portugal vence Brasil com bis de Ronaldo",
                    "Portugal", "15 Jun 2026",
                    "Cristiano Ronaldo marcou dois golos e liderou Portugal à vitória frente ao Brasil na fase de grupos."},
            {"Espanha goleia na estreia",
                    "Espanha", "16 Jun 2026",
                    "A seleção espanhola venceu por 3-0 e mostrou o melhor futebol da jornada."},
            {"Alemanha e Japão empatam num jogo intenso",
                    "Alemanha", "16 Jun 2026",
                    "Um empate a uma bola num duelo muito disputado entre duas equipas de grande qualidade."},
            {"Cerimónia de abertura do Mundial 2026",
                    "Eventos", "14 Jun 2026",
                    "A cerimónia de abertura decorreu no Lusail Stadium com um espetáculo de luz e som."},
    };

    private static final String[] FILTROS = {"Todos", "Portugal", "Espanha", "Alemanha", "Eventos"};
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
            atualizarEstiloBotao(btn, filtro);

            btn.addActionListener(e -> {
                filtroAtivo = filtro;
                contentPanel.removeAll();
                construirConteudo();
                contentPanel.revalidate();
                contentPanel.repaint();
            });

            p.add(btn);
        }
        return p;
    }

    private void atualizarEstiloBotao(JButton btn, String filtro) {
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
        for (String[] n : NOTICIAS) {
            if (filtroAtivo.equals("Todos") || n[1].equals(filtroAtivo)) {
                contentPanel.add(cardNoticia(n));
                contentPanel.add(espacamento(8));
                alguma = true;
            }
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
        JPanel card = novoCard(96);

        // Tema badge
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

        // Resumo
        JLabel lResumo = new JLabel("<html>" + n[3] + "</html>");
        lResumo.setFont(new Font("Arial", Font.PLAIN, 11));
        lResumo.setForeground(AdeptoMainView.CINZA_TEXTO);
        lResumo.setBounds(16, 62, 400, 28);
        card.add(lResumo);

        // Clique para abrir notícia completa
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(null,
                        "<html><b>" + n[0] + "</b><br><br>" + n[3] + "<br><br><i>" + n[2] + "</i></html>",
                        "Notícia",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        return card;
    }
}