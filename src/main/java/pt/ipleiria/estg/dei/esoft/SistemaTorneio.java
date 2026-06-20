package pt.ipleiria.estg.dei.esoft;

import java.util.*;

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
    private final List<String[]> noticias;
    private final Map<String, List<String[]>> eventosPorJogo;
    private final Map<String, Integer> bilhetesCompradosPorJogo;




    private SistemaTorneio() {
        // Inicializar com os  dados de teste padrão (Mock Data)
        configuracoesBilheteira = new ArrayList<>(List.of(
                new String[]{"Portugal vs Brasil", "Lusail Stadium", "Fase de Grupos", "80", "250", "89000", "12450"},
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

        noticias = new ArrayList<>(List.of(
                new String[]{
                        "Portugal vence Brasil com bis de Ronaldo",
                        "Portugal", "22 Jun 2026",
                        "Cristiano Ronaldo marcou dois golos e liderou Portugal à vitória frente ao Brasil na fase de grupos. Uma exibição memorável do capitão das quinas.",
                        "João Silva", "", "PUBLICADO"
                },
                new String[]{
                        "França e Espanha empatam num clássico europeu",
                        "França", "23 Jun 2026",
                        "O duelo entre França e Espanha terminou com um empate a uma bola num jogo muito disputado. Mbappé abriu o marcador mas Morata igualou ainda na primeira parte.",
                        "Maria Costa", "", "PUBLICADO"
                },
                new String[]{
                        "Portugal e França medem forças nos quartos de final",
                        "Portugal", "27 Jun 2026",
                        "O grande duelo dos quartos de final está marcado para dia 27 de junho. Portugal e França voltam a cruzar-se após o histórico encontro de 2016.",
                        "Ana Ferreira", "", "PUBLICADO"
                },
                new String[]{
                        "Cerimónia de abertura do Mundial 2026",
                        "Eventos", "14 Jun 2026",
                        "A cerimónia de abertura decorreu no Lusail Stadium com um espetáculo de luz e som que reuniu mais de 80 mil espetadores.",
                        "Carlos Mendes", "", "PUBLICADO"
                }
        ));

        eventosPorJogo = new LinkedHashMap<>();

        List<String[]> eventosPortugalBrasil = new ArrayList<>(List.of(
                new String[]{"23'", "C. Ronaldo",   "Portugal", "Golo"},
                new String[]{"45'", "Neymar Jr.",   "Brasil",   "Golo"},
                new String[]{"67'", "B. Fernandes", "Portugal", "Golo"},
                new String[]{"71'", "G. Jesus",     "Brasil",   "Amarelo"},
                new String[]{"88'", "R. Leão",      "Portugal", "Substituição"}
        ));
        eventosPorJogo.put("Portugal vs Brasil", eventosPortugalBrasil);

        List<String[]> eventosFrancaEspanha = new ArrayList<>(List.of(
                new String[]{"18'", "K. Mbappé",  "França",   "Golo"},
                new String[]{"42'", "Morata",     "Espanha",  "Golo"},
                new String[]{"55'", "Tchouaméni", "França",   "Amarelo"},
                new String[]{"78'", "Rodri",      "Espanha",  "Substituição"}
        ));
        eventosPorJogo.put("França vs Espanha", eventosFrancaEspanha);

        bilhetesCompradosPorJogo = new HashMap<>();
    }

    public static synchronized SistemaTorneio getInstance() {
        if (instanciaUnica == null) {
            instanciaUnica = new SistemaTorneio();
        }
        return instanciaUnica;
    }


    public List<String[]> getConfiguracoesBilheteira() { return configuracoesBilheteira; }
    public List<String[]> getEquipas() { return equipas; }
    public Map<String, List<String[]>> getJogadoresPorEquipa() { return jogadoresPorEquipa; }
    public List<String[]> getJogos() { return jogos; }
    public List<String[]> getEstadios() { return estadios; }
    public List<String> getEquipasPorSortear() { return equipasPorSortear; }
    public Map<String, List<String>> getGruposSorteados() { return gruposSorteados; }
    public Map<String, List<String[]>> getEventosPorJogo()     { return eventosPorJogo; }
    public List<String[]> getNoticias()                        { return noticias; }
    public Map<String, Integer> getBilhetesCompradosPorJogo()  { return bilhetesCompradosPorJogo; }

    // ── Helpers de lógica ─────────────────────────────────────────────────

    public List<String[]> getEventosDoJogo(String eq1, String eq2) {
        String chave = eq1 + " vs " + eq2;
        if (eventosPorJogo.containsKey(chave)) return eventosPorJogo.get(chave);
        String chaveInversa = eq2 + " vs " + eq1;
        if (eventosPorJogo.containsKey(chaveInversa)) return eventosPorJogo.get(chaveInversa);
        return new ArrayList<>();
    }

    public List<String[]> getTodosJogadores() {
        List<String[]> todos = new ArrayList<>();
        for (Map.Entry<String, List<String[]>> entry : jogadoresPorEquipa.entrySet()) {
            String nomeEquipa = entry.getKey();
            for (String[] j : entry.getValue()) {
                // Cria uma cópia com o nome da equipa injetado (índice 7)
                String[] comEquipa = new String[8];
                System.arraycopy(j, 0, comEquipa, 0, Math.min(j.length, 7));
                comEquipa[7] = nomeEquipa;
                todos.add(comEquipa);
            }
        }
        return todos;
    }

    public List<String[]> calcularClassificacao(String grupo) {
        // Recolher equipas do grupo
        Map<String, int[]> stats = new LinkedHashMap<>();
        // int[]: 0=J, 1=V, 2=E, 3=D, 4=GM, 5=GS
        for (String[] eq : equipas) {
            if (eq[1].equalsIgnoreCase(grupo)) {
                stats.put(eq[0], new int[6]);
            }
        }

        Map<String, StringBuilder> formas = new LinkedHashMap<>();
        for (String nome : stats.keySet()) formas.put(nome, new StringBuilder());

        // Processar jogos terminados deste grupo
        for (String[] jogo : jogos) {
            if (!jogo[6].equals("TERMINADO")) continue;
            String eq1 = jogo[0], eq2 = jogo[1];
            if (!stats.containsKey(eq1) || !stats.containsKey(eq2)) continue;

            int g1, g2;
            try {
                g1 = Integer.parseInt(jogo[7]);
                g2 = Integer.parseInt(jogo[8]);
            } catch (NumberFormatException e) { continue; }

            int[] s1 = stats.get(eq1), s2 = stats.get(eq2);
            s1[0]++; s2[0]++;           // jogos
            s1[4] += g1; s1[5] += g2;  // GM/GS equipa 1
            s2[4] += g2; s2[5] += g1;  // GM/GS equipa 2

            if (g1 > g2) {
                s1[1]++; s2[3]++;
                formas.get(eq1).append("V"); formas.get(eq2).append("D");
            } else if (g1 < g2) {
                s2[1]++; s1[3]++;
                formas.get(eq2).append("V"); formas.get(eq1).append("D");
            } else {
                s1[2]++; s2[2]++;
                formas.get(eq1).append("E"); formas.get(eq2).append("E");
            }
        }

        // Construir resultado: {nome, J, V, E, D, GM, GS, Pts, forma}
        List<String[]> resultado = new ArrayList<>();
        for (Map.Entry<String, int[]> entry : stats.entrySet()) {
            int[] s = entry.getValue();
            int pts = s[1] * 3 + s[2];
            resultado.add(new String[]{
                    entry.getKey(),
                    String.valueOf(s[0]), String.valueOf(s[1]),
                    String.valueOf(s[2]), String.valueOf(s[3]),
                    String.valueOf(s[4]), String.valueOf(s[5]),
                    String.valueOf(pts),
                    formas.getOrDefault(entry.getKey(), new StringBuilder()).toString()
            });
        }

        // Ordenar por pontos desc, depois DG desc
        resultado.sort((a, b) -> {
            int ptsDiff = Integer.parseInt(b[7]) - Integer.parseInt(a[7]);
            if (ptsDiff != 0) return ptsDiff;
            int dgA = Integer.parseInt(a[5]) - Integer.parseInt(a[6]);
            int dgB = Integer.parseInt(b[5]) - Integer.parseInt(b[6]);
            return dgB - dgA;
        });

        return resultado;
    }

    public List<String> getGruposExistentes() {
        List<String> grupos = new ArrayList<>();
        for (String[] eq : equipas) {
            if (!grupos.contains(eq[1])) grupos.add(eq[1]);
        }
        return grupos;
    }
}