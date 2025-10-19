package adapter;

import api_legado.LinkedInAPI;
import modelos.Conteudo;
import modelos.Estatisticas;
import modelos.Publicacao;

// Adapter para LinkedIn
public class LinkedInAdapter implements GerenciadorMidiaSocial {
    
    // Restrição 2 e 5: Usar Composition e garantir Thread-safe
    private final LinkedInAPI linkedInAPI;

    public LinkedInAdapter(LinkedInAPI linkedInAPI) {
        this.linkedInAPI = linkedInAPI;
    }

    @Override
    public void processarAutenticacao(String token) {
        System.out.println("LI Adapter: Autenticando com token.");
    }

    @Override
    public Publicacao publicar(Conteudo conteudo) {
        // Lógica de Adaptação: LinkedIn precisa do 'tipo' para validar
        String idPublicacao = linkedInAPI.sharePost(
            conteudo.getTexto(),
            conteudo.getUrlMidia(),
            conteudo.getTipo() 
        );
        
        return new Publicacao(idPublicacao, "LinkedIn", conteudo);
    }

    @Override
    public Estatisticas obterEstatisticas(String idPublicacao) {
        // Lógica de Adaptação: Mapeia dados do LinkedIn para o modelo unificado
        int visualizacoes = linkedInAPI.getPostImpressions(idPublicacao);
        int comentarios = linkedInAPI.getPostComments(idPublicacao);
        
        return new Estatisticas(0, comentarios, visualizacoes);
    }
}