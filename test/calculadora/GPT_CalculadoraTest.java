package calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Testes unitarios da calculadora")
public class GPT_CalculadoraTest {

    private Calculadora calculadora;

    @BeforeEach
    void inicializar() {
        calculadora = new Calculadora();
    }

    @Test
    @DisplayName("deve somar dois numeros positivos")
    void deveSomarDoisNumerosPositivos() {
        assertEquals(9, calculadora.soma(4, 5));
    }

    @Test
    @DisplayName("deve somar numeros com sinais diferentes")
    void deveSomarNumerosComSinaisDiferentes() {
        assertEquals(-3, calculadora.soma(4, -7));
    }

    @Test
    @DisplayName("deve subtrair dois numeros")
    void deveSubtrairDoisNumeros() {
        assertEquals(6, calculadora.subtracao(10, 4));
    }

    @Test
    @DisplayName("deve produzir resultado negativo na subtracao")
    void deveProduzirResultadoNegativoNaSubtracao() {
        assertEquals(-6, calculadora.subtracao(4, 10));
    }

    @Test
    @DisplayName("deve multiplicar dois numeros positivos")
    void deveMultiplicarDoisNumerosPositivos() {
        assertEquals(42, calculadora.multiplicacao(6, 7));
    }

    @Test
    @DisplayName("deve multiplicar numero negativo")
    void deveMultiplicarNumeroNegativo() {
        assertEquals(-15, calculadora.multiplicacao(-3, 5));
    }

    @Test
    @DisplayName("deve retornar zero ao multiplicar por zero")
    void deveMultiplicarPorZero() {
        assertEquals(0, calculadora.multiplicacao(25, 0));
    }

    @Test
    @DisplayName("deve dividir dois numeros inteiros")
    void deveDividirDoisNumerosInteiros() {
        assertEquals(4, calculadora.divisao(20, 5));
    }

    @Test
    @DisplayName("deve truncar a parte decimal da divisao inteira")
    void deveTruncarResultadoDaDivisaoInteira() {
        assertEquals(2, calculadora.divisao(7, 3));
    }

    @Test
    @DisplayName("deve dividir usando numeros negativos")
    void deveDividirUsandoNumeroNegativo() {
        assertEquals(-4, calculadora.divisao(-20, 5));
    }

    @Test
    @DisplayName("deve lancar excecao ao dividir por zero")
    void deveLancarExcecaoAoDividirPorZero() {
        assertThrows(ArithmeticException.class,
                () -> calculadora.divisao(10, 0));
    }

    @Test
    @DisplayName("deve calcular a somatoria de zero ate um numero positivo")
    void deveCalcularSomatoriaDeNumeroPositivo() {
        assertEquals(15, calculadora.somatoria(5));
    }

    @Test
    @DisplayName("deve retornar zero para a somatoria de zero")
    void deveCalcularSomatoriaDeZero() {
        assertEquals(0, calculadora.somatoria(0));
    }

    @Test
    @DisplayName("deve retornar zero para a somatoria de numero negativo")
    void deveCalcularSomatoriaDeNumeroNegativo() {
        assertEquals(0, calculadora.somatoria(-5));
    }

    @Test
    @DisplayName("deve identificar numero positivo")
    void deveIdentificarNumeroPositivo() {
        assertTrue(calculadora.ehPositivo(8));
    }

    @Test
    @DisplayName("deve considerar zero positivo")
    void deveConsiderarZeroPositivo() {
        assertTrue(calculadora.ehPositivo(0));
    }

    @Test
    @DisplayName("deve identificar numero negativo")
    void deveIdentificarNumeroNegativo() {
        assertFalse(calculadora.ehPositivo(-1));
    }

    @Test
    @DisplayName("deve retornar zero ao comparar numeros iguais")
    void deveCompararNumerosIguais() {
        assertEquals(0, calculadora.compara(7, 7));
    }

    @Test
    @DisplayName("deve retornar um quando o primeiro numero for maior")
    void deveCompararPrimeiroNumeroMaior() {
        assertEquals(1, calculadora.compara(8, 3));
    }

    @Test
    @DisplayName("deve retornar menos um quando o primeiro numero for menor")
    void deveCompararPrimeiroNumeroMenor() {
        assertEquals(-1, calculadora.compara(3, 8));
    }
}
