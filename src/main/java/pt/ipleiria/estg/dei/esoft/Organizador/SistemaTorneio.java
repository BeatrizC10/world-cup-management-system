package pt.ipleiria.estg.dei.esoft.Organizador;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SistemaTorneio {
    private static SistemaTorneio instanciaUnica;

    // Repositório Único de Dados (Centralizado)
    private final List<String[]> configuracoesBilheteira;
    private final List<String[]> equipas;
    private final Map<String, List<String[]>> jogadoresPorEquipa;
    private final List<String[]> jogos;
    private final List<String[]> estadios;
    private final List<String> equipasPorSortear;
    private final Map<String, List<String>> gruposSorteados;



    private SistemaTorneio() {
        // Inicializar com os  dados de teste padrão (Mock Data)
        configuracoesBilheteira = new ArrayList<>(List.of(
                new String[]{"Portugal vs Brasil",  "Lusail Stadium",  "Fase de Grupos",   "80",  "250", "10", "9"},
                new String[]{"França vs Espanha",   "Al Bayt Stadium", "Fase de Grupos",   "80",  "250", "60000", "8200"},
                new String[]{"Portugal vs França",  "Education City",  "Quartos de Final", "150", "500", "45000", "38900"}
        ));

        equipas = new ArrayList<>(List.of(
                new String[]{"Portugal",   "A", "Roberto Martínez", "7"},
                new String[]{"Brasil",     "A", "Dorival Júnior",   "7"},
                new String[]{"França",     "B", "Didier Deschamps", "7"},
                new String[]{"Espanha",    "B", "Luis de la Fuente","7"}
        ));

        jogadoresPorEquipa = new LinkedHashMap<>();
        // Inicializar aqui as listas internas dos  jogadores (conforme tinha na GestaoDesportivaView)

        jogos = new ArrayList<>(List.of(
                new String[]{"Portugal",  "Brasil",  "22 Jun 2026", "21:00", "Lusail Stadium",   "M. Oliver",    "TERMINADO", "2", "1"},
                new String[]{"França",    "Espanha", "23 Jun 2026", "18:00", "Al Bayt Stadium",  "C. Turpin",    "TERMINADO", "1", "1"},
                new String[]{"Portugal",  "França",  "27 Jun 2026", "21:00", "Education City",   "S. Marciniak", "AGENDADO",  "-", "-"}
        ));

        estadios = new ArrayList<>(List.of(
                new String[]{"Lusail Stadium",  "Lusail",   "89000", "Sim"},
                new String[]{"Al Bayt Stadium", "Al Khor",  "60000", "Sim"},
                new String[]{"Education City",  "Al Rayyan","45000", "Não"},
                new String[]{"Khalifa Stadium", "Doha",     "45000", "Sim"}
        ));

        equipasPorSortear = new ArrayList<>(List.of(
                "Portugal", "Brasil", "França", "Espanha", "Alemanha", "Japão", "EUA", "Marrocos",
                "Argentina", "Inglaterra", "Itália", "Holanda", "Bélgica", "Croácia", "Senegal", "Austrália"
        ));

        gruposSorteados = new LinkedHashMap<>();
    }

    public static synchronized SistemaTorneio getInstance() {
        if (instanciaUnica == null) {
            instanciaUnica = new SistemaTorneio();
        }
        return instanciaUnica;
    }

    private final Map<String, Integer> bilhetesCompradosPorJogo = new java.util.HashMap<>();
    public Map<String, Integer> getBilhetesCompradosPorJogo() { return bilhetesCompradosPorJogo; }

    public List<String[]> getConfiguracoesBilheteira() { return configuracoesBilheteira; }
    public List<String[]> getEquipas() { return equipas; }
    public Map<String, List<String[]>> getJogadoresPorEquipa() { return jogadoresPorEquipa; }
    public List<String[]> getJogos() { return jogos; }
    public List<String[]> getEstadios() { return estadios; }
    public List<String> getEquipasPorSortear() { return equipasPorSortear; }
    public Map<String, List<String>> getGruposSorteados() { return gruposSorteados; }
}