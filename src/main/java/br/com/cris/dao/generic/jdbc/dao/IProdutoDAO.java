package br.com.cris.dao.generic.jdbc.dao;

import java.util.List;

import br.com.cris.domain.Produto;

public interface IProdutoDAO {
	Integer cadastrar(Produto produto) throws Exception;
	 Produto buscar(String codigo) throws Exception;
	 Integer excluir(Produto produto) throws Exception;
	 List<Produto> buscarTodos() throws Exception;
	 Integer atualizar(Produto produto) throws Exception;
}
