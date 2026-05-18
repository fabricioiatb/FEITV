package dao;

import model.*;
import java.sql.*;
import java.util.*;

public class VideoDAO {
    private Connection conn;

    public VideoDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Video> buscarPorTitulo(String titulo) throws SQLException {
        List<Video> lista = new ArrayList<>();
        String sql = "SELECT * FROM video WHERE LOWER(titulo) LIKE LOWER(?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + titulo + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(construirVideo(rs));
        }
        conn.close();
        return lista;
    }

    public List<Video> listarTodos() throws SQLException {
        List<Video> lista = new ArrayList<>();
        String sql = "SELECT * FROM video ORDER BY titulo";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(construirVideo(rs));
        }
        conn.close();
        return lista;
    }

    public void cadastrarFilme(String titulo, String descricao, int ano, String genero, int duracao) throws SQLException {
        String sql = "INSERT INTO video (titulo, descricao, ano, genero, tipo, duracao_minutos, total_curtidas) VALUES (?, ?, ?, ?, 'filme', ?, 0)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, titulo);
        ps.setString(2, descricao);
        ps.setInt(3, ano);
        ps.setString(4, genero);
        ps.setInt(5, duracao);
        ps.execute();
        conn.close();
    }

    public void cadastrarSerie(String titulo, String descricao, int ano, String genero, int temporadas, int episodios) throws SQLException {
        String sql = "INSERT INTO video (titulo, descricao, ano, genero, tipo, num_temporadas, num_episodios, total_curtidas) VALUES (?, ?, ?, ?, 'serie', ?, ?, 0)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, titulo);
        ps.setString(2, descricao);
        ps.setInt(3, ano);
        ps.setString(4, genero);
        ps.setInt(5, temporadas);
        ps.setInt(6, episodios);
        ps.execute();
        conn.close();
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM video WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.execute();
        conn.close();
    }

    public List<Video> top5Curtidos() throws SQLException {
        List<Video> lista = new ArrayList<>();
        String sql = "SELECT * FROM video ORDER BY total_curtidas DESC LIMIT 5";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(construirVideo(rs));
        }
        conn.close();
        return lista;
    }

    public int contarVideos() throws SQLException {
        String sql = "SELECT COUNT(*) FROM video";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        int total = 0;
        if (rs.next()) total = rs.getInt(1);
        conn.close();
        return total;
    }

    private Video construirVideo(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String titulo = rs.getString("titulo");
        String descricao = rs.getString("descricao");
        int ano = rs.getInt("ano");
        String genero = rs.getString("genero");
        int curtidas = rs.getInt("total_curtidas");
        String tipo = rs.getString("tipo");

        if ("filme".equals(tipo)) {
            return new Filme(id, titulo, descricao, ano, genero, curtidas, rs.getInt("duracao_minutos"));
        } else {
            return new Serie(id, titulo, descricao, ano, genero, curtidas, rs.getInt("num_temporadas"), rs.getInt("num_episodios"));
        }
    }
}