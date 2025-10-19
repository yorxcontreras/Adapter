package main;

import java.util.Map;
import api_legado.LinkedInAPI;
import api_legado.TwitterAPI;
import adapter.GerenciadorMidiaSocial;
import adapter.LinkedInAdapter;
import adapter.TwitterAdapter;

// TAREFA 3: Factory Method para criar adapters
public class SocialMediaFactory {

    // Configuração Dinâmica (Dica 4) - Simula leitura de arquivo de ambiente
    private static final Map<Plataforma, String> configuracao = Map.of(
        Plataforma.TWITTER, "habilitado",
        Plataforma.LINKEDIN, "habilitado",
        Plataforma.INSTAGRAM, "desabilitado"
    );
    
    public static GerenciadorMidiaSocial getAdapter(Plataforma plataforma) {
        String status = configuracao.getOrDefault(plataforma, "desabilitado");
        
        if ("desabilitado".equals(status)) {
            // TAREFA 2: Resposta Unificada (Via Exception)
            throw new IllegalArgumentException("A plataforma " + plataforma + " está desabilitada na configuração.");
        }

        switch (plataforma) {
            case TWITTER:
                // Cria o Adaptee e injeta no Adapter (Composition)
                return new TwitterAdapter(new TwitterAPI()); 
            case LINKEDIN:
                return new LinkedInAdapter(new LinkedInAPI());
            case INSTAGRAM:
                // Exemplo de plataforma sem implementação
                throw new UnsupportedOperationException("O Adapter para " + plataforma + " ainda não foi implementado.");
            default:
                throw new IllegalArgumentException("Plataforma desconhecida: " + plataforma);
        }
    }
}