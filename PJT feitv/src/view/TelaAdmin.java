package view;

import controller.ControleAdmin;
import model.Usuario;
import model.Video;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class TelaAdmin extends JFrame {
    private Usuario usuario;
    private ControleAdmin controle = new ControleAdmin();
    private JList<Video> listaVideos;
    private DefaultListModel<Video> modeloLista;

    public TelaAdmin(Usuario usuario) {
        this.usuario = usuario;
        setTitle("FEItv - Painel Administrativo");
        setSize(780, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBackground(Color.WHITE);
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(new Color(0, 91, 170));
        painelTopo.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JLabel lblTitulo = new JLabel("FEItv — Painel Administrativo");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblAdmin = new JLabel("Bem-vindo, " + usuario.getNome());
        lblAdmin.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAdmin.setForeground(new Color(200, 220, 255));

        painelTopo.add(lblTitulo, BorderLayout.WEST);
        painelTopo.add(lblAdmin, BorderLayout.EAST);

        modeloLista = new DefaultListModel<>();
        listaVideos = new JList<>(modeloLista);
        listaVideos.setBackground(new Color(245, 248, 255));
        listaVideos.setForeground(new Color(30, 30, 30));
        listaVideos.setFont(new Font("Arial", Font.PLAIN, 13));
        listaVideos.setSelectionBackground(new Color(0, 91, 170));
        listaVideos.setSelectionForeground(Color.WHITE);
        listaVideos.setFixedCellHeight(28);
        JScrollPane scroll = new JScrollPane(listaVideos);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(0, 91, 170)));

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        painelBotoes.setBackground(Color.WHITE);

        JButton btnCadastrar = new JButton("Cadastrar Vídeo");
        JButton btnExcluir = new JButton("Excluir Vídeo");
        JButton btnUsuarios = new JButton("Ver Usuários");
        JButton btnTop5 = new JButton("Top 5 Curtidos");
        JButton btnEstatisticas = new JButton("Estatísticas");
        JButton btnSair = new JButton("Sair");

        for (JButton btn : new JButton[]{btnCadastrar, btnExcluir, btnUsuarios, btnTop5, btnEstatisticas}) {
            btn.setBackground(new Color(0, 91, 170));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Arial", Font.BOLD, 12));
        }
        btnSair.setBackground(new Color(200, 0, 0));
        btnSair.setForeground(Color.WHITE);
        btnSair.setFocusPainted(false);
        btnSair.setFont(new Font("Arial", Font.BOLD, 12));

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnUsuarios);
        painelBotoes.add(btnTop5);
        painelBotoes.add(btnEstatisticas);
        painelBotoes.add(btnSair);

        painelPrincipal.add(painelTopo, BorderLayout.NORTH);
        painelPrincipal.add(scroll, BorderLayout.CENTER);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);
        add(painelPrincipal);

        carregarVideos();

        btnCadastrar.addActionListener(e -> {
            TelaCadastroVideo tela = new TelaCadastroVideo(controle);
            tela.setVisible(true);
            tela.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    carregarVideos();
                }
            });
        });

        btnExcluir.addActionListener(e -> {
            Video sel = listaVideos.getSelectedValue();
            if (sel == null) { JOptionPane.showMessageDialog(this, "Selecione um vídeo."); return; }
            int conf = JOptionPane.showConfirmDialog(this, "Excluir \"" + sel.getTitulo() + "\"?");
            if (conf == JOptionPane.YES_OPTION) {
                controle.excluirVideo(sel.getId());
                carregarVideos();
            }
        });

        btnUsuarios.addActionListener(e -> {
            List<model.Usuario> usuarios = controle.listarUsuarios();
            StringBuilder sb = new StringBuilder();
            for (model.Usuario u : usuarios) sb.append(u.toString()).append("\n");
            JOptionPane.showMessageDialog(this,
                new JScrollPane(new JTextArea(sb.toString(), 10, 35)),
                "Usuários Cadastrados", JOptionPane.PLAIN_MESSAGE);
        });

        btnTop5.addActionListener(e -> {
            List<Video> top = controle.top5();
            StringBuilder sb = new StringBuilder("Top 5 Mais Curtidos:\n\n");
            int i = 1;
            for (Video v : top) sb.append(i++).append(". ").append(v.toString()).append("\n");
            JOptionPane.showMessageDialog(this, sb.toString(), "Top 5", JOptionPane.INFORMATION_MESSAGE);
        });

        btnEstatisticas.addActionListener(e -> {
            String msg = "Total de usuários: " + controle.totalUsuarios() +
                         "\nTotal de vídeos: " + controle.totalVideos();
            JOptionPane.showMessageDialog(this, msg, "Estatísticas", JOptionPane.INFORMATION_MESSAGE);
        });

        btnSair.addActionListener(e -> {
            new TelaLogin().setVisible(true);
            dispose();
        });
    }

    private void carregarVideos() {
        modeloLista.clear();
        for (Video v : controle.listarVideos()) modeloLista.addElement(v);
    }
}