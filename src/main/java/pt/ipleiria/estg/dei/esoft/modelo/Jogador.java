package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.Objects;

/**
 * usado em GestaoJogosView / GestaoDesportivaView.
 */
public class Jogador {

    public static final String[] POSICOES_VALIDAS = {"GR", "DC", "LD", "LE", "MC", "AV", "EX"};

    private String nome;
    private String equipa;
    private String posicao;
    private int    golos;
    private int    assistencias;
    private int    cartoesAmarelos;
    private int    cartoesVermelhos;
    private int    numeroCamisola;

    // -------- Construtores ---------------------------------------

    public Jogador(String nome, String equipa, String posicao) {
        this.nome             = nome;
        this.equipa           = equipa;
        this.posicao          = posicao;
        this.golos            = 0;
        this.assistencias     = 0;
        this.cartoesAmarelos  = 0;
        this.cartoesVermelhos = 0;
        this.numeroCamisola   = 0;
    }

    public Jogador(String nome, String equipa, String posicao,
                   int golos, int assistencias,
                   int cartoesAmarelos, int cartoesVermelhos) {
        this.nome             = nome;
        this.equipa           = equipa;
        this.posicao          = posicao;
        this.golos            = golos;
        this.assistencias     = assistencias;
        this.cartoesAmarelos  = cartoesAmarelos;
        this.cartoesVermelhos = cartoesVermelhos;
    }

    //-- Getters / Setters---------------------------------------

    public String getNome()                          { return nome; }
    public void   setNome(String nome)               { this.nome = nome; }

    public String getEquipa()                        { return equipa; }
    public void   setEquipa(String equipa)           { this.equipa = equipa; }

    public String getPosicao()                       { return posicao; }
    public void   setPosicao(String posicao)         { this.posicao = posicao; }

    public int    getGolos()                         { return golos; }
    public void   setGolos(int golos)                { this.golos = golos; }

    public int    getAssistencias()                  { return assistencias; }
    public void   setAssistencias(int a)             { this.assistencias = a; }

    public int    getCartoesAmarelos()               { return cartoesAmarelos; }
    public void   setCartoesAmarelos(int c)          { this.cartoesAmarelos = c; }

    public int    getCartoesVermelhos()              { return cartoesVermelhos; }
    public void   setCartoesVermelhos(int c)         { this.cartoesVermelhos = c; }

    public int    getNumeroCamisola()                { return numeroCamisola; }
    public void   setNumeroCamisola(int n)           { this.numeroCamisola = n; }


    public static boolean isPosicaoValida(String posicao) {
        for (String p : POSICOES_VALIDAS) {
            if (p.equals(posicao)) return true;
        }
        return false;
    }

    public static boolean isNumeroCamisolaValido(int numero) {
        return numero >= 1 && numero <= 99;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Jogador)) return false;
        Jogador outro = (Jogador) o;
        return Objects.equals(this.nome,   outro.nome)
                && Objects.equals(this.equipa, outro.equipa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, equipa);
    }

    @Override
    public String toString() {
        return "Jogador{nome='" + nome + "', equipa='" + equipa
                + "', posicao='" + posicao + "'}";
    }
}