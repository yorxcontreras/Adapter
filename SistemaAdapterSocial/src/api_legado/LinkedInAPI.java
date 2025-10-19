package api_legado;

// Classe de terceiro (não modificável)
public class LinkedInAPI {

    public String sharePost(String conteudo, String mediaLink, String tipoPublicacao) {
        if (!"POST".equals(tipoPublicacao)) {
            // Tratamento de erro granular (Requisito 3)
            throw new UnsupportedOperationException("Erro LI: LinkedIn só suporta 'POST' diretos. Tipo: " + tipoPublicacao);
        }
        System.out.println("-> LinkedIn API: Compartilhando post profissional...");
        // Simula a lógica da API
        String postId = "LI" + System.currentTimeMillis();
        return postId;
    }

    public int getPostImpressions(String postId) {
        // Dados simulados (Adaptado para Visualizações)
        return 3000; 
    }
    
    public int getPostComments(String postId) {
        // Dados simulados
        return 20; 
    }
}