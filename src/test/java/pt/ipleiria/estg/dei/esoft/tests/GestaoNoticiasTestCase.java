package pt.ipleiria.estg.dei.esoft.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipleiria.estg.dei.esoft.modelo.GestaoNoticias;
import pt.ipleiria.estg.dei.esoft.modelo.Noticia;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para GestaoNoticias.
 * Requisitos avaliados: Validação do título, Unicidade e Gestão de estado (Publicar/Despublicar).
 * Feito por Guilherme Marques
 */
public class GestaoNoticiasTestCase {

    private GestaoNoticias gestao;
    private Noticia noticiaValida;

    @BeforeEach
    public void setUp() {
        gestao = new GestaoNoticias();
        noticiaValida = new Noticia(
                "Portugal vence Brasil",
                "Portugal",
                "15 Jun 2026",
                "Cristiano Ronaldo marcou dois golos."
        );
    }

    // ------------- R1: Não permitir título inválido (nulo ou vazio) -------------
    @Test
    public void testNaoPermitirTituloInvalido() {
        // Tenta criar notícia com título vazio (falha na validação estática)
        Noticia noticiaInvalida = new Noticia("", "Tema", "Data", "Corpo");

        boolean resultado = gestao.addNoticia(noticiaInvalida);

        assertFalse(resultado, "addNoticia deve retornar false ao tentar adicionar notícia com título vazio");
        assertEquals(0, gestao.size(), "A lista não deve conter a notícia inválida");
        assertTrue(gestao.isEmpty(), "A lista deve permanecer vazia");
    }

    // ------------- R2: Não permitir notícias duplicadas (mesmo título) -------------
    @Test
    public void testNaoPermitirNoticiasDuplicadas() {
        Noticia noticiaDuplicada = new Noticia(
                "Portugal vence Brasil", // Mesmo título da noticiaValida
                "Grupo A",
                "16 Jun 2026",
                "Outro corpo qualquer"
        );

        gestao.addNoticia(noticiaValida);
        boolean resultado = gestao.addNoticia(noticiaDuplicada);

        assertFalse(resultado, "addNoticia deve retornar false ao tentar adicionar notícia com título duplicado");
        assertEquals(1, gestao.size(), "A lista não deve conter duplicados — deve ter apenas 1 notícia");
    }

    // ------------- R3: Publicar e Despublicar apenas se a notícia existir na lista -------------
    @Test
    public void testPublicarDespublicarApenasSeExistir() {
        // --- 3.1: Cenário de sucesso (notícia existe) ---
        gestao.addNoticia(noticiaValida);
        assertTrue(noticiaValida.isRascunho(), "A notícia deve começar como RASCUNHO");

        boolean publicou = gestao.publicar(noticiaValida);
        assertTrue(publicou, "publicar deve retornar true para notícia existente");
        assertTrue(noticiaValida.isPublicada(), "O estado deve mudar para PUBLICADO");

        boolean despublicou = gestao.despublicar(noticiaValida);
        assertTrue(despublicou, "despublicar deve retornar true para notícia existente");
        assertTrue(noticiaValida.isRascunho(), "O estado deve voltar para RASCUNHO");

        // --- 3.2: Cenário de falha (notícia NÃO existe na lista) ---
        Noticia noticiaNaoAdicionada = new Noticia("Fora da lista", "Tema", "Data", "Corpo");

        boolean publicarInvalido = gestao.publicar(noticiaNaoAdicionada);
        assertFalse(publicarInvalido, "publicar deve retornar false para notícia que não está na lista");
        assertTrue(noticiaNaoAdicionada.isRascunho(), "O estado da notícia não deve ser alterado");
    }
}