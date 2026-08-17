package src.jokenpo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import src.jokenpo.Main;

@DisplayName("Classe para teste do jokenpo")
public class JokenpoTest {
	private Main main;

	@BeforeEach
	public void inicializa() {
		main = new Main();
	}

	@Test
	public void TodosResultadosTest() {
		int[][] casos = {
				// jogador1, jogador2, resultado esperado
				{ 1, 1, 0 },
				{ 1, 2, 1 },
				{ 1, 3, 2 },

				{ 2, 1, 2 },
				{ 2, 2, 0 },
				{ 2, 3, 1 },

				{ 3, 1, 1 },
				{ 3, 2, 2 },
				{ 3, 3, 0 }
		};

		for (int[] caso : casos) {
			int j1 = caso[0];
			int j2 = caso[1];
			int res = main.jogar(j1, j2);
			assertEquals(caso[2], res);
		}
	}

	@Test
	public void EntradaInvalidaTest(){
		int j1 = -2;
		String j2 = "5";
		int res = main.jogar(j1,j2);
		assertEquals(-1, res);
	}

	
}
