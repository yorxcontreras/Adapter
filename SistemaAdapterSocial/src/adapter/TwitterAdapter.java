package adapter;

import api_legado.TwitterAPI;
import modelos.Conteudo;
import modelos.Estatisticas;
import modelos.Publicacao;

// Adapter para Twitter
public class TwitterAdapter implements GerenciadorMidiaSocial {
    
    // Restrição 2 e 5: Usar Composition e garantir Thread-safe
    private final TwitterAPI twitterAPI; 

    public TwitterAdapter(TwitterAPI twitterAPI) {
        this.twitterAPI = twitterAPI;
    }

    @Override
    public void processarAutenticacao(String token) {
        System.out.println("TW Adapter: Autenticando com token.");
    }

    @Override
    public Publicacao publicar(Conteudo conteudo) {
        // Lógica de Adaptação: Twitter só usa texto e link
        String idPublicacao = twitterAPI.postTweet(
            conteudo.getTexto(),
            conteudo.getUrlMidia()
        );
        
        return new Publicacao(idPublicacao, "Twitter", conteudo);
    }

    @Override
    public Estatisticas obterEstatisticas(String idPublicacao) {
        // Lógica de Adaptação: Converte 'Likes' do Twitter para o modelo unificado
        int likes = twitterAPI.getTweetLikes(idPublicacao);
        
        // Twitter não tem 'visualizações' separadas na nossa simulação
        return new Estatisticas(likes, 0, 0); 
    }
}