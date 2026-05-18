package view;

import controller.ControleFavoritos;
import model.ListaReproducao;
import model.Usuario;
import model.Video;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaFavoritos extends JFrame {
    private Usuario usuario;
    private ControleFavoritos controle = new ControleFavoritos();
    private JList<ListaReproducao> listaListas;
    private DefaultListModel<ListaReproducao> modeloListas;
    private JList<Video> listaVideos;
    private DefaultListModel<Video> modeloVideos;

    public TelaFavoritos(Usuario usuario) {
        this.usuario = usuario;
        setTitle("FEItv - Minhas Listas");
        setSize(700, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBackground(Color.WHITE);
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(new Color(0, 91, 170));
        painelTopo.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        JLabel lblTitulo = new JLabel("Minhas Listas de Reprodução");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        modeloListas = new DefaultListModel<>();
        listaListas = new JList<>(modeloListas);
        listaListas.setBackground(new Color(245, 248, 255));
        listaListas.setForeground(new Color(30, 30, 30));
        listaListas.setSelectionBackground(new Color(0, 91, 170));
        listaListas.setSelectionForeground(Color.WHITE);
        listaListas.setFont(new Font("Arial", Font.PLAIN, 13));
        listaListas.setFixedCellHeight(28);
        JScrollPane scrollListas = new JScrollPane(listaListas);
        scrollListas.setPreferredSize(new Dimension(220, 0));
        scrollListas.setBorder(BorderFactory.createLineBorder(new Color(0, 91, 170)));

        JLabel lblListas = new JLabel("Listas", SwingConstants.CENTER);
        lblListas.setForeground(new Color(0, 91, 170));
        lblListas.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel painelEsq = new JPanel(new BorderLayout(0, 5));
        painelEsq.setBackground(Color.WHITE);
        painelEsq.add(lblListas, BorderLayout.NORTH);
        painelEsq.add(scrollListas, BorderLayout.CENTER);

        modeloVideos = new DefaultListModel<>();
        listaVideos = new JList<>(modeloVideos);
        listaVideos.setBackground(new Color(245, 248, 255));
        listaVideos.setForeground(new Color(30, 30, 30));
        listaVideos.setSelectionBackground(new Color(0, 91, 170));
        listaVideos.setSelectionForeground(Color.WHITE);
        listaVideos.setFont(new Font("Arial", Font.PLAIN, 13));
        listaVideos.setFixedCellHeight(28);
        JScrollPane scrollVideos = new JScrollPane(listaVideos);
        scrollVideos.setBorder(BorderFactory.createLineBorder(new Color(0, 91, 170)));

        JLabel lblVideos = new JLabel("Vídeos da Lista", SwingConstants.CENTER);
        lblVideos.setForeground(new Color(0, 91, 170));
        lblVideos.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel painelDir = new JPanel(new BorderLayout(0, 5));
        painelDir.setBackground(Color.WHITE);
        painelDir.add(lblVideos, BorderLayout.NORTH);
        painelDir.add(scrollVideos, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, painelEsq, painelDir);
        split.setDividerLocation(230);
        split.setBackground(Color.WHITE);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        painelBotoes.setBackground(Color.WHITE);

        JButton btnNova = new JButton("Nova Lista");
        JButton btnRenomear = new JButton("Renomear");
        JButton btnExcluirLista = new JButton("Excluir Lista");
        JButton btnRemoverVideo = new JButton("Remover Vídeo");
        JButton btnFechar = new JButton("Fechar");

        for (JButton btn : new JButton[]{btnNova, btnRenomear, btnExcluirLista, btnRemoverVideo}) {
            btn.setBackground(new Color(0, 91, 170));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Arial", Font.BOLD, 12));
        }
        btnFechar.setBackground(new Color(200, 0, 0));
        btnFechar.setForeground(Color.WHITE);
        btnFechar.setFocusPainted(false);
        btnFechar.setFont(new Font("Arial", Font.BOLD, 12));

        painelBotoes.add(btnNova);
        painelBotoes.add(btnRenomear);
        painelBotoes.add(btnExcluirLista);
        painelBotoes.add(btnRemoverVideo);
        painelBotoes.add(btnFechar);

        painelPrincipal.add(painelTopo, BorderLayout.NORTH);
        painelPrincipal.add(split, BorderLayout.CENTER);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);
        add(painelPrincipal);

        carregarListas();

        listaListas.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) carregarVideosLista();
        });

        btnNova.addActionListener(e -> {
            String nome = JOptionPane.showInputDialog(this, "Nome da nova lista:");
            if (nome != null && !nome.isBlank()) {
                try {
                    new dao.ListaDAO(dao.Conexao.conectar()).criar(nome, usuario.getId());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                carregarListas();
            }
        });

        btnRenomear.addActionListener(e -> {
            ListaReproducao sel = listaListas.getSelectedValue();
            if (sel == null) { JOptionPane.showMessageDialog(this, "Selecione uma lista."); return; }
            String novo = JOptionPane.showInputDialog(this, "Novo nome:", sel.getNome());
            if (novo != null && !novo.isBlank()) {
                controle.renomearLista(sel.getId(), novo);
                carregarListas();
            }
        });

        btnExcluirLista.addActionListener(e -> {
            ListaReproducao sel = listaListas.getSelectedValue();
            if (sel == null) { JOptionPane.showMessageDialog(this, "Selecione uma lista."); return; }
            int conf = JOptionPane.showConfirmDialog(this, "Excluir lista \"" + sel.getNome() + "\"?");
            if (conf == JOptionPane.YES_OPTION) {
                controle.excluirLista(sel.getId());
                carregarListas();
                modeloVideos.clear();
            }
        });

        btnRemoverVideo.addActionListener(e -> {
            ListaReproducao lista = listaListas.getSelectedValue();
            Video video = listaVideos.getSelectedValue();
            if (lista == null || video == null) { JOptionPane.showMessageDialog(this, "Selecione uma lista e um vídeo."); return; }
            controle.removerVideoLista(lista.getId(), video.getId());
            carregarVideosLista();
        });

        btnFechar.addActionListener(e -> dispose());
    }

    private void carregarListas() {
        modeloListas.clear();
        for (ListaReproducao l : controle.listarListas(usuario.getId())) modeloListas.addElement(l);
    }

    private void carregarVideosLista() {
        modeloVideos.clear();
        ListaReproducao sel = listaListas.getSelectedValue();
        if (sel == null) return;
        for (Video v : controle.listarVideosLista(sel.getId())) modeloVideos.addElement(v);
    }
}