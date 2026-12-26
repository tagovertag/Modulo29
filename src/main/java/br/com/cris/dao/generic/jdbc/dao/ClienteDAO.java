package br.com.cris.dao.generic.jdbc.dao;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import br.com.cris.dao.generic.jdbc.ConnectionFactory;
import br.com.cris.domain.Cliente;

public class ClienteDAO implements IClienteDAO {
	

    @Override
    public Integer cadastrar(Cliente cliente) throws Exception {
        String sql = "INSERT INTO tb_cliente (codigo, nome) VALUES (?, ?)";
        try (
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setString(1, cliente.getCodigo());
            stm.setString(2, cliente.getNome());
            return stm.executeUpdate();
        }
    }
    
    
    
    @Override
    public Cliente buscar(String codigo) throws Exception {
        String sql = "SELECT id, codigo, nome "
                   + "FROM tb_cliente WHERE codigo = ?";
        try (
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setString(1, codigo);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return mapearCliente(rs);
                }
            }
        }
        return null;
    }
    
    
    
    
    @Override
    public Integer excluir(Cliente cliente) throws Exception {
        String sql = "DELETE FROM tb_cliente WHERE codigo = ?";
        try (
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setString(1, cliente.getCodigo());
            return stm.executeUpdate();
        }
    }
    
    
    
    @Override
    public List<Cliente> buscarTodos() throws Exception {
        String sql = "SELECT id, codigo, nome FROM tb_cliente";
        List<Cliente> lista = new ArrayList<>();
        try (
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement stm = connection.prepareStatement(sql);
            ResultSet rs = stm.executeQuery()
        ) {
            while (rs.next()) {
                lista.add(mapearCliente(rs));
            }
        }
        return lista;
    }
    
    
    
    
    @Override
    public Integer atualizar(Cliente cliente) throws Exception {
        String sql = "UPDATE tb_cliente SET codigo = ?, nome = ? WHERE id = ?";
        try (
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement stm = connection.prepareStatement(sql)
        ) {
            stm.setString(1, cliente.getCodigo());
            stm.setString(2, cliente.getNome());
            stm.setLong(3, cliente.getId());
            return stm.executeUpdate();
        }
    }
    
    
    
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();
        cliente.setId(rs.getLong("id"));
        cliente.setCodigo(rs.getString("codigo"));
        cliente.setNome(rs.getString("nome"));

        return cliente;
    }
}