package dao;

import model.Usuario;
import java.sql.*;
import java.util.*;

public class UsuarioDAO {
    private Connection conn;

    public UsuarioDAO(Connection conn) {
        this.conn = conn;
    }

    public Usuario login(String email, String senha) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE email = ? AND senha = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, senha);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new Usuario(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("senha"),
                rs.getBoolean("is_admin")
            );
        }
        conn.close();
        return null;
    }

    public void cadastrar(String nome, String email, String senha) throws SQLException {
        String sql = "INSERT INTO usuario (nome, email, senha, is_admin) VALUES (?, ?, ?, false)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nome);
        ps.setString(2, email);
        ps.setString(3, senha);
        ps.execute();
        conn.close();
    }

    public boolean emailJaCadastrado(String email) throws SQLException {
        String sql = "SELECT id FROM usuario WHERE email = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();
        boolean existe = rs.next();
        conn.close();
        return existe;
    }

    public List<Usuario> listarTodos() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario ORDER BY nome";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new Usuario(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("senha"),
                rs.getBoolean("is_admin")
            ));
        }
        conn.close();
        return lista;
    }

    public int contarUsuarios() throws SQLException {
        String sql = "SELECT COUNT(*) FROM usuario WHERE is_admin = false";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        int total = 0;
        if (rs.next()) total = rs.getInt(1);
        conn.close();
        return total;
    }
}