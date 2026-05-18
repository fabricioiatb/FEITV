package view;

import controller.ControleLogin;
import model.Usuario;
import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JFrame {
    private JTextField campoeEmail;
    private JPasswordField campoSenha;
    private ControleLogin controle = new ControleLogin();

    public TelaLogin() {
        setTitle("FEItv - Login");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("FEItv", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(new Color(0, 91, 170));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        painel.add(titulo, gbc);

        JLabel subtitulo = new JLabel("Centro Universitário FEI", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitulo.setForeground(Color.GRAY);
        gbc.gridy = 1;
        painel.add(subtitulo, gbc);

        gbc.gridwidth = 1;
        JLabel labelEmail = new JLabel("E-mail:");
        labelEmail.setForeground(new Color(0, 91, 170));
        labelEmail.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 0; gbc.gridy = 2;
        painel.add(labelEmail, gbc);

        campoeEmail = new JTextField(18);
        gbc.gridx = 1; gbc.gridy = 2;
        painel.add(campoeEmail, gbc);

        JLabel labelSenha = new JLabel("Senha:");
        labelSenha.setForeground(new Color(0, 91, 170));
        labelSenha.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 0; gbc.gridy = 3;
        painel.add(labelSenha, gbc);

        campoSenha = new JPasswordField(18);
        gbc.gridx = 1; gbc.gridy = 3;
        painel.add(campoSenha, gbc);

        JButton btnLogin = new JButton("Entrar");
        btnLogin.setBackground(new Color(0, 91, 170));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        painel.add(btnLogin, gbc);

        JButton btnCadastro = new JButton("Criar conta");
        btnCadastro.setBackground(new Color(230, 230, 230));
        btnCadastro.setForeground(new Color(0, 91, 170));
        btnCadastro.setFocusPainted(false);
        btnCadastro.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridy = 5;
        painel.add(btnCadastro, gbc);

        add(painel);

        btnLogin.addActionListener(e -> fazerLogin());
        campoSenha.addActionListener(e -> fazerLogin());
        btnCadastro.addActionListener(e -> {
            new TelaCadastro().setVisible(true);
            dispose();
        });
    }

    private void fazerLogin() {
        String email = campoeEmail.getText().trim();
        String senha = new String(campoSenha.getPassword());
        Usuario usuario = controle.autenticar(email, senha);
        if (usuario == null) {
            JOptionPane.showMessageDialog(this, "E-mail ou senha incorretos.", "Erro", JOptionPane.ERROR_MESSAGE);
        } else if (usuario.isAdmin()) {
            new TelaAdmin(usuario).setVisible(true);
            dispose();
        } else {
            new TelaPrincipal(usuario).setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaLogin().setVisible(true));
    }
}