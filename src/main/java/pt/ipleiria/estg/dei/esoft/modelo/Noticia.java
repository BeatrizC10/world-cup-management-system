package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.Objects;

/**
 * Representa uma notícia/evento criada pelo Editor.
 * {titulo, tema, data, corpo, redator, caminhoImagem, estado}
 * usado em EditorNoticiasView / NoticiasEventosView.
 *
 * Estados possíveis: RASCUNHO | PUBLICADO
 */
public class Noticia {

    public enum Estado { RASCUNHO, PUBLICADO }

    private String titulo;
    private String tema;
    private String data;
    private String corpo;
    private String redator;
    private String caminhoImagem;
    private Estado estado;

    // Construtores

    public Noticia(String titulo, String tema, String data, String corpo) {
        this.titulo        = titulo;
        this.tema          = tema;
        this.data          = data;
        this.corpo         = corpo;
        this.redator       = "";
        this.caminhoImagem = "";
        this.estado        = Estado.RASCUNHO;
    }

    public Noticia(String titulo, String tema, String data, String corpo,
                   String redator, String caminhoImagem, Estado estado) {
        this.titulo        = titulo;
        this.tema          = tema;
        this.data          = data;
        this.corpo         = corpo;
        this.redator       = redator;
        this.caminhoImagem = caminhoImagem;
        this.estado        = estado;
    }

    // Getters / Setters

    public String getTitulo()                           { return titulo; }
    public void   setTitulo(String titulo)              { this.titulo = titulo; }

    public String getTema()                             { return tema; }
    public void   setTema(String tema)                  { this.tema = tema; }

    public String getData()                             { return data; }
    public void   setData(String data)                  { this.data = data; }

    public String getCorpo()                            { return corpo; }
    public void   setCorpo(String corpo)                { this.corpo = corpo; }

    public String getRedator()                          { return redator; }
    public void   setRedator(String redator)            { this.redator = redator; }

    public String getCaminhoImagem()                    { return caminhoImagem; }
    public void   setCaminhoImagem(String caminho)      { this.caminhoImagem = caminho; }

    public Estado getEstado()                           { return estado; }
    public void   setEstado(Estado estado)              { this.estado = estado; }

    // lógica

    public boolean isPublicada()  { return estado == Estado.PUBLICADO; }
    public boolean isRascunho()   { return estado == Estado.RASCUNHO;  }

    public void publicar()        { this.estado = Estado.PUBLICADO; }
    public void despublicar()     { this.estado = Estado.RASCUNHO;  }

    public boolean temImagem()    { return caminhoImagem != null && !caminhoImagem.isBlank(); }
    public boolean temRedator()   { return redator       != null && !redator.isBlank(); }


    public static boolean isTituloValido(String titulo) {
        return titulo != null && !titulo.isBlank();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Noticia)) return false;
        return Objects.equals(this.titulo, ((Noticia) o).titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo);
    }

    @Override
    public String toString() {
        return "Noticia{titulo='" + titulo + "', estado=" + estado + "}";
    }
}