package org.example.controlador;

import org.example.dao.ClienteDAO;
import org.example.modelo.Cliente;

import java.util.List;

public class ClienteController {
    private ClienteDAO clienteDAO;

    public ClienteController() {
        clienteDAO = new ClienteDAO();
    }

    public boolean crearCliente(Cliente cliente) {
        return clienteDAO.create(cliente);
    }

    public List<Cliente> listarClientes() {
        return clienteDAO.read();
    }

    public Cliente buscarCliente(int id) {
        return clienteDAO.findById(id);
    }

    public boolean actualizarCliente(Cliente cliente) {
        return clienteDAO.update(cliente);
    }

    public boolean eliminarCliente(int id) {
        return clienteDAO.delete(id);
    }
}
