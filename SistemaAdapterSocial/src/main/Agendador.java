package main;

import adapter.GerenciadorMidiaSocial;
import modelos.Conteudo;
import modelos.Estatisticas;
import modelos.Publicacao;

public class Agendador {
    
    public static void main(String[] args) {
        
        // Conteúdo Unificado a ser publicado
        Conteudo postOriginal = new Conteudo(
            "Adorando o Padrão Adapter para unificar APIs heterogêneas!", 
            "http://meusite.com/img_adapter.jpg", 
            "POST" // Tipo de publicação (importante para LinkedIn)
        );

        System.out.println("--- INICIANDO PROCESSAMENTO DE MÍDIA SOCIAL ---");

        // 1. Processando Twitter
        processarPlataforma(Plataforma.TWITTER, postOriginal);
        
        System.out.println("-------------------------------------------------");

        // 2. Processando LinkedIn
        processarPlataforma(Plataforma.LINKEDIN, postOriginal);

        System.out.println("-------------------------------------------------");

        // 3. Processando Instagram (Exemplo de erro de configuração/implementação)
        // processarPlataforma(Plataforma.INSTAGRAM, postOriginal);
    }

    private static void processarPlataforma(Plataforma plataforma, Conteudo conteudo) {
        System.out.println("\n[Plataforma: " + plataforma + "]");
        
        try {
            // TAREFA 3: Factory Method obtém o Adapter correto
            GerenciadorMidiaSocial manager = SocialMediaFactory.getAdapter(plataforma);
            
            // Autenticação (Unificada)
            manager.processarAutenticacao("token_seguro_123");
            
            // Publicação (Unificada, delegando a adaptação para o Adapter)
            Publicacao publicacao = manager.publicar(conteudo);
            System.out.println("Publicado com sucesso. ID: " + publicacao.getIdPublicacao());

            // Obtenção de Estatísticas (Unificada, delegando a adaptação)
            Estatisticas stats = manager.obterEstatisticas(publicacao.getIdPublicacao());
            System.out.println("-> Estatísticas (Unificadas): ");
            System.out.println("   Likes: " + stats.getLikes());
            System.out.println("   Comentários: " + stats.getComentarios());
            System.out.println("   Visualizações: " + stats.getVisualizacoes());

        } catch (Exception e) {
            // TAREFA 2: Tratamento de erro unificado (Captura qualquer falha)
            System.err.println("!! ERRO no processamento de " + plataforma + ": " + e.getMessage());
        }
    }
}