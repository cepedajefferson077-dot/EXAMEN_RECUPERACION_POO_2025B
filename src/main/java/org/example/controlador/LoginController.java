package org.example.controlador;

import org.example.dao.UsuarioDAO;

public class LoginController {
    private UsuarioDAO usuarioDAO;

    public LoginController() {
        usuarioDAO = new UsuarioDAO();
    }

    public boolean validarAcceso(String correo, String password) {
        return usuarioDAO.validarUsuario(correo, password);
    }
}
