package br.com.projeto;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    @Test
    public void somaTest() {

        int resultado = 2 + 2;

        Assertions.assertEquals(4, resultado);
    }
}