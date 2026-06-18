package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.Objects;

/**
 * Representa um bilhete comprado por um adepto.
 * {jogo, data, categoria, setor, fila, assento}
 * usado em BilheteiraView.
 */
public class Bilhete {

    public enum Categoria { NORMAL, VIP }

    private String    jogo;       // eg: "Portugal vs Brasil"
    private String    data;       // e.g: "22 Jun 21:00"
    private Categoria categoria;
    private String    setor;
    private String    fila;
    private String    assento;
    private double    preco;

    // Construtores

    public Bilhete(String jogo, String data,
                   Categoria categoria,
                   String setor, String fila, String assento,
                   double preco) {
        this.jogo      = jogo;
        this.data      = data;
        this.categoria = categoria;
        this.setor     = setor;
        this.fila      = fila;
        this.assento   = assento;
        this.preco     = preco;
    }

    // Getters / Setters

    public String    getJogo()                     { return jogo; }
    public void      setJogo(String jogo)          { this.jogo = jogo; }

    public String    getData()                     { return data; }
    public void      setData(String data)          { this.data = data; }

    public Categoria getCategoria()                { return categoria; }
    public void      setCategoria(Categoria c)     { this.categoria = c; }

    public String    getSetor()                    { return setor; }
    public void      setSetor(String setor)        { this.setor = setor; }

    public String    getFila()                     { return fila; }
    public void      setFila(String fila)          { this.fila = fila; }

    public String    getAssento()                  { return assento; }
    public void      setAssento(String assento)    { this.assento = assento; }

    public double    getPreco()                    { return preco; }
    public void      setPreco(double preco)        { this.preco = preco; }

    // Lógica de validação
    public static boolean isPrecoValido(double preco) {
        return preco > 0;
    }

    // ── equals / hashCode ────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Bilhete)) return false;
        Bilhete outro = (Bilhete) o;
        return Objects.equals(this.jogo,    outro.jogo)
                && Objects.equals(this.setor,   outro.setor)
                && Objects.equals(this.fila,    outro.fila)
                && Objects.equals(this.assento, outro.assento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jogo, setor, fila, assento);
    }

    @Override
    public String toString() {
        return "Bilhete{" + jogo + " | " + categoria
                + " | Setor " + setor + " Fila " + fila + " Assento " + assento
                + " | " + preco + "€}";
    }
}