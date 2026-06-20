package pt.ipleiria.estg.dei.esoft.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipleiria.estg.dei.esoft.modelo.Bilhete;
import pt.ipleiria.estg.dei.esoft.modelo.GestaoBilheteira;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para GestaoBilheteira.
 * Requisitos avaliados: Integridade de dados, Cálculo financeiro e Ocupação.
 * Feito por Beatriz Capucho - 2232118
 */
public class GestaoBilheteiraTestCase {

    private GestaoBilheteira gestao;

    @BeforeEach
    public void setUp() {
        // Inicializa com 100 lugares, 20 (normal) e 50 (vip)
        gestao = new GestaoBilheteira(100, 20, 50);
    }

    // Requisito 1: Não permitir bilhetes duplicados
    @Test
    public void testNaoPermitirBilheteDuplicado() {
        Bilhete b1 = new Bilhete("PT vs BR", "22 Jun 21:00", Bilhete.Categoria.NORMAL, "A", "1", "1", 20.000);

        gestao.comprarBilhete(b1);
        boolean resultado = gestao.comprarBilhete(b1); // Tentar comprar o mesmo bilhete

        assertFalse(resultado, "O sistema não deve permitir a compra do mesmo bilhete (lugar ocupado)");
        assertEquals(1, gestao.getLugaresVendidos(), "A lista não deve conter duplicados");
    }

    // Requisito 2: Cálculo da receita total
    @Test
    public void testCalculoReceitaTotal() {
        Bilhete b1 = new Bilhete("PT vs BR", "22 Jun 21:00", Bilhete.Categoria.NORMAL, "A", "1", "1", 20.000);
        Bilhete b2 = new Bilhete("PT vs BR", "22 Jun 21:00", Bilhete.Categoria.VIP, "A", "1", "2", 50.000);

        gestao.comprarBilhete(b1);
        gestao.comprarBilhete(b2);

        // Receita esperada: 20 + 50 = 70.000
        assertEquals(70.000, gestao.getReceitaTotal(), 0.001, "A receita total deve ser a soma dos preços dos bilhetes");
    }

    // Requisito 3: Percentagem de Ocupação
    @Test
    public void testPercentagemOcupacao() {
        gestao.setLugaresTotal(200); // Alterar capacidade total para 200
        Bilhete b1 = new Bilhete("PT vs BR", "22 Jun 21:00", Bilhete.Categoria.NORMAL, "A", "1", "1", 20.000);

        gestao.comprarBilhete(b1);

        // 1 bilhete de 200 lugares = 0.5%, o int cast deve resultar em 0
        assertEquals(0, gestao.getPercentagemOcupacao(), "A percentagem de ocupação deve ser calculada corretamente");
    }
}