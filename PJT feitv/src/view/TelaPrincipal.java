package view;

import controller.ControlePrincipal;
import model.ListaReproducao;
import model.Usuario;
import model.Video;
import model.Filme;
import model.Serie;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaPrincipal extends JFrame {
    private Usuario usuario;
    private ControlePrincipal controle = new ControlePrincipal();
    private JList<Video> listaFilmes;
    private JList<Video> listaSeries;
    private DefaultListModel<Video> modeloFilmes;
    private DefaultListModel<Video> modeloSeries;
    private JTextField campoBusca;

    public TelaPrincipal(Usuario usuario) {
        this.usuario = usuario;
        setTitle("FEItv - Bem-vindo, " + usuario.getNome());
        setSize(850, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBackground(Color.WHITE);
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Topo
        JPanel painelTopo = new JPanel(new BorderLayout(8, 0));
        painelTopo.setBackground(new Color(0, 91, 170));
        painelTopo.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JLabel lblTitulo = new JLabel("FEItv");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);

        campoBusca = new JTextField();
        campoBusca.setFont(new Font("Arial", Font.PLAIN, 13));

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(Color.WHITE);
        btnBuscar.setForeground(new Color(0, 91, 170));
        btnBuscar.setFocusPainted(false);
        btnBuscar.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel painelBusca = new JPanel(new BorderLayout(5, 0));
        painelBusca.setBackground(new Color(0, 91, 170));
        painelBusca.add(campoBusca, BorderLayout.CENTER);
        painelBusca.add(btnBuscar, BorderLayout.EAST);

        painelTopo.add(lblTitulo, BorderLayout.WEST);
        painelTopo.add(painelBusca, BorderLayout.CENTER);

        // Painel Filmes
        modeloFilmes = new DefaultListModel<>();
        listaFilmes = new JList<>(modeloFilmes);
        listaFilmes.setBackground(new Color(245, 248, 255));
        listaFilmes.setForeground(new Color(30, 30, 30));
        listaFilmes.setFont(new Font("Arial", Font.PLAIN, 13));
        listaFilmes.setSelectionBackground(new Color(0, 91, 170));
        listaFilmes.setSelectionForeground(Color.WHITE);
        listaFilmes.setFixedCellHeight(28);
        listaFilmes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JLabel lblFilmes = new JLabel("Filmes", SwingConstants.CENTER);
        lblFilmes.setFont(new Font("Arial", Font.BOLD, 14));
        lblFilmes.setForeground(Color.WHITE);
        lblFilmes.setBackground(new Color(0, 91, 170));
        lblFilmes.setOpaque(true);
        lblFilmes.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));

        JPanel painelFilmes = new JPanel(new BorderLayout());
        painelFilmes.add(lblFilmes, BorderLayout.NORTH);
        painelFilmes.add(new JScrollPane(listaFilmes), BorderLayout.CENTER);
        painelFilmes.setBorder(BorderFactory.createLineBorder(new Color(0, 91, 170)));

        // Painel Series
        modeloSeries = new DefaultListModel<>();
        listaSeries = new JList<>(modeloSeries);
        listaSeries.setBackground(new Color(245, 248, 255));
        listaSeries.setForeground(new Color(30, 30, 30));
        listaSeries.setFont(new Font("Arial", Font.PLAIN, 13));
        listaSeries.setSelectionBackground(new Color(0, 91, 170));
        listaSeries.setSelectionForeground(Color.WHITE);
        listaSeries.setFixedCellHeight(28);
        listaSeries.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JLabel lblSeries = new JLabel("Séries", SwingConstants.CENTER);
        lblSeries.setFont(new Font("Arial", Font.BOLD, 14));
        lblSeries.setForeground(Color.WHITE);
        lblSeries.setBackground(new Color(0, 91, 170));
        lblSeries.setOpaque(true);
        lblSeries.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));

        JPanel painelSeries = new JPanel(new BorderLayout());
        painelSeries.add(lblSeries, BorderLayout.NORTH);
        painelSeries.add(new JScrollPane(listaSeries), BorderLayout.CENTER);
        painelSeries.setBorder(BorderFactory.createLineBorder(new Color(0, 91, 170)));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, painelFilmes, painelSeries);
        split.setResizeWeight(0.5);
        split.setDividerLocation(0.5);

        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        painelBotoes.setBackground(Color.WHITE);

        JButton btnCurtir = new JButton("Curtir / Descurtir");
        JButton btnAddLista = new JButton("+ Adicionar à Lista");
        JButton btnMinhasListas = new JButton("Minhas Listas");
        JButton btnSair = new JButton("Sair");

        for (JButton btn : new JButton[]{btnCurtir, btnAddLista, btnMinhasListas}) {
            btn.setBackground(new Color(0, 91, 170));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Arial", Font.BOLD, 12));
        }
        btnSair.setBackground(new Color(200, 0, 0));
        btnSair.setForeground(Color.WHITE);
        btnSair.setFocusPainted(false);
        btnSair.setFont(new Font("Arial", Font.BOLD, 12));

        painelBotoes.add(btnCurtir);
        painelBotoes.add(btnAddLista);
        painelBotoes.add(btnMinhasListas);
        painelBotoes.add(btnSair);

        painelPrincipal.add(painelTopo, BorderLayout.NORTH);
        painelPrincipal.add(split, BorderLayout.CENTER);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);
        add(painelPrincipal);

        carregarVideos("");

        // Garante que só uma lista fique selecionada por vez
        listaFilmes.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !listaFilmes.isSelectionEmpty()) {
                listaSeries.clearSelection();
            }
        });
        listaSeries.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !listaSeries.isSelectionEmpty()) {
                listaFilmes.clearSelection();
            }
        });

        btnBuscar.addActionListener(e -> carregarVideos(campoBusca.getText().trim()));
        campoBusca.addActionListener(e -> carregarVideos(campoBusca.getText().trim()));

        btnCurtir.addActionListener(e -> {
            Video selecionado = getVideoSelecionado();
            if (selecionado == null) { JOptionPane.showMessageDialog(this, "Selecione um vídeo."); return; }
            String msg = controle.curtirOuDescurtir(usuario.getId(), selecionado.getId());
            JOptionPane.showMessageDialog(this, msg);
            carregarVideos(campoBusca.getText().trim());
        });

        btnAddLista.addActionListener(e -> adicionarALista());

        btnMinhasListas.addActionListener(e -> new TelaFavoritos(usuario).setVisible(true));

        btnSair.addActionListener(e -> {
            new TelaLogin().setVisible(true);
            dispose();
        });
    }

    private Video getVideoSelecionado() {
        if (!listaFilmes.isSelectionEmpty()) return listaFilmes.getSelectedValue();
        if (!listaSeries.isSelectionEmpty()) return listaSeries.getSelectedValue();
        return null;
    }

    private void carregarVideos(String busca) {
        modeloFilmes.clear();
        modeloSeries.clear();
        List<Video> videos = controle.buscarVideos(busca);
        for (Video v : videos) {
            if (v instanceof Filme) modeloFilmes.addElement(v);
            else modeloSeries.addElement(v);
        }
    }

    private void adicionarALista() {
        Video selecionado = getVideoSelecionado();
        if (selecionado == null) { JOptionPane.showMessageDialog(this, "Selecione um vídeo."); return; }
        List<ListaReproducao> listas = controle.listarListas(usuario.getId());
        if (listas.isEmpty()) {
            String nome = JOptionPane.showInputDialog(this, "Você não tem listas. Digite o nome para criar uma:");
            if (nome != null && !nome.isBlank()) {
                controle.criarLista(nome, usuario.getId());
                listas = controle.listarListas(usuario.getId());
            } else return;
        }
        ListaReproducao[] arr = listas.toArray(new ListaReproducao[0]);
        ListaReproducao escolhida = (ListaReproducao) JOptionPane.showInputDialog(
            this, "Escolha a lista:", "Adicionar à Lista",
            JOptionPane.PLAIN_MESSAGE, null, arr, arr[0]
        );
        if (escolhida != null) {
            String erro = controle.adicionarVideoNaLista(escolhida.getId(), selecionado.getId());
            if (erro != null) JOptionPane.showMessageDialog(this, erro);
            else JOptionPane.showMessageDialog(this, "Adicionado com sucesso!");
        }
    }
}