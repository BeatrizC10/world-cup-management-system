package pt.ipleiria.estg.dei.esoft.Adepto;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * Vista de detalhe de uma noticia — abre a partir de NoticiasEventosView.
 * Mostra imagem opcional no topo (adaptada à largura da vista),
 * nome do redator, titulo, data e corpo completo.
 *
 * Estrutura do array de noticia (indices):
 *   0 - titulo
 *   1 - tema
 *   2 - data
 *   3 - corpo
 *   4 - redator  -> optional
 *   5 - caminhoImagem -> optional
 */
public class NoticiaDetalheView extends AdeptoBaseView {

    // Largura interna disponivel para conteudo (vista tem 460px, padding 16+16)
    private static final int LARGURA_CONTEUDO = 428;

    private final String[] noticia;

    public NoticiaDetalheView(String[] noticia) {
        super(noticia[0], 460, 640);
        this.noticia = noticia;
        construirConteudo();
        setVisible(true);
    }

    @Override
    protected void construirConteudo() {

        // ── Imagem opcional ───────────────────────────────────────────────
        String caminhoImg = (noticia.length > 5) ? noticia[5] : "";
        if (caminhoImg != null && !caminhoImg.isBlank()) {
            JPanel painelImg = carregarImagem(caminhoImg);
            if (painelImg != null) {
                contentPanel.add(painelImg);
                contentPanel.add(espacamento(14));
            }
        }

        // ── Tema badge ────────────────────────────────────────────────────
        JPanel topMeta = new JPanel(null);
        topMeta.setOpaque(false);
        topMeta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        topMeta.setPreferredSize(new Dimension(0, 22));
        topMeta.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lTema = new JLabel(noticia[1].toUpperCase());
        lTema.setFont(new Font("Arial", Font.BOLD, 10));
        lTema.setForeground(AdeptoMainView.AMARELO);
        lTema.setBounds(0, 4, 200, 16);
        topMeta.add(lTema);

        JLabel lData = new JLabel(noticia[2]);
        lData.setFont(new Font("Arial", Font.PLAIN, 10));
        lData.setForeground(AdeptoMainView.CINZA_TEXTO);
        lData.setBounds(320, 4, 108, 16);
        topMeta.add(lData);

        contentPanel.add(topMeta);
        contentPanel.add(espacamento(8));

        // ── Titulo ────────────────────────────────────────────────────────
        JTextArea taTitulo = new JTextArea(noticia[0]);
        taTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        taTitulo.setForeground(AdeptoMainView.BRANCO);
        taTitulo.setBackground(AdeptoMainView.AZUL_FUNDO);
        taTitulo.setLineWrap(true);
        taTitulo.setWrapStyleWord(true);
        taTitulo.setEditable(false);
        taTitulo.setFocusable(false);
        taTitulo.setBorder(null);
        taTitulo.setOpaque(false);
        taTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        taTitulo.setMaximumSize(new Dimension(LARGURA_CONTEUDO, Integer.MAX_VALUE));
        contentPanel.add(taTitulo);
        contentPanel.add(espacamento(10));

        // ── Separador ─────────────────────────────────────────────────────
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(40, 70, 120));
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(sep);
        contentPanel.add(espacamento(10));

        // ── Redator ───────────────────────────────────────────────────────
        String redator = (noticia.length > 4 && noticia[4] != null && !noticia[4].isBlank())
                ? noticia[4] : "";
        if (!redator.isBlank()) {
            JPanel painelRedator = new JPanel(null);
            painelRedator.setOpaque(false);
            painelRedator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
            painelRedator.setPreferredSize(new Dimension(0, 20));
            painelRedator.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel lRedLabel = new JLabel("Redator: ");
            lRedLabel.setFont(new Font("Arial", Font.BOLD, 11));
            lRedLabel.setForeground(AdeptoMainView.CINZA_TEXTO);
            lRedLabel.setBounds(0, 2, 60, 16);
            painelRedator.add(lRedLabel);

            JLabel lRedNome = new JLabel(redator);
            lRedNome.setFont(new Font("Arial", Font.PLAIN, 11));
            lRedNome.setForeground(AdeptoMainView.BRANCO);
            lRedNome.setBounds(60, 2, 300, 16);
            painelRedator.add(lRedNome);

            contentPanel.add(painelRedator);
            contentPanel.add(espacamento(12));
        }

        // ── Corpo do artigo ───────────────────────────────────────────────
        JTextArea taCorpo = new JTextArea(noticia[3]);
        taCorpo.setFont(new Font("Arial", Font.PLAIN, 13));
        taCorpo.setForeground(new Color(210, 210, 210));
        taCorpo.setBackground(AdeptoMainView.AZUL_FUNDO);
        taCorpo.setLineWrap(true);
        taCorpo.setWrapStyleWord(true);
        taCorpo.setEditable(false);
        taCorpo.setFocusable(false);
        taCorpo.setBorder(null);
        taCorpo.setOpaque(false);
        taCorpo.setAlignmentX(Component.LEFT_ALIGNMENT);
        taCorpo.setMaximumSize(new Dimension(LARGURA_CONTEUDO, Integer.MAX_VALUE));
        contentPanel.add(taCorpo);
        contentPanel.add(espacamento(24));
    }

    /**
     * Carrega a imagem do caminho indicado, escala-a para caber na largura
     * da vista mantendo a proporcao, e devolve um JPanel que a renderiza.
     * Devolve null se nao for possivel carregar.
     */
    private JPanel carregarImagem(String caminho) {
        try {
            File f = new File(caminho);
            if (!f.exists()) return null;

            BufferedImage original = ImageIO.read(f);
            if (original == null) return null;

            // Calcular altura proporcional para a largura disponivel
            int novaLargura = LARGURA_CONTEUDO;
            int novaAltura  = (int) ((double) original.getHeight()
                    / original.getWidth() * novaLargura);

            // Limitar altura maxima a ~220px para nao dominar a vista
            if (novaAltura > 220) {
                novaAltura  = 220;
                novaLargura = (int) ((double) original.getWidth()
                        / original.getHeight() * novaAltura);
            }

            Image scaled = original.getScaledInstance(
                    novaLargura, novaAltura, Image.SCALE_SMOOTH);
            ImageIcon icon = new ImageIcon(scaled);

            final int largFinal  = novaLargura;
            final int altFinal   = novaAltura;

            JPanel painelImg = new JPanel(null) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    // centrar horizontalmente
                    int x = (getWidth() - largFinal) / 2;
                    g.drawImage(icon.getImage(), x, 0, largFinal, altFinal, this);
                }
            };
            painelImg.setOpaque(false);
            painelImg.setBackground(AdeptoMainView.AZUL_FUNDO);
            painelImg.setMaximumSize(new Dimension(Integer.MAX_VALUE, altFinal));
            painelImg.setPreferredSize(new Dimension(LARGURA_CONTEUDO, altFinal));
            painelImg.setAlignmentX(Component.LEFT_ALIGNMENT);

            return painelImg;

        } catch (Exception ex) {
            // Imagem invalida ou inacessivel — ignora silenciosamente
            return null;
        }
    }
}