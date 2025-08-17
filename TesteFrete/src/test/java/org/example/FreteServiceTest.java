package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FreteServiceTest {

    @Test
    public void testFreteGratis() {
        double resultado1 = FreteService.calcularFrete(120.0, 10);
        double resultado2 = FreteService.calcularFrete(100.0, 2);

        assertEquals(0.0, resultado1, 0.0001);
        assertEquals(0.0, resultado2, 0.0001);
    }

    @Test
    public void testFreteDistAte3Km() {
        double resultado = FreteService.calcularFrete(50.0, 2.5);
        assertEquals(6.99, resultado, 0.0001);
    }

    @Test
    public void testFreteDistEntre3e6Km() {
        double resultado = FreteService.calcularFrete(50.0, 5.0);
        assertEquals(9.99, resultado, 0.0001);
    }

    @Test
    public void testFreteDistMaiorQue6Km() {
        double resultado = FreteService.calcularFrete(50.0, 7.0);
        assertEquals(14.99, resultado, 0.0001);
    }
}
