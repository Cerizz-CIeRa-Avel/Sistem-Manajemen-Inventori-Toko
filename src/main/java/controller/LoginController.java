/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author User
 */
import dao.UserDAO;
import view.LoginForm;
import view.MainMenu;
import javax.swing.JOptionPane;
import view.MainMenu;

public class LoginController {
    private LoginForm view;
    private UserDAO userDAO;

    public LoginController(LoginForm view) {
        this.view = view;
        this.userDAO = new UserDAO();
    }

    public void login() {
        String username = view.getTxtUsername().getText();
        String password = new String(view.getTxtPassword().getPassword());

        if (userDAO.autentikasi(username, password)) {
            JOptionPane.showMessageDialog(view, "Login Berhasil!");
            
            new MainMenu().setVisible(true);
            
            view.dispose();
        } else {
            JOptionPane.showMessageDialog(view, "Username atau Password salah!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}