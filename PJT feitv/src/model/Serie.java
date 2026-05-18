package model;

public class Serie extends Video implements Situacao {
    private int numTemporadas;
    private int numEpisodios;

    public Serie(int id, String titulo, String descricao, int ano, String genero, int totalCurtidas, int numTemporadas, int numEpisodios) {
        super(id, titulo, descricao, ano, genero, totalCurtidas);
        this.numTemporadas = numTemporadas;
        this.numEpisodios = numEpisodios;
    }

    @Override
    public String getTipo() { return "serie"; }

    @Override
    public String getSituacao() {
        return "Série: " + titulo + " | Curtidas: " + totalCurtidas;
    }

    public int getNumTemporadas() { return numTemporadas; }
    public void setNumTemporadas(int numTemporadas) { this.numTemporadas = numTemporadas; }
    public int getNumEpisodios() { return numEpisodios; }
    public void setNumEpisodios(int numEpisodios) { this.numEpisodios = numEpisodios; }

    @Override
    public String toString() {
        return super.toString() + " | Temporadas: " + numTemporadas + " | Episódios: " + numEpisodios;
    }
}