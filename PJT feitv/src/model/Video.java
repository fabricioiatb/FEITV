package model;

public abstract class Video {
    protected int id;
    protected String titulo;
    protected String descricao;
    protected int ano;
    protected String genero;
    protected int totalCurtidas;

    public Video(int id, String titulo, String descricao, int ano, String genero, int totalCurtidas) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.ano = ano;
        this.genero = genero;
        this.totalCurtidas = totalCurtidas;
    }

    public abstract String getTipo();

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public int getTotalCurtidas() { return totalCurtidas; }
    public void setTotalCurtidas(int totalCurtidas) { this.totalCurtidas = totalCurtidas; }

    @Override
    public String toString() {
        return titulo + " (" + ano + ") - " + genero + " | " + getTipo() + " | Curtidas: " + totalCurtidas;
    }
}