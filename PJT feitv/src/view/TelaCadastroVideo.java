package view;

import controller.ControleAdmin;
import javax.swing.*;
import java.awt.*;

public class TelaCadastroVideo extends JFrame {
    private ControleAdmin controle;
    private JComboBox<String> comboTipo;
    private JTextField campoTitulo, campoAno, campoGenero, campoDuracao, campoTemp, campoEp;
    private JTextArea campoDescricao;

    public TelaCadastroVideo(ControleAdmin controle) {
        this.controle = controle;
        setTitle("FEItv - Cadastrar Vídeo");
        setSize(460, 440);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Topo
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(new Color(0, 91, 170));
        painelTopo.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        JLabel lblTitulo = new JLabel("Cadastrar Vídeo", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);
        painelTopo.add(lblTitulo, BorderLayout.CENTER);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        painel.add(painelTopo, gbc);

        gbc.gridwidth = 1;
        String[] rotulos = {"Tipo:", "Título:", "Ano:", "Gênero:", "Descrição:", "Duração (min):", "Temporadas:", "Episódios:"};
        for (int i = 0; i < rotulos.length; i++) {
            JLabel lbl = new JLabel(rotulos[i]);
            lbl.setForeground(new Color(0, 91, 170));
            lbl.setFont(new Font("Arial", Font.BOLD, 13));
            gbc.gridx = 0; gbc.gridy = i + 1;
            painel.add(lbl, gbc);
        }

        comboTipo = new JComboBox<>(new String[]{"Filme", "Série"});
        campoTitulo = new JTextField(16);
        campoAno = new JTextField(16);
        campoGenero = new JTextField(16);
        campoDescricao = new JTextArea(2, 16);
        campoDuracao = new JTextField(16);
        campoTemp = new JTextField(16);
        campoEp = new JTextField(16);

        JComponent[] campos = {comboTipo, campoTitulo, campoAno, campoGenero,
                new JScrollPane(campoDescricao), campoDuracao, campoTemp, campoEp};
        for (int i = 0; i < campos.length; i++) {
            gbc.gridx = 1; gbc.gridy = i + 1;
            painel.add(campos[i], gbc);
        }

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(new Color(0, 91, 170));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFocusPainted(false);
        btnSalvar.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 2;
        painel.add(btnSalvar, gbc);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(200, 0, 0));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridy = 10;
        painel.add(btnCancelar, gbc);

        add(new JScrollPane(painel));

        comboTipo.addActionListener(e -> atualizarCampos());
        atualizarCampos();

        btnSalvar.addActionListener(e -> salvar());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void atualizarCampos() {
        boolean isFilme = comboTipo.getSelectedItem().equals("Filme");
        campoDuracao.setEnabled(isFilme);
        campoTemp.setEnabled(!isFilme);
        campoEp.setEnabled(!isFilme);
    }

    private void salvar() {
        String tipo = (String) comboTipo.getSelectedItem();
        String erro;
        if ("Filme".equals(tipo)) {
            erro = controle.cadastrarFilme(
                campoTitulo.getText().trim(),
                campoDescricao.getText().trim(),
                campoAno.getText().trim(),
                campoGenero.getText().trim(),
                campoDuracao.getText().trim()
            );
        } else {
            erro = controle.cadastrarSerie(
                campoTitulo.getText().trim(),
                campoDescricao.getText().trim(),
                campoAno.getText().trim(),
                campoGenero.getText().trim(),
                campoTemp.getText().trim(),
                campoEp.getText().trim()
            );
        }
        if (erro != null) {
            JOptionPane.showMessageDialog(this, erro, "Erro", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Vídeo cadastrado com sucesso!");
            dispose();
        }
    }
}