package com.mediasocial;

import com.mediasocial.factory.RedeSocialFactory;
import com.mediasocial.factory.RedeSocialFactory.TipoPlataforma;
import com.mediasocial.factory.RedeSocialFactory.ConfiguracaoAuth;
import com.mediasocial.interfaces.RedeSocialAdapter;
import com.mediasocial.manager.GerenciadorMidiaSocial;
import com.mediasocial.models.Conteudo;
import com.mediasocial.models.Publicacao;
import com.mediasocial.models.Estatisticas;

import java.util.*;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("================================================================");
        System.out.println("  Sistema de Integracao de APIs de Midia Social - Padrao Adapter");
        System.out.println("================================================================\n");
        
        demonstracaoCompleta();
    }
    
    private static void demonstracaoCompleta() {
        // 1. Criar configurações usando a Factory
        System.out.println("[1] Criando configuracoes de autenticacao...\n");
        Map<TipoPlataforma, ConfiguracaoAuth> configs = RedeSocialFactory.criarConfiguracoesExemplo();
        
        // 2. Criar adapters usando Factory Method
        System.out.println("[2] Criando adapters para cada plataforma...\n");
        Map<TipoPlataforma, RedeSocialAdapter> adapters = RedeSocialFactory.criarMultiplosAdapters(configs);
        
        // 3. Inicializar o Gerenciador
        System.out.println("\n[3] Inicializando Gerenciador de Midias Sociais...\n");
        GerenciadorMidiaSocial gerenciador = new GerenciadorMidiaSocial();
        gerenciador.registrarPlataformas(adapters.values());
        
        // 4. Verificar status de autenticação
        gerenciador.verificarStatus();
        
        // 5. Criar conteudo para publicacao
        System.out.println("[4] Preparando conteudo para publicacao...\n");
        
        // Post com imagens
        Conteudo conteudo1 = new Conteudo(
            "Lancamento do nosso novo produto! Estamos muito empolgados com essa novidade!",
            Arrays.asList("https://exemplo.com/imagem1.jpg", "https://exemplo.com/imagem2.jpg"),
            null,
            Arrays.asList("#novoproduto", "#inovacao", "#tecnologia")
        );
        
        System.out.println(">> Conteudo 1 criado: Post com imagens para redes sociais");
        
        // 6. Publicar em todas as plataformas
        System.out.println("\n[5] Publicando conteudo em multiplas plataformas...");
        Map<String, Publicacao> resultados1 = gerenciador.publicarEmMultiplas(
            conteudo1, 
            Arrays.asList("Twitter", "Instagram", "LinkedIn")
        );
        
        // 7. Criar conteudo com video para TikTok
        System.out.println("[6] Preparando conteudo de video para TikTok...\n");
        
        Conteudo conteudoVideo = new Conteudo(
            "Confira nosso novo tutorial! #tutorial #aprendizado",
            null,
            "https://exemplo.com/video.mp4",
            Arrays.asList("#tutorial", "#aprendizado", "#dicas")
        );
        
        System.out.println(">> Conteudo de video criado para TikTok\n");
        
        // 8. Publicar vídeo no TikTok
        System.out.println("[7] Publicando video no TikTok...");
        Publicacao publicacaoTikTok = gerenciador.publicarEm("TikTok", conteudoVideo);
        
        // 9. Aguardar um pouco (simulação)
        aguardar(1000);
        
        // 10. Obter estatísticas das publicações
        System.out.println("\n[8] Obtendo estatisticas das publicacoes...\n");
        exibirEstatisticas(gerenciador, resultados1);
        
        if (publicacaoTikTok.isSucesso()) {
            Estatisticas statsTikTok = gerenciador.obterEstatisticas("TikTok", publicacaoTikTok.getId());
            System.out.println(">> " + statsTikTok);
        }
        
        // 11. Criar mais um conteúdo para demonstração
        System.out.println("\n[9] Publicando segundo conteudo...\n");
        
        Conteudo conteudo2 = new Conteudo(
            "Agradecemos o apoio de todos! Juntos somos mais fortes.",
            Arrays.asList("https://exemplo.com/agradecimento.jpg"),
            null,
            Arrays.asList("#agradecimento", "#comunidade", "#juntos")
        );
        
        Map<String, Publicacao> resultados2 = gerenciador.publicarEmMultiplas(
            conteudo2,
            Arrays.asList("Twitter", "LinkedIn")
        );
        
        // 12. Gerar relatório de desempenho
        System.out.println("\n[10] Gerando relatorio de desempenho...");
        gerenciador.gerarRelatorioDesempenho();
        
        // 13. Demonstrar remoção de publicação
        System.out.println("[11] Demonstrando remocao de publicacao...\n");
        
        // Pega uma publicação bem-sucedida do Twitter para remover
        Publicacao publicacaoTwitter = resultados1.get("Twitter");
        if (publicacaoTwitter != null && publicacaoTwitter.isSucesso()) {
            boolean removido = gerenciador.removerPublicacao("Twitter", publicacaoTwitter.getId());
            if (removido) {
                System.out.println(">> Publicacao " + publicacaoTwitter.getId() + " removida com sucesso\n");
            }
        }

        System.out.println("[12] Exibindo historico de publicacoes...\n");
        exibirHistorico(gerenciador);

        System.out.println("\n========================================");
        System.out.println("       Demonstracao Concluida!         ");
        System.out.println("========================================");
        
        System.out.println("\n[OK] Padroes Demonstrados:");
        System.out.println("   - Adapter Pattern: Unificacao de APIs heterogeneas");
        System.out.println("   - Factory Method: Criacao dinamica de adapters");
        System.out.println("   - Strategy Pattern: Troca dinamica entre plataformas");
        
        System.out.println("\n[OK] Funcionalidades Demonstradas:");
        System.out.println("   - Publicacao unificada em multiplas plataformas");
        System.out.println("   - Adaptacao de conteudo para cada plataforma");
        System.out.println("   - Obtencao de estatisticas normalizadas");
        System.out.println("   - Remocao de publicacoes");
        System.out.println("   - Historico e relatorios de desempenho");
        
        System.out.println("\n[OK] Plataformas Integradas:");
        System.out.println("   - Twitter (API com tweets)");
        System.out.println("   - Instagram (API com posts e imagens)");
        System.out.println("   - LinkedIn (API com shares profissionais)");
        System.out.println("   - TikTok (API com videos)");
    }
    
    // estatisticas de publicacoes
    private static void exibirEstatisticas(GerenciadorMidiaSocial gerenciador, Map<String, Publicacao> publicacoes) {
        for (Map.Entry<String, Publicacao> entry : publicacoes.entrySet()) {
            String plataforma = entry.getKey();
            Publicacao publicacao = entry.getValue();
            
            if (publicacao.isSucesso()) {
                try {
                    Estatisticas stats = gerenciador.obterEstatisticas(plataforma, publicacao.getId());
                    System.out.println(">> " + stats);
                } catch (Exception e) {
                    System.err.println("Erro ao obter estatisticas de " + plataforma + ": " + e.getMessage());
                }
            }
        }
    }
    
    // historico de publicacoes
    private static void exibirHistorico(GerenciadorMidiaSocial gerenciador) {
        Map<String, List<Publicacao>> historico = gerenciador.obterHistoricoCompleto();
        
        for (Map.Entry<String, List<Publicacao>> entry : historico.entrySet()) {
            String plataforma = entry.getKey();
            List<Publicacao> publicacoes = entry.getValue();
            
            System.out.println(">> " + plataforma + " (" + publicacoes.size() + " publicacoes)");
            
            for (Publicacao pub : publicacoes) {
                String status = pub.isSucesso() ? "[OK]" : "[ERRO]";
                System.out.println("   " + status + " " + pub.getId() + " - " + pub.getMensagem());
            }
            System.out.println();
        }
    }
    
    // Aguarda um tempo (espera)
    private static void aguardar(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

