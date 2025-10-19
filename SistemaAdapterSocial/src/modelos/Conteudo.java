package modelos;

public class Conteudo {
    private String texto;
    private String urlMidia;
    private String tipo;

    public Conteudo(String texto, String urlMidia, String tipo) {
        this.texto = texto;
        this.urlMidia = urlMidia;
        this.tipo = tipo;
    }

    public String getTexto() { return texto; }
    public String getUrlMidia() { return urlMidia; }
    public String getTipo() { return tipo; }
}