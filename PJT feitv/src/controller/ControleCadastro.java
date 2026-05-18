package controller;

import dao.Conexao;
import dao.UsuarioDAO;

public class ControleCadastro {

    public String cadastrar(String nome, String email, String senha, String confirmarSenha) {
        if (nome.isBlank() || email.isBlank() || senha.isBlank()) {
            return "Preencha todos os campos.";
        }
        if (!senha.equals(confirmarSenha)) {
            return "As senhas não coincidem.";
        }
        if (senha.length() < 6) {
            return "A senha deve ter pelo menos 6 caracteres.";
        }
        try {
            UsuarioDAO dao = new UsuarioDAO(Conexao.conectar());
            if (dao.emailJaCadastrado(email)) {
                return "E-mail já cadastrado.";
            }
            new UsuarioDAO(Conexao.conectar()).cadastrar(nome, email, senha);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return "Erro ao cadastrar. Tente novamente.";
        }
    }
}