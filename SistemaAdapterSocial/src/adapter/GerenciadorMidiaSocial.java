package adapter;

import modelos.Conteudo;
import modelos.Estatisticas;
import modelos.Publicacao;

// Interface unificada que o sistema espera (Target)
public interface GerenciadorMidiaSocial {
    
    void processarAutenticacao(String token); // Exemplo de método unificado
    
    // TAREFA 1: Publicar Conteúdo
    Publicacao publicar(Conteudo conteudo);

    // TAREFA 1: Obter Estatísticas
    Estatisticas obterEstatisticas(String idPublicacao);
}