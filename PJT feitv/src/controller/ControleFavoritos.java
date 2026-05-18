package controller;

import dao.Conexao;
import dao.ListaDAO;
import model.ListaReproducao;
import model.Video;
import java.util.List;
import java.util.ArrayList;

public class ControleFavoritos {

    public List<ListaReproducao> listarListas(int usuarioId) {
        try {
            ListaDAO dao = new ListaDAO(Conexao.conectar());
            return dao.listarPorUsuario(usuarioId);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Video> listarVideosLista(int listaId) {
        try {
            ListaDAO dao = new ListaDAO(Conexao.conectar());
            return dao.listarVideosLista(listaId);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String renomearLista(int listaId, String novoNome) {
        if (novoNome == null || novoNome.isBlank()) return "Digite um nome válido.";
        try {
            ListaDAO dao = new ListaDAO(Conexao.conectar());
            dao.renomear(listaId, novoNome);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return "Erro ao renomear.";
        }
    }

    public void excluirLista(int listaId) {
        try {
            ListaDAO dao = new ListaDAO(Conexao.conectar());
            dao.excluir(listaId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removerVideoLista(int listaId, int videoId) {
        try {
            ListaDAO dao = new ListaDAO(Conexao.conectar());
            dao.removerVideo(listaId, videoId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}