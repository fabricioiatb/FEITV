package dao;

import model.*;
import java.sql.*;
import java.util.*;

public class ListaDAO {
    private Connection conn;

    public ListaDAO(Connection conn) {
        this.conn = conn;
    }

    public List<ListaReproducao> listarPorUsuario(int usuarioId) throws SQLException {
        List<ListaReproducao> listas = new ArrayList<>();
        String sql = "SELECT * FROM lista_reproducao WHERE usuario_id = ? ORDER BY nome";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, usuarioId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            listas.add(new ListaReproducao(
                rs.getInt("id"),
                rs.getString("nome"),
                usuarioId
            ));
        }
        conn.close();
        return listas;
    }

    public void criar(String nome, int usuarioId) throws SQLException {
        String sql = "INSERT INTO lista_reproducao (nome, usuario_id) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nome);
        ps.setInt(2, usuarioId);
        ps.execute();
        conn.close();
    }

    public void renomear(int listaId, String novoNome) throws SQLException {
        String sql = "UPDATE lista_reproducao SET nome = ? WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, novoNome);
        ps.setInt(2, listaId);
        ps.execute();
        conn.close();
    }

    public void excluir(int listaId) throws SQLException {
        String sql = "DELETE FROM lista_reproducao WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, listaId);
        ps.execute();
        conn.close();
    }

    public void adicionarVideo(int listaId, int videoId) throws SQLException {
        String sql = "INSERT INTO lista_video (lista_id, video_id) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, listaId);
        ps.setInt(2, videoId);
        ps.execute();
        conn.close();
    }

    public void removerVideo(int listaId, int videoId) throws SQLException {
        String sql = "DELETE FROM lista_video WHERE lista_id = ? AND video_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, listaId);
        ps.setInt(2, videoId);
        ps.execute();
        conn.close();
    }

    public List<Video> listarVideosLista(int listaId) throws SQLException {
        List<Video> videos = new ArrayList<>();
        String sql = "SELECT v.* FROM video v JOIN lista_video lv ON v.id = lv.video_id WHERE lv.lista_id = ? ORDER BY v.titulo";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, listaId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            String tipo = rs.getString("tipo");
            if ("filme".equals(tipo)) {
                videos.add(new Filme(rs.getInt("id"), rs.getString("titulo"), rs.getString("descricao"),
                    rs.getInt("ano"), rs.getString("genero"), rs.getInt("total_curtidas"), rs.getInt("duracao_minutos")));
            } else {
                videos.add(new Serie(rs.getInt("id"), rs.getString("titulo"), rs.getString("descricao"),
                    rs.getInt("ano"), rs.getString("genero"), rs.getInt("total_curtidas"),
                    rs.getInt("num_temporadas"), rs.getInt("num_episodios")));
            }
        }
        conn.close();
        return videos;
    }

    public boolean videoJaNaLista(int listaId, int videoId) throws SQLException {
        String sql = "SELECT 1 FROM lista_video WHERE lista_id = ? AND video_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, listaId);
        ps.setInt(2, videoId);
        ResultSet rs = ps.executeQuery();
        boolean existe = rs.next();
        conn.close();
        return existe;
    }
}