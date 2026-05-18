package controller;

import dao.Conexao;
import dao.VideoDAO;
import dao.UsuarioDAO;
import model.Video;
import model.Usuario;
import java.util.List;
import java.util.ArrayList;

public class ControleAdmin {

    public String cadastrarFilme(String titulo, String descricao, String anoStr, String genero, String duracaoStr) {
        if (titulo.isBlank() || genero.isBlank() || anoStr.isBlank() || duracaoStr.isBlank()) {
            return "Preencha todos os campos.";
        }
        try {
            int ano = Integer.parseInt(anoStr);
            int duracao = Integer.parseInt(duracaoStr);
            VideoDAO dao = new VideoDAO(Conexao.conectar());
            dao.cadastrarFilme(titulo, descricao, ano, genero, duracao);
            return null;
        } catch (NumberFormatException e) {
            return "Ano e duração devem ser números.";
        } catch (Exception e) {
            e.printStackTrace();
            return "Erro ao cadastrar filme.";
        }
    }

    public String cadastrarSerie(String titulo, String descricao, String anoStr, String genero, String tempStr, String epStr) {
        if (titulo.isBlank() || genero.isBlank() || anoStr.isBlank() || tempStr.isBlank() || epStr.isBlank()) {
            return "Preencha todos os campos.";
        }
        try {
            int ano = Integer.parseInt(anoStr);
            int temp = Integer.parseInt(tempStr);
            int ep = Integer.parseInt(epStr);
            VideoDAO dao = new VideoDAO(Conexao.conectar());
            dao.cadastrarSerie(titulo, descricao, ano, genero, temp, ep);
            return null;
        } catch (NumberFormatException e) {
            return "Ano, temporadas e episódios devem ser números.";
        } catch (Exception e) {
            e.printStackTrace();
            return "Erro ao cadastrar série.";
        }
    }

    public void excluirVideo(int id) {
        try {
            VideoDAO dao = new VideoDAO(Conexao.conectar());
            dao.excluir(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Video> listarVideos() {
        try {
            VideoDAO dao = new VideoDAO(Conexao.conectar());
            return dao.listarTodos();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Video> top5() {
        try {
            VideoDAO dao = new VideoDAO(Conexao.conectar());
            return dao.top5Curtidos();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Usuario> listarUsuarios() {
        try {
            UsuarioDAO dao = new UsuarioDAO(Conexao.conectar());
            return dao.listarTodos();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public int totalUsuarios() {
        try {
            UsuarioDAO dao = new UsuarioDAO(Conexao.conectar());
            return dao.contarUsuarios();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int totalVideos() {
        try {
            VideoDAO dao = new VideoDAO(Conexao.conectar());
            return dao.contarVideos();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}