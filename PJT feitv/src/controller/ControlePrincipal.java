package controller;

import dao.Conexao;
import dao.CurtidaDAO;
import dao.VideoDAO;
import dao.ListaDAO;
import model.Video;
import model.ListaReproducao;
import java.util.List;
import java.util.ArrayList;

public class ControlePrincipal {

    public List<Video> buscarVideos(String titulo) {
        try {
            VideoDAO dao = new VideoDAO(Conexao.conectar());
            if (titulo == null || titulo.isBlank()) {
                return dao.listarTodos();
            }
            return dao.buscarPorTitulo(titulo);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String curtirOuDescurtir(int usuarioId, int videoId) {
        try {
            CurtidaDAO dao = new CurtidaDAO(Conexao.conectar());
            if (dao.jaCurtiu(usuarioId, videoId)) {
                new CurtidaDAO(Conexao.conectar()).descurtir(usuarioId, videoId);
                new CurtidaDAO(Conexao.conectar()).atualizarContador(videoId);
                return "Curtida removida.";
            } else {
                new CurtidaDAO(Conexao.conectar()).curtir(usuarioId, videoId);
                new CurtidaDAO(Conexao.conectar()).atualizarContador(videoId);
                return "Vídeo curtido!";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Erro ao curtir.";
        }
    }

    public boolean jaCurtiu(int usuarioId, int videoId) {
        try {
            CurtidaDAO dao = new CurtidaDAO(Conexao.conectar());
            return dao.jaCurtiu(usuarioId, videoId);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<ListaReproducao> listarListas(int usuarioId) {
        try {
            ListaDAO dao = new ListaDAO(Conexao.conectar());
            return dao.listarPorUsuario(usuarioId);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String criarLista(String nome, int usuarioId) {
        if (nome == null || nome.isBlank()) return "Digite um nome para a lista.";
        try {
            ListaDAO dao = new ListaDAO(Conexao.conectar());
            dao.criar(nome, usuarioId);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return "Erro ao criar lista.";
        }
    }

    public String adicionarVideoNaLista(int listaId, int videoId) {
        try {
            ListaDAO dao = new ListaDAO(Conexao.conectar());
            if (dao.videoJaNaLista(listaId, videoId)) {
                return "Vídeo já está nessa lista.";
            }
            new ListaDAO(Conexao.conectar()).adicionarVideo(listaId, videoId);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return "Erro ao adicionar vídeo.";
        }
    }
}