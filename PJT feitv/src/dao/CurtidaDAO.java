package dao;

import java.sql.*;

public class CurtidaDAO {
    private Connection conn;

    public CurtidaDAO(Connection conn) {
        this.conn = conn;
    }

    public void curtir(int usuarioId, int videoId) throws SQLException {
        String sql = "INSERT INTO curtida (usuario_id, video_id) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, usuarioId);
        ps.setInt(2, videoId);
        ps.execute();
        conn.close();
    }

    public void descurtir(int usuarioId, int videoId) throws SQLException {
        String sql = "DELETE FROM curtida WHERE usuario_id = ? AND video_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, usuarioId);
        ps.setInt(2, videoId);
        ps.execute();
        conn.close();
    }

    public boolean jaCurtiu(int usuarioId, int videoId) throws SQLException {
        String sql = "SELECT id FROM curtida WHERE usuario_id = ? AND video_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, usuarioId);
        ps.setInt(2, videoId);
        ResultSet rs = ps.executeQuery();
        boolean curtiu = rs.next();
        conn.close();
        return curtiu;
    }

    public void atualizarContador(int videoId) throws SQLException {
        String sql = "UPDATE video SET total_curtidas = (SELECT COUNT(*) FROM curtida WHERE video_id = ?) WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, videoId);
        ps.setInt(2, videoId);
        ps.execute();
        conn.close();
    }
}