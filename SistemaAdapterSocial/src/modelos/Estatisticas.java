package modelos;

public class Estatisticas {
    private int likes;
    private int comentarios;
    private int visualizacoes;

    public Estatisticas(int likes, int comentarios, int visualizacoes) {
        this.likes = likes;
        this.comentarios = comentarios;
        this.visualizacoes = visualizacoes;
    }

    public int getLikes() { return likes; }
    public int getComentarios() { return comentarios; }
    public int getVisualizacoes() { return visualizacoes; }
}