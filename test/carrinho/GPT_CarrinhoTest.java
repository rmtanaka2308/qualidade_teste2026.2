package carrinho;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

@DisplayName("Testes unitarios do carrinho")
public class GPT_CarrinhoTest {

    private static final double DELTA = 0.0001;

    private Carrinho carrinho;
    private Produto caneta;
    private Produto caderno;

    @BeforeEach
    void inicializar() {
        carrinho = new Carrinho();
        caneta = new Produto("Caneta", 2.50);
        caderno = new Produto("Caderno", 15.90);
    }

    @Test
    @DisplayName("deve iniciar vazio e com valor total zero")
    void deveIniciarVazio() {
        assertEquals(0, carrinho.getQtdeItems());
        assertEquals(0.0, carrinho.getValorTotal(), DELTA);
    }

    @Test
    @DisplayName("deve adicionar itens e calcular quantidade e valor total")
    void deveAdicionarItensECalcularTotal() {
        carrinho.addItem(caneta);
        carrinho.addItem(caderno);

        assertEquals(2, carrinho.getQtdeItems());
        assertEquals(18.40, carrinho.getValorTotal(), DELTA);
    }

    @Test
    @DisplayName("deve aceitar duas unidades do mesmo produto")
    void deveAdicionarProdutoRepetido() {
        carrinho.addItem(caneta);
        carrinho.addItem(caneta);

        assertEquals(2, carrinho.getQtdeItems());
        assertEquals(5.0, carrinho.getValorTotal(), DELTA);
    }

    @Test
    @DisplayName("deve remover um item existente")
    void deveRemoverItemExistente() throws ProdutoNaoEncontradoException {
        carrinho.addItem(caneta);
        carrinho.addItem(caderno);

        carrinho.removeItem(caneta);

        assertEquals(1, carrinho.getQtdeItems());
        assertEquals(15.90, carrinho.getValorTotal(), DELTA);
    }

    @Test
    @DisplayName("deve remover somente uma ocorrencia de um produto repetido")
    void deveRemoverSomenteUmaOcorrencia() throws ProdutoNaoEncontradoException {
        carrinho.addItem(caneta);
        carrinho.addItem(caneta);

        carrinho.removeItem(caneta);

        assertEquals(1, carrinho.getQtdeItems());
        assertEquals(2.50, carrinho.getValorTotal(), DELTA);
    }

    @Test
    @DisplayName("deve lancar excecao ao remover item inexistente sem alterar o carrinho")
    void deveLancarExcecaoAoRemoverItemInexistente() {
        carrinho.addItem(caneta);

        assertThrows(ProdutoNaoEncontradoException.class,
                () -> carrinho.removeItem(caderno));

        assertEquals(1, carrinho.getQtdeItems());
        assertEquals(2.50, carrinho.getValorTotal(), DELTA);
    }

    @Test
    @DisplayName("deve lancar excecao ao remover item de um carrinho vazio")
    void deveLancarExcecaoAoRemoverItemDoCarrinhoVazio() {
        assertThrows(ProdutoNaoEncontradoException.class,
                () -> carrinho.removeItem(caneta));

        assertEquals(0, carrinho.getQtdeItems());
    }

    @Test
    @DisplayName("deve esvaziar o carrinho")
    void deveEsvaziarCarrinho() {
        carrinho.addItem(caneta);
        carrinho.addItem(caderno);

        carrinho.esvazia();

        assertEquals(0, carrinho.getQtdeItems());
        assertEquals(0.0, carrinho.getValorTotal(), DELTA);
    }
}
