package view;

import controller.ControleCadastro;
import javax.swing.*;
import java.awt.*;

public class TelaCadastro extends JFrame {
    private JTextField campoNome, campoEmail;
    private JPasswordField campoSenha, campoConfirmar;
    private ControleCadastro controle = new ControleCadastro();

    public TelaCadastro() {
        setTitle("FEItv - Cadastro");
        setSize(420, 360);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Criar Conta", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(new Color(0, 91, 170));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        painel.add(titulo, gbc);

        gbc.gridwidth = 1;
        String[] labels = {"Nome:", "E-mail:", "Senha:", "Confirmar Senha:"};
        for (int i = 0; i < labels.length; i++) {
            JLabel lbl = new JLabel(labels[i]);
            lbl.setForeground(new Color(0, 91, 170));
            lbl.setFont(new Font("Arial", Font.BOLD, 13));
            gbc.gridx = 0; gbc.gridy = i + 1;
            painel.add(lbl, gbc);
        }

        campoNome = new JTextField(18);
        campoEmail = new JTextField(18);
        campoSenha = new JPasswordField(18);
        campoConfirmar = new JPasswordField(18);

        JComponent[] campos = {campoNome, campoEmail, campoSenha, campoConfirmar};
        for (int i = 0; i < campos.length; i++) {
            gbc.gridx = 1; gbc.gridy = i + 1;
            painel.add(campos[i], gbc);
        }

        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBackground(new Color(0, 91, 170));
        btnCadastrar.setForeground(Color.WHITE);
        btnCadastrar.setFocusPainted(false);
        btnCadastrar.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        painel.add(btnCadastrar, gbc);

        JButton btnVoltar = new JButton("Voltar ao Login");
        btnVoltar.setBackground(new Color(230, 230, 230));
        btnVoltar.setForeground(new Color(0, 91, 170));
        btnVoltar.setFocusPainted(false);
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridy = 6;
        painel.add(btnVoltar, gbc);

        add(painel);

        btnCadastrar.addActionListener(e -> cadastrar());
        btnVoltar.addActionListener(e -> {
            new TelaLogin().setVisible(true);
            dispose();
        });
    }

    private void cadastrar() {
        String erro = controle.cadastrar(
            campoNome.getText().trim(),
            campoEmail.getText().trim(),
            new String(campoSenha.getPassword()),
            new String(campoConfirmar.getPassword())
        );
        if (erro != null) {
            JOptionPane.showMessageDialog(this, erro, "Erro", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Conta criada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            new TelaLogin().setVisible(true);
            dispose();
        }
    }
}