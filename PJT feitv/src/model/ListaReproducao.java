package model;

import java.util.ArrayList;

public class ListaReproducao {
    private int id;
    private String nome;
    private int usuarioId;
    private ArrayList<Video> videos;

    public ListaReproducao(int id, String nome, int usuarioId) {
        this.id = id;
        this.nome = nome;
        this.usuarioId = usuarioId;
        this.videos = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getUsuarioId() { return usuarioId; }
    public ArrayList<Video> getVideos() { return videos; }
    public void setVideos(ArrayList<Video> videos) { this.videos = videos; }

    public void adicionarVideo(Video v) { videos.add(v); }
    public void removerVideo(Video v) { videos.remove(v); }

    @Override
    public String toString() { return nome; }
}