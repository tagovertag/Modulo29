package br.com.cris.Test;

import br.com.cris.dao.generic.jdbc.dao.ClienteDAO;
import br.com.cris.dao.generic.jdbc.dao.IClienteDAO;
import br.com.cris.domain.Cliente;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
public class ClienteTest {
    private IClienteDAO clienteDAO;
    private Cliente cliente;
    @BeforeEach
    public void init() {
        clienteDAO = new ClienteDAO();
        cliente = new Cliente();
        cliente.setCodigo("TEST-" + UUID.randomUUID());
        cliente.setNome("Cristian Lunardini");
    }

    
    @AfterEach
    public void finalizar() throws Exception {
        clienteDAO.excluir(cliente);
    }

    
    @Test
    public void deveCadastrarClienteTest() throws Exception {
        Integer countCad = clienteDAO.cadastrar(cliente);
        assertEquals(Integer.valueOf(1), countCad);
    }
    
    

    
    @Test
    public void deveBuscarClienteTest() throws Exception {
        Integer countCad = clienteDAO.cadastrar(cliente);
        assertEquals(Integer.valueOf(1), countCad);
        Cliente clienteBD = clienteDAO.buscar(cliente.getCodigo());
        assertNotNull(clienteBD);
        assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
        assertEquals(cliente.getNome(), clienteBD.getNome());
        assertNotNull(clienteBD.getId());
    }
    
    
    

    @Test
    public void deveExcluirClienteTest() throws Exception {
        Integer countCad = clienteDAO.cadastrar(cliente);
        assertEquals(Integer.valueOf(1), countCad);
        Cliente clienteBD = clienteDAO.buscar(cliente.getCodigo());
        assertNotNull(clienteBD);
        Integer countDel = clienteDAO.excluir(clienteBD);
        assertEquals(Integer.valueOf(1), countDel);
        Cliente clienteExcluido =
            clienteDAO.buscar(cliente.getCodigo());

        assertNull(clienteExcluido);
    }
    
    
    
    
    @Test
    public void deveBuscarTodosTest() throws Exception {
        Integer countCad = clienteDAO.cadastrar(cliente);
        assertEquals(Integer.valueOf(1), countCad);
        Cliente cliente2 = new Cliente();
        cliente2.setCodigo("TEST-" + UUID.randomUUID());
        cliente2.setNome("João Pessoa");
        try {
            Integer countCad2 = clienteDAO.cadastrar(cliente2);
            assertEquals(Integer.valueOf(1), countCad2);
            List<Cliente> lista = clienteDAO.buscarTodos();
            assertNotNull(lista);

            boolean encontrouCliente1 = false;
            boolean encontrouCliente2 = false;
            for (Cliente cli : lista) {
                if (cli.getCodigo().equals(cliente.getCodigo())) {
                    encontrouCliente1 = true;
                }
                if (cli.getCodigo().equals(cliente2.getCodigo())) {
                    encontrouCliente2 = true;
                }
            }
            assertTrue(encontrouCliente1);
            assertTrue(encontrouCliente2);
        } finally {
            clienteDAO.excluir(cliente2);
        }
    }
    
    
    
    
    @Test
    public void deveAtualizarClienteTest() throws Exception {
        Integer countCad = clienteDAO.cadastrar(cliente);
        assertEquals(Integer.valueOf(1), countCad);
        Cliente clienteBD = clienteDAO.buscar(cliente.getCodigo());
        assertNotNull(clienteBD);
        String codigoAntigo = clienteBD.getCodigo();
        Long idOriginal = clienteBD.getId();

        clienteBD.setCodigo("TEST-" + UUID.randomUUID());
        clienteBD.setNome("Pedro Cabral");
        try {
            Integer countAtt = clienteDAO.atualizar(clienteBD);
            assertEquals(Integer.valueOf(1), countAtt);
            Cliente clienteAntigo = clienteDAO.buscar(codigoAntigo);
            assertNull(clienteAntigo);
            Cliente clienteAtualizado =
                clienteDAO.buscar(clienteBD.getCodigo());
            assertNotNull(clienteAtualizado);
            assertEquals(clienteBD.getCodigo(),
                         clienteAtualizado.getCodigo());
            assertEquals(clienteBD.getNome(),
                         clienteAtualizado.getNome());
            assertEquals(idOriginal,
                         clienteAtualizado.getId());
        } finally {
            clienteDAO.excluir(clienteBD);
        }
    }
}