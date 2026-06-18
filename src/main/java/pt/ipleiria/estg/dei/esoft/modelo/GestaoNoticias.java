package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Gere as notícias criadas pelo Editor.
 * Cobre as operações de EditorNoticiasView + NoticiasEventosView.
 */
public class GestaoNoticias {

    private List<Noticia> noticias;

    public GestaoNoticias() {
        noticias = new LinkedList<>();
    }

    public boolean addNoticia(Noticia noticia) {
        if (!Noticia.isTituloValido(noticia.getTitulo())) return false;
        if (noticias.contains(noticia)) return false;
        noticias.add(noticia);
        return true;
    }
    public boolean removeNoticia(Noticia noticia) {
        return noticias.remove(noticia);
    }

    public boolean publicar(Noticia noticia) {
        if (!noticias.contains(noticia)) return false;
        noticia.publicar();
        return true;
    }

    public boolean despublicar(Noticia noticia) {
        if (!noticias.contains(noticia)) return false;
        noticia.despublicar();
        return true;
    }

    public List<Noticia> getPublicadas() {
        return noticias.stream()
                .filter(Noticia::isPublicada)
                .collect(Collectors.toList());
    }

    public List<Noticia> getRascunhos() {
        return noticias.stream()
                .filter(Noticia::isRascunho)
                .collect(Collectors.toList());
    }

    /**
     * Pesquisa notícias pelo tema (case-insensitive).
     */
    public List<Noticia> getByTema(String tema) {
        return noticias.stream()
                .filter(n -> n.getTema().equalsIgnoreCase(tema))
                .collect(Collectors.toList());
    }

    public List<Noticia> getNoticias() { return noticias; }
    public int     size()              { return noticias.size(); }
    public boolean isEmpty()           { return noticias.isEmpty(); }
}