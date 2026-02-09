package org.example.vista;

import org.example.controlador.LoginController;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField txtCorreo;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private LoginController loginController;

    public LoginFrame() {
        setTitle("Login - Seguros Equinoccial");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loginController = new LoginController();

        JPanel panel = new JPanel();
        txtCorreo = new JTextField(20);
        txtPassword = new JPasswordField(20);
        btnLogin = new JButton("Ingresar");

        panel.add(new JLabel("Correo:"));
        panel.add(txtCorreo);
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtPassword);
        panel.add(btnLogin);

        add(panel);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String correo = txtCorreo.getText();
                String password = new String(txtPassword.getPassword());

                if (loginController.validarAcceso(correo, password)) {
                    JOptionPane.showMessageDialog(null, "Acceso correcto");
                    new ClienteFrame().setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Credenciales inválidas");
                }
            }
        });
    }
}
