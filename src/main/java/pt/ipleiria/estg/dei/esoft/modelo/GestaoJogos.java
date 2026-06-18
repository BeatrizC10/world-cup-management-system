package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Gere a lista de jogos do torneio.
 * Cobre as operações de GestaoJogosView:
 *  - Agendar, editar, registar resultado, registar ocorrência.
 */
public class GestaoJogos {

    private List<Jogo> jogos;

    public GestaoJogos() {
        jogos = new LinkedList<>();
    }

    public boolean agendarJogo(Jogo jogo) {
        if (jogos.contains(jogo)) return false;
        jogos.add(jogo);
        return true;
    }
    public boolean removerJogo(Jogo jogo) {
        return jogos.remove(jogo);
    }

    //
    public boolean registarResultado(Jogo jogo, int golosCasa, int golosFora) {
        if (!Jogo.isResultadoValido(golosCasa, golosFora)) return false;
        if (jogo.isTerminado()) return false;
        jogo.setGolosCasa(golosCasa);
        jogo.setGolosFora(golosFora);
        jogo.setEstado(Jogo.Estado.TERMINADO);
        return true;
    }

    public boolean registarOcorrencia(Jogo jogo, Ocorrencia ocorrencia) {
        if (!Ocorrencia.isMinutoValido(ocorrencia.getMinuto())) return false;
        return jogo.adicionarOcorrencia(ocorrencia);
    }

    public List<Jogo> getJogosPorEstado(Jogo.Estado estado) {
        return jogos.stream()
                .filter(j -> j.getEstado() == estado)
                .collect(Collectors.toList());
    }

    public List<Jogo> getJogosPorEquipa(String nomeEquipa) {
        return jogos.stream()
                .filter(j -> j.getEquipaCasa().equalsIgnoreCase(nomeEquipa)
                        || j.getEquipaFora().equalsIgnoreCase(nomeEquipa))
                .collect(Collectors.toList());
    }

    public List<Jogo> getJogos() { return jogos; }
    public int     size()        { return jogos.size(); }
    public boolean isEmpty()     { return jogos.isEmpty(); }
}