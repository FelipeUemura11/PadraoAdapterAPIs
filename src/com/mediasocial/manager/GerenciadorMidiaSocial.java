package com.mediasocial.manager;

import com.mediasocial.interfaces.RedeSocialAdapter;
import com.mediasocial.models.Conteudo;
import com.mediasocial.models.Estatisticas;
import com.mediasocial.models.Publicacao;
import com.mediasocial.factory.RedeSocialFactory;

import java.util.*;

/**
 * Gerenciador unificado de múltiplas redes sociais
 * Usa o padrão Strategy para trocar entre diferentes plataformas
 */
public class GerenciadorMidiaSocial {
    
    private Map<String, RedeSocialAdapter> plataformas;
    private Map<String, List<Publicacao>> historicoPublicacoes;
    
    public GerenciadorMidiaSocial() {
        this.plataformas = new HashMap<>();
        this.historicoPublicacoes = new HashMap<>();
    }
    
    /**
     * Registra uma nova plataforma no gerenciador
     */
    public void registrarPlataforma(RedeSocialAdapter adapter) {
        if (adapter == null) {
            throw new IllegalArgumentException("Adapter não pode ser nulo");
        }
        
        String nomePlataforma = adapter.getNomePlataforma();
        plataformas.put(nomePlataforma, adapter);
        historicoPublicacoes.put(nomePlataforma, new ArrayList<>());
        
        System.out.println("✓ Plataforma " + nomePlataforma + " registrada com sucesso");
    }
    
    /**
     * Registra múltiplas plataformas de uma vez
     */
    public void registrarPlataformas(Collection<RedeSocialAdapter> adapters) {
        for (RedeSocialAdapter adapter : adapters) {
            registrarPlataforma(adapter);
        }
    }
    
    /**
     * Publica conteúdo em uma plataforma específica
     */
    public Publicacao publicarEm(String nomePlataforma, Conteudo conteudo) {
        RedeSocialAdapter adapter = plataformas.get(nomePlataforma);
        
        if (adapter == null) {
            System.err.println("✗ Plataforma não encontrada: " + nomePlataforma);
            return new Publicacao(null, nomePlataforma, false, "Plataforma não registrada");
        }
        
        if (!adapter.isAutenticado()) {
            System.err.println("✗ Não autenticado na plataforma: " + nomePlataforma);
            return new Publicacao(null, nomePlataforma, false, "Não autenticado");
        }
        
        Publicacao publicacao = adapter.publicar(conteudo);
        
        if (publicacao.isSucesso()) {
            historicoPublicacoes.get(nomePlataforma).add(publicacao);
            System.out.println("✓ Publicado em " + nomePlataforma + ": " + publicacao.getId());
        } else {
            System.err.println("✗ Falha ao publicar em " + nomePlataforma + ": " + publicacao.getMensagem());
        }
        
        return publicacao;
    }
    
    /**
     * Publica conteúdo em todas as plataformas registradas
     */
    public Map<String, Publicacao> publicarEmTodas(Conteudo conteudo) {
        Map<String, Publicacao> resultados = new HashMap<>();
        
        System.out.println("\n=== Iniciando publicação em todas as plataformas ===");
        
        for (String nomePlataforma : plataformas.keySet()) {
            Publicacao publicacao = publicarEm(nomePlataforma, conteudo);
            resultados.put(nomePlataforma, publicacao);
        }
        
        System.out.println("=== Publicação concluída ===\n");
        
        return resultados;
    }
    
    /**
     * Publica conteúdo em plataformas específicas
     */
    public Map<String, Publicacao> publicarEmMultiplas(Conteudo conteudo, List<String> plataformasAlvo) {
        Map<String, Publicacao> resultados = new HashMap<>();
        
        System.out.println("\n=== Iniciando publicação em plataformas selecionadas ===");
        
        for (String nomePlataforma : plataformasAlvo) {
            Publicacao publicacao = publicarEm(nomePlataforma, conteudo);
            resultados.put(nomePlataforma, publicacao);
        }
        
        System.out.println("=== Publicação concluída ===\n");
        
        return resultados;
    }
    
    /**
     * Obtém estatísticas de uma publicação específica
     */
    public Estatisticas obterEstatisticas(String nomePlataforma, String idPublicacao) {
        RedeSocialAdapter adapter = plataformas.get(nomePlataforma);
        
        if (adapter == null) {
            System.err.println("✗ Plataforma não encontrada: " + nomePlataforma);
            return null;
        }
        
        return adapter.obterEstatisticas(idPublicacao);
    }
    
    /**
     * Remove uma publicação de uma plataforma específica
     */
    public boolean removerPublicacao(String nomePlataforma, String idPublicacao) {
        RedeSocialAdapter adapter = plataformas.get(nomePlataforma);
        
        if (adapter == null) {
            System.err.println("✗ Plataforma não encontrada: " + nomePlataforma);
            return false;
        }
        
        boolean removido = adapter.removerPublicacao(idPublicacao);
        
        if (removido) {
            System.out.println("✓ Publicação removida de " + nomePlataforma);
        } else {
            System.err.println("✗ Falha ao remover publicação de " + nomePlataforma);
        }
        
        return removido;
    }
    
    /**
     * Obtém o histórico de publicações de uma plataforma
     */
    public List<Publicacao> obterHistorico(String nomePlataforma) {
        return historicoPublicacoes.getOrDefault(nomePlataforma, new ArrayList<>());
    }
    
    /**
     * Obtém todas as publicações de todas as plataformas
     */
    public Map<String, List<Publicacao>> obterHistoricoCompleto() {
        return new HashMap<>(historicoPublicacoes);
    }
    
    /**
     * Lista todas as plataformas registradas
     */
    public Set<String> listarPlataformas() {
        return plataformas.keySet();
    }
    
    /**
     * Verifica o status de autenticação de todas as plataformas
     */
    public void verificarStatus() {
        System.out.println("\n=== Status das Plataformas ===");
        
        for (Map.Entry<String, RedeSocialAdapter> entry : plataformas.entrySet()) {
            String nome = entry.getKey();
            RedeSocialAdapter adapter = entry.getValue();
            String status = adapter.isAutenticado() ? "✓ Autenticado" : "✗ Não Autenticado";
            System.out.println(nome + ": " + status);
        }
        
        System.out.println("==============================\n");
    }
    
    /**
     * Gera relatório de desempenho consolidado
     */
    public void gerarRelatorioDesempenho() {
        System.out.println("\n=== Relatório de Desempenho ===");
        
        for (Map.Entry<String, List<Publicacao>> entry : historicoPublicacoes.entrySet()) {
            String plataforma = entry.getKey();
            List<Publicacao> publicacoes = entry.getValue();
            
            long sucesso = publicacoes.stream().filter(Publicacao::isSucesso).count();
            long falhas = publicacoes.size() - sucesso;
            
            System.out.println(plataforma + ":");
            System.out.println("  Total de publicações: " + publicacoes.size());
            System.out.println("  Sucessos: " + sucesso);
            System.out.println("  Falhas: " + falhas);
            
            if (!publicacoes.isEmpty()) {
                System.out.println("  Última publicação: " + 
                    publicacoes.get(publicacoes.size() - 1).getDataPublicacao());
            }
            System.out.println();
        }
        
        System.out.println("================================\n");
    }
}

