package pt.ipleiria.estg.dei.esoft.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipleiria.estg.dei.esoft.modelo.Equipa;
import pt.ipleiria.estg.dei.esoft.modelo.GestaoEquipas;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários à lógica de gestão de equipas.
 * Autor : João Fernandes
 */
public class GestaoEquipasTestCase {

    private GestaoEquipas gestao;

    @BeforeEach
    public void setUp() {
        gestao = new GestaoEquipas();
    }

    // ------------- R1: Adicionar equipa -------------

    @Test
    public void testAdicionarEquipa() {
        Equipa portugal = new Equipa("Portugal", "A", "Roberto Martínez", 26);

        boolean resultado = gestao.addEquipa(portugal);

        assertTrue(resultado, "addEquipa deve retornar true ao adicionar uma equipa nova");
        assertEquals(1, gestao.size(), "A lista deve ter exatamente 1 equipa após a adição");
        assertSame(portugal, gestao.getEquipas().get(0),
                "A equipa na lista deve ser a mesma instância adicionada");
    }

    // ------------- R2: Não permitir duplicados -------------

    @Test
    public void testNaoPermitirEquipasDuplicadas() {
        Equipa portugal1 = new Equipa("Portugal", "A");
        Equipa portugal2 = new Equipa("Portugal", "B"); // mesmo nome, grupo diferente

        gestao.addEquipa(portugal1);
        boolean resultado = gestao.addEquipa(portugal2);

        assertFalse(resultado, "addEquipa deve retornar false ao tentar adicionar equipa duplicada");
        assertEquals(1, gestao.size(), "A lista não deve conter duplicados — deve ter apenas 1 equipa");
    }

    // -------------R3: Remover equipa ---------------------------------------


    @Test
    public void testRemoverEquipa() {
        Equipa brasil = new Equipa("Brasil", "A", "Dorival Júnior", 26);
        gestao.addEquipa(brasil);
        assertEquals(1, gestao.size(), "Deve ter 1 equipa antes de remover");

        boolean resultado = gestao.removeEquipa(brasil);

        assertTrue(resultado, "removeEquipa deve retornar true ao remover uma equipa existente");
        assertTrue(gestao.isEmpty(), "A lista deve estar vazia após remover a única equipa");
    }
}