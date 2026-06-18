package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.Objects;

/**
 * Representa uma ocorrência num jogo (golo, cartão, substituição).
 * Corresponde ao diálogo de Ocorrências em GestaoJogosView.
 */
public class Ocorrencia {

    public enum Tipo {
        GOLO, CARTAO_AMARELO, CARTAO_VERMELHO, SUBSTITUICAO
    }

    private Tipo   tipo;
    private String jogador;
    private String equipa;
    private int    minuto;

    // Construtores

    public Ocorrencia(Tipo tipo, String jogador, String equipa, int minuto) {
        this.tipo    = tipo;
        this.jogador = jogador;
        this.equipa  = equipa;
        this.minuto  = minuto;
    }

    // Getters / Setters

    public Tipo   getTipo()                    { return tipo; }
    public void   setTipo(Tipo tipo)           { this.tipo = tipo; }

    public String getJogador()                 { return jogador; }
    public void   setJogador(String jogador)   { this.jogador = jogador; }

    public String getEquipa()                  { return equipa; }
    public void   setEquipa(String equipa)     { this.equipa = equipa; }

    public int    getMinuto()                  { return minuto; }
    public void   setMinuto(int minuto)        { this.minuto = minuto; }

    //Lógica de validação


    public static boolean isMinutoValido(int minuto) {
        return minuto >= 1 && minuto <= 120;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Ocorrencia)) return false;
        Ocorrencia outra = (Ocorrencia) o;
        return this.tipo    == outra.tipo
                && Objects.equals(this.jogador, outra.jogador)
                && Objects.equals(this.equipa,  outra.equipa)
                && this.minuto  == outra.minuto;
    }

    @Override
    public int hashCode() {
        return Objects.hash(tipo, jogador, equipa, minuto);
    }

    @Override
    public String toString() {
        return minuto + "' " + tipo + " — " + jogador + " (" + equipa + ")";
    }
}