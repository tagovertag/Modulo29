package br.com.cris.Test;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.cris.dao.generic.jdbc.dao.IProdutoDAO;
import br.com.cris.dao.generic.jdbc.dao.ProdutoDAO;
import br.com.cris.domain.Produto;

public class ProdutoTest {
	  private IProdutoDAO produtoDAO;
	    private Produto produto;

	    @BeforeEach
	    public void init() {
	        produtoDAO = new ProdutoDAO();
	        produto = new Produto();
	        produto.setCodigo("TEST-" + UUID.randomUUID());
	        produto.setNome("Notebook Dell");
	        produto.setDescricao("Notebook i5 com 16GB de RAM");
	        produto.setValor(new BigDecimal("3500.00"));
	    }
	    
	    @Test
	    public void deveCadastrarProdutoTest() throws Exception {
	        Integer countCad = produtoDAO.cadastrar(produto);
	        assertEquals(Integer.valueOf(1), countCad);
	    }
	    
	    
	    @Test
	    public void deveBuscarProdutoTest() throws Exception {
	        Integer countCad = produtoDAO.cadastrar(produto);
	        assertEquals(Integer.valueOf(1), countCad);
	        Produto produtoBD = produtoDAO.buscar(produto.getCodigo());
	        assertNotNull(produtoBD);
	        assertNotNull(produtoBD.getId());
	        assertEquals(produto.getCodigo(), produtoBD.getCodigo());
	        assertEquals(produto.getNome(), produtoBD.getNome());
	        assertEquals(produto.getDescricao(), produtoBD.getDescricao());
	        assertEquals(0, produto.getValor().compareTo(produtoBD.getValor()));
	    }
	    
	    
	    @Test
	    public void deveExcluirProdutoTest() throws Exception {
	        Integer countCad = produtoDAO.cadastrar(produto);
	        assertEquals(Integer.valueOf(1), countCad);
	        Produto produtoBD = produtoDAO.buscar(produto.getCodigo());
	        assertNotNull(produtoBD);
	        Integer countDel = produtoDAO.excluir(produtoBD);
	        assertEquals(Integer.valueOf(1), countDel);
	        Produto produtoExcluido =
	            produtoDAO.buscar(produto.getCodigo());
	        assertNull(produtoExcluido);
	    }
	    
	    
	    @Test
	    public void deveBuscarTodosProdutosTest() throws Exception {

	        Integer countCad = produtoDAO.cadastrar(produto);

	        assertEquals(Integer.valueOf(1), countCad);

	        Produto produto2 = new Produto();

	        produto2.setCodigo("TEST-" + UUID.randomUUID());
	        produto2.setNome("Mouse Logitech");
	        produto2.setDescricao("Mouse sem fio");
	        produto2.setValor(new BigDecimal("150.00"));

	        try {

	            Integer countCad2 = produtoDAO.cadastrar(produto2);
	            assertEquals(Integer.valueOf(1), countCad2);
	            List<Produto> lista = produtoDAO.buscarTodos();
	            assertNotNull(lista);
	            boolean encontrouProduto1 = false;
	            boolean encontrouProduto2 = false;
	            for (Produto prod : lista) {
	                if (prod.getCodigo().equals(produto.getCodigo())) {
	                    encontrouProduto1 = true;
	                }
	                if (prod.getCodigo().equals(produto2.getCodigo())) {
	                    encontrouProduto2 = true;
	                }
	            }
	            assertTrue(encontrouProduto1);
	            assertTrue(encontrouProduto2);

	        } finally {
	            produtoDAO.excluir(produto2);
	        }
	    }
	    
	    
	    @Test
	    public void deveAtualizarProdutoTest() throws Exception {

	        Integer countCad = produtoDAO.cadastrar(produto);

	        assertEquals(Integer.valueOf(1), countCad);

	        Produto produtoBD = produtoDAO.buscar(produto.getCodigo());

	        assertNotNull(produtoBD);

	        String codigoAntigo = produtoBD.getCodigo();
	        Long idOriginal = produtoBD.getId();

	        assertNotNull(idOriginal);

	        produtoBD.setCodigo("TEST-" + UUID.randomUUID());
	        produtoBD.setNome("Notebook Acer");
	        produtoBD.setDescricao("Notebook i7 com 32GB de RAM");
	        produtoBD.setValor(new BigDecimal("4500.00"));

	        try {

	            Integer countAtt = produtoDAO.atualizar(produtoBD);
	            assertEquals(Integer.valueOf(1), countAtt);
	            Produto produtoAntigo = produtoDAO.buscar(codigoAntigo);
	            assertNull(produtoAntigo);
	            Produto produtoAtualizado =
	                    produtoDAO.buscar(produtoBD.getCodigo());
	            assertNotNull(produtoAtualizado);
	            assertEquals(produtoBD.getCodigo(),
	                         produtoAtualizado.getCodigo());
	            assertEquals(produtoBD.getNome(),
	                         produtoAtualizado.getNome());
	            assertEquals(produtoBD.getDescricao(),
	                         produtoAtualizado.getDescricao());
	            assertEquals(0, produtoBD.getValor()
	                    .compareTo(produtoAtualizado.getValor()));
	            assertEquals(idOriginal, produtoAtualizado.getId());
	        } finally {
	            produtoDAO.excluir(produtoBD);
	        }
	    }
}
