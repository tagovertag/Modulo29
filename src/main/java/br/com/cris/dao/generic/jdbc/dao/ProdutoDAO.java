package br.com.cris.dao.generic.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.cris.dao.generic.jdbc.ConnectionFactory;
import br.com.cris.domain.Produto;

public class ProdutoDAO implements IProdutoDAO {
	
	
	
	@Override
	public Integer cadastrar(Produto produto) throws Exception {
	    String sql = "INSERT INTO tb_produto "
	               + "(codigo, nome, descricao, valor) "
	               + "VALUES (?, ?, ?, ?)";

	    try (
	        Connection connection = ConnectionFactory.getConnection();
	        PreparedStatement stm = connection.prepareStatement(sql)
	    ) {

	        stm.setString(1, produto.getCodigo());
	        stm.setString(2, produto.getNome());
	        stm.setString(3, produto.getDescricao());
	        stm.setBigDecimal(4, produto.getValor());
	        return stm.executeUpdate();
	    }
	}
	
	
	
	@Override
	public Produto buscar(String codigo) throws Exception {
	    String sql = "SELECT id, codigo, nome, descricao, valor "
	               + "FROM tb_produto WHERE codigo = ?";

	    try (
	        Connection connection = ConnectionFactory.getConnection();

	        PreparedStatement stm = connection.prepareStatement(sql)
	    ) {
	        stm.setString(1, codigo);
	        try (ResultSet rs = stm.executeQuery()) {
	            if (rs.next()) {
	                return mapearProduto(rs);
	            }
	        }
	    }
	    return null;
	}
	
	
	
	@Override
	public Integer excluir(Produto produto) throws Exception {
	    String sql = "DELETE FROM tb_produto WHERE codigo = ?";
	    try (
	        Connection connection = ConnectionFactory.getConnection();
	        PreparedStatement stm = connection.prepareStatement(sql)
	    ) {
	        stm.setString(1, produto.getCodigo());
	        return stm.executeUpdate();
	    }
	}
	
	
	@Override
	public List<Produto> buscarTodos() throws Exception {
	    String sql = "SELECT id, codigo, nome, descricao, valor "
	               + "FROM tb_produto";
	    List<Produto> lista = new ArrayList<>();
	    try (
	        Connection connection = ConnectionFactory.getConnection();
	        PreparedStatement stm = connection.prepareStatement(sql);

	        ResultSet rs = stm.executeQuery()
	    ) {

	        while (rs.next()) {

	            lista.add(mapearProduto(rs));
	        }
	    }

	    return lista;
	}
	
	
	private Produto mapearProduto(ResultSet rs) throws SQLException {

	    Produto produto = new Produto();

	    produto.setId(rs.getLong("id"));
	    produto.setCodigo(rs.getString("codigo"));
	    produto.setNome(rs.getString("nome"));
	    produto.setDescricao(rs.getString("descricao"));
	    produto.setValor(rs.getBigDecimal("valor"));
	    return produto;
	}
	
	
	@Override
	public Integer atualizar(Produto produto) throws Exception {
	    String sql = "UPDATE tb_produto "
	               + "SET codigo = ?, nome = ?, descricao = ?, valor = ? "
	               + "WHERE id = ?";
	    try (
	        Connection connection = ConnectionFactory.getConnection();
	        PreparedStatement stm = connection.prepareStatement(sql)
	    ) {
	        stm.setString(1, produto.getCodigo());
	        stm.setString(2, produto.getNome());
	        stm.setString(3, produto.getDescricao());
	        stm.setBigDecimal(4, produto.getValor());
	        stm.setLong(5, produto.getId());
	        return stm.executeUpdate();
	    }
	}
}