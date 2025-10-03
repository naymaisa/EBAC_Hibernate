/**
 * @author nayara.maisa
 */

package br.com.naymaisa;

import br.com.naymaisa.dao.ProdutoDao;
import br.com.naymaisa.domain.Produto;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ProdutoTest {

    private ProdutoDao produtoDao = new ProdutoDao();
    private final String COD = "P001";

    @Before
    public void setup() {
        // garante que não exista produto com o mesmo código antes do teste
        Produto existente = produtoDao.buscarPorCodigo(COD);
        if (existente != null) {
            produtoDao.excluir(existente);
        }
    }

    @Test
    public void cadastrarAlterarExcluirProduto() {

        Produto produto = new Produto();
        produto.setCodigo(COD);
        produto.setNome("Notebook");
        produto.setDescricao("Notebook Dell Inspiron");
        produto.setPreco(3500.00);
        produto.setEstoque(10);

        produtoDao.cadastrar(produto);

        Produto encontrado = produtoDao.buscarPorCodigo(COD);
        Assert.assertNotNull("Produto deveria ser encontrado após cadastro", encontrado);
        Assert.assertEquals("Notebook", encontrado.getNome());

        encontrado.setPreco(4000.00);
        encontrado.setEstoque(8);

        Produto atualizado = produtoDao.alterar(encontrado);
        Assert.assertEquals(Double.valueOf(4000.00), atualizado.getPreco());
        Assert.assertEquals(Integer.valueOf(8), atualizado.getEstoque());

        produtoDao.excluir(atualizado);

        Produto depois = produtoDao.buscarPorCodigo(COD);
        Assert.assertNull("Produto deveria ser nulo após exclusão", depois);
    }
}