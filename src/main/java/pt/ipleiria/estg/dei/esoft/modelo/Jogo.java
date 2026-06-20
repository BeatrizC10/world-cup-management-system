package pt.ipleiria.estg.dei.esoft.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * usado em GestaoJogosView / SistemaTorneio.
 */
public class Jogo {
    //Equipa 1 e Equipa2 é ambiguo

    public enum Estado { AGENDADO, EM_CURSO, TERMINADO }

    private String          equipaCasa;
    private String          equipaFora;
    private String          data;
    private String          hora;
    private String          estadio;
    private String          arbitro;
    private Estado          estado;
    private int             golosCasa;
    private int             golosFora;
    private List<Ocorrencia> ocorrencias;

    // Construtores

    public Jogo(String equipaCasa, String equipaFora,
                String data, String hora, String estadio) {
        this.equipaCasa  = equipaCasa;
        this.equipaFora  = equipaFora;
        this.data        = data;
        this.hora        = hora;
        this.estadio     = estadio;
        this.arbitro     = "";
        this.estado      = Estado.AGENDADO;
        this.golosCasa   = 0;
        this.golosFora   = 0;
        this.ocorrencias = new ArrayList<>();
    }

    public Jogo(String equipaCasa, String equipaFora,
                String data, String hora, String estadio,
                String arbitro, Estado estado,
                int golosCasa, int golosFora) {
        this.equipaCasa  = equipaCasa;
        this.equipaFora  = equipaFora;
        this.data        = data;
        this.hora        = hora;
        this.estadio     = estadio;
        this.arbitro     = arbitro;
        this.estado      = estado;
        this.golosCasa   = golosCasa;
        this.golosFora   = golosFora;
        this.ocorrencias = new ArrayList<>();
    }

    // Getters / Setters

    public String  getEquipaCasa()                   { return equipaCasa; }
    public void    setEquipaCasa(String e)           { this.equipaCasa = e; }

    public String  getEquipaFora()                   { return equipaFora; }
    public void    setEquipaFora(String e)           { this.equipaFora = e; }

    public String  getData()                         { return data; }
    public void    setData(String data)              { this.data = data; }

    public String  getHora()                         { return hora; }
    public void    setHora(String hora)              { this.hora = hora; }

    public String  getEstadio()                      { return estadio; }
    public void    setEstadio(String estadio)        { this.estadio = estadio; }

    public String  getArbitro()                      { return arbitro; }
    public void    setArbitro(String arbitro)        { this.arbitro = arbitro; }

    public Estado  getEstado()                       { return estado; }
    public void    setEstado(Estado estado)          { this.estado = estado; }

    public int     getGolosCasa()                    { return golosCasa; }
    public void    setGolosCasa(int g)               { this.golosCasa = g; }

    public int     getGolosFora()                    { return golosFora; }
    public void    setGolosFora(int g)               { this.golosFora = g; }

    public List<Ocorrencia> getOcorrencias()         { return ocorrencias; }

    // ── Lógica ───────────────────────────────────────────────────────────

    public boolean isTerminado()  { return estado == Estado.TERMINADO; }
    public boolean isEmCurso()    { return estado == Estado.EM_CURSO;  }
    public boolean isAgendado()   { return estado == Estado.AGENDADO;  }


    public boolean adicionarOcorrencia(Ocorrencia o) {
        if (estado == Estado.AGENDADO) return false;
        ocorrencias.add(o);
        return true;
    }


    public String getResultado() {
        if (estado == Estado.AGENDADO) return "– – –";
        return golosCasa + " – " + golosFora;
    }

    public static boolean isResultadoValido(int golosCasa, int golosFora) {
        return golosCasa >= 0 && golosFora >= 0;
    }

    //--------------------------
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Jogo)) return false;
        Jogo outro = (Jogo) o;
        return Objects.equals(this.equipaCasa, outro.equipaCasa)
                && Objects.equals(this.equipaFora, outro.equipaFora)
                && Objects.equals(this.data,       outro.data)
                && Objects.equals(this.hora,       outro.hora);
    }

    @Override
    public int hashCode() {
        return Objects.hash(equipaCasa, equipaFora, data, hora);
    }

    @Override
    public String toString() {
        return "Jogo{" + equipaCasa + " vs " + equipaFora + " | " + data + " " + hora + " | " + estado + " | " + getResultado() + "}";
    }
}