package api_legado;

// Classe de terceiro (não modificável)
public class TwitterAPI {

    public String postTweet(String texto, String urlMidia) {
        if (texto == null || texto.length() > 280) {
             // Tratamento de erro granular (Requisito 3)
             throw new IllegalArgumentException("Erro TW: Tweet muito longo (max 280 caracteres).");
        }
        System.out.println("-> Twitter API: Publicando tweet...");
        // Simula a lógica da API
        String tweetId = "TW" + System.currentTimeMillis();
        return tweetId;
    }

    public int getTweetLikes(String tweetId) {
        // Dados simulados
        return 150; 
    }
}