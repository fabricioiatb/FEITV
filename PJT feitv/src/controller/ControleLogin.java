package controller;

import dao.Conexao;
import dao.UsuarioDAO;
import model.Usuario;

public class ControleLogin {

    public Usuario autenticar(String email, String senha) {
        if (email == null || email.isBlank() || senha == null || senha.isBlank()) {
            return null;
        }
        try {
            UsuarioDAO dao = new UsuarioDAO(Conexao.conectar());
            return dao.login(email, senha);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}