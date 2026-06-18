package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.Objects;

/**
 * usado em GestaoJogosView / SistemaTorneio.
 */
public class Estadio {

    private String  nome;
    private String  cidade;
    private int     capacidade;
    private boolean disponivel;
    // --Construtores --------------------------


    public Estadio(String nome, String cidade, int capacidade) {
        this.nome        = nome;
        this.cidade      = cidade;
        this.capacidade  = capacidade;
        this.disponivel  = true;
    }

    public Estadio(String nome, String cidade, int capacidade, boolean disponivel) {
        this.nome        = nome;
        this.cidade      = cidade;
        this.capacidade  = capacidade;
        this.disponivel  = disponivel;
    }

    // --- Getters / Setters --------------------------

    public String  getNome()                       {
        return nome; }
    public void    setNome(String nome)            { this.nome = nome; }

    public String  getCidade()                     { return cidade; }
    public void    setCidade(String cidade)        { this.cidade = cidade; }

    public int     getCapacidade()                 { return capacidade; }
    public void    setCapacidade(int capacidade)   { this.capacidade = capacidade; }

    public boolean isDisponivel()                  { return disponivel; }
    public void    setDisponivel(boolean d)        { this.disponivel = d; }

    // -----------------------------

    public static boolean isCapacidadeValida(int capacidade) {
        return capacidade > 0;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Estadio)) return false;
        return Objects.equals(this.nome, ((Estadio) o).nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }

    @Override
    public String toString() {
        return "Estadio{nome='" + nome + "', cidade='" + cidade
                + "', capacidade=" + capacidade + "}";
    }
}