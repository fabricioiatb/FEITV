package model;

public class Filme extends Video {
    private int duracaoMinutos;

    public Filme(int id, String titulo, String descricao, int ano, String genero, int totalCurtidas, int duracaoMinutos) {
        super(id, titulo, descricao, ano, genero, totalCurtidas);
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public String getTipo() { return "Filme"; }

    public int getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(int duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }

    @Override
    public String toString() {
        return super.toString() + " | Duração: " + duracaoMinutos + " min";
    }
}