package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.Objects;


public class Equipa {

    private String nome;
    private String grupo;
    private String selecionador;
    private int numJogadores;

    public Equipa(String nome, String grupo) {
        this.nome = nome;
        this.grupo = grupo;
        this.selecionador = "";
        this.numJogadores = 0;
    }

    public Equipa(String nome, String grupo, String selecionador, int numJogadores) {
        this.nome = nome;
        this.grupo = grupo;
        this.selecionador = selecionador;
        this.numJogadores = numJogadores;
    }

    public String getNome()          { return nome; }
    public String getGrupo()         { return grupo; }
    public String getSelecionador()  { return selecionador; }
    public int    getNumJogadores()  { return numJogadores; }

    public void setNome(String nome)                   { this.nome = nome; }
    public void setGrupo(String grupo)                 { this.grupo = grupo; }
    public void setSelecionador(String selecionador)   { this.selecionador = selecionador; }
    public void setNumJogadores(int numJogadores)      { this.numJogadores = numJogadores; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Equipa outra)) return false;

        return Objects.equals(
                nome,
                outra.nome
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }
}