package org.example.vista;

import org.example.controlador.ClienteController;
import org.example.modelo.Cliente;
import org.example.util.Validaciones;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClienteFrame extends JFrame {
    private ClienteController clienteController;
    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;

    public ClienteFrame() {
        setTitle("Gestión de Clientes");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        clienteController = new ClienteController();

        // Tabla
        modeloTabla = new DefaultTableModel(new String[]{
                "Cédula", "Nombres", "Apellidos", "Email", "Teléfono", "Rol", "Estado"}, 0);
        tablaClientes = new JTable(modeloTabla);

        // Botones
        JButton btnListar = new JButton("Listar Clientes");
        JButton btnCrear = new JButton("Crear Cliente");
        JButton btnBuscar = new JButton("Buscar Cliente");
        JButton btnEliminar = new JButton("Eliminar Cliente");

        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.add(btnListar);
        panelBotones.add(btnCrear);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnEliminar);

        add(new JScrollPane(tablaClientes), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Eventos
        btnListar.addActionListener(e -> listarClientes());
        btnCrear.addActionListener(e -> crearCliente());
        btnBuscar.addActionListener(e -> buscarCliente());
        btnEliminar.addActionListener(e -> eliminarCliente());
    }

    private void listarClientes() {
        modeloTabla.setRowCount(0);
        List<Cliente> clientes = clienteController.listarClientes();
        for (Cliente c : clientes) {
            modeloTabla.addRow(new Object[]{
                    c.getCedula(),
                    c.getNombres(),
                    c.getApellidos(),
                    c.getEmail(),
                    c.getTelefono(),
                    c.getRol(),
                    c.isEstado() ? "Activo" : "Inactivo"
            });
        }
    }

    private void crearCliente() {
        String cedula = JOptionPane.showInputDialog("Ingrese cédula:");
        String nombres = JOptionPane.showInputDialog("Ingrese nombres:");
        String apellidos = JOptionPane.showInputDialog("Ingrese apellidos:");
        String email = JOptionPane.showInputDialog("Ingrese email:");
        String telefono = JOptionPane.showInputDialog("Ingrese teléfono:");
        String rol = JOptionPane.showInputDialog("Ingrese rol (Administrador/Usuario):");
        boolean estado = true; // por defecto activo

        if (Validaciones.validarCedula(cedula) && Validaciones.validarEmail(email)) {
            Cliente nuevo = new Cliente(cedula, nombres, apellidos, email, telefono, rol, estado);
            if (clienteController.crearCliente(nuevo)) {
                JOptionPane.showMessageDialog(this, "Cliente creado correctamente");
                listarClientes();
            } else {
                JOptionPane.showMessageDialog(this, "Error al crear cliente");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Datos inválidos");
        }
    }

    private void buscarCliente() {
        String cedula = JOptionPane.showInputDialog("Ingrese cédula a buscar:");
        List<Cliente> clientes = clienteController.listarClientes();
        modeloTabla.setRowCount(0);
        for (Cliente c : clientes) {
            if (c.getCedula().equals(cedula)) {
                modeloTabla.addRow(new Object[]{
                        c.getCedula(),
                        c.getNombres(),
                        c.getApellidos(),
                        c.getEmail(),
                        c.getTelefono(),
                        c.getRol(),
                        c.isEstado() ? "Activo" : "Inactivo"
                });
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Cliente no encontrado");
    }

    private void eliminarCliente() {
        int fila = tablaClientes.getSelectedRow();
        if (fila >= 0) {
            String cedula = (String) modeloTabla.getValueAt(fila, 0);
            Cliente cliente = clienteController.listarClientes().stream()
                    .filter(c -> c.getCedula().equals(cedula))
                    .findFirst().orElse(null);

            if (cliente != null) {
                int confirm = JOptionPane.showConfirmDialog(this,
                        "¿Está seguro de eliminar al cliente con cédula " + cedula + "?",
                        "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (clienteController.eliminarCliente(cliente.getId())) {
                        JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente");
                        listarClientes();
                    } else {
                        JOptionPane.showMessageDialog(this, "Error al eliminar cliente");
                    }
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla");
        }
    }
}
