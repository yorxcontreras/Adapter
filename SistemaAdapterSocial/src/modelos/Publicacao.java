package modelos;

public class Publicacao {
    private String idPublicacao;
    private String plataforma;
    private Conteudo conteudo;

    public Publicacao(String idPublicacao, String plataforma, Conteudo conteudo) {
        this.idPublicacao = idPublicacao;
        this.plataforma = plataforma;
        this.conteudo = conteudo;
    }

    public String getIdPublicacao() { return idPublicacao; }
    public String getPlataforma() { return plataforma; }
    public Conteudo getConteudo() { return conteudo; }
}