package com.mediasocial.adapters;

import com.mediasocial.interfaces.RedeSocialAdapter;
import com.mediasocial.models.Conteudo;
import com.mediasocial.models.Estatisticas;
import com.mediasocial.models.Publicacao;
import com.mediasocial.apis.LinkedInAPI;

public class LinkedInAdapter implements RedeSocialAdapter {
    private LinkedInAPI linkedInAPI;
    private static final String PLATAFORMA = "LinkedIn";
    
    public LinkedInAdapter(String clientId, String clientSecret) {
        this.linkedInAPI = new LinkedInAPI(clientId, clientSecret);
    }
    
    @Override
    public Publicacao publicar(Conteudo conteudo) {
        try {
            String commentary = conteudo.getTexto();
            
            if (conteudo.getHashtags() != null && !conteudo.getHashtags().isEmpty()) {
                commentary += "\n\n" + String.join(" ", conteudo.getHashtags());
            }
            
            String articleUrl = null;
            

            String mediaUrl = null;
            if (conteudo.getImagensUrl() != null && !conteudo.getImagensUrl().isEmpty()) {
                mediaUrl = conteudo.getImagensUrl().get(0);
            } else if (conteudo.getVideoUrl() != null) {
                mediaUrl = conteudo.getVideoUrl();
            }
            
            String shareId = linkedInAPI.shareContent(commentary, articleUrl, mediaUrl);
            
            Publicacao publicacao = new Publicacao(shareId, PLATAFORMA, true, "Conteudo compartilhado no LinkedIn com sucesso");
            publicacao.setUrlPublicacao("https://linkedin.com/feed/update/" + shareId);
            return publicacao;
            
        } catch (Exception e) {
            return new Publicacao(null, PLATAFORMA, false, "Erro ao publicar: " + e.getMessage());
        }
    }
    
    @Override
    public Estatisticas obterEstatisticas(String idPublicacao) {
        try {
            LinkedInAPI.LinkedInAnalytics analytics = linkedInAPI.getShareAnalytics(idPublicacao);
            
            Estatisticas estatisticas = new Estatisticas(idPublicacao, PLATAFORMA);
            estatisticas.setCurtidas(analytics.reactions);
            estatisticas.setCompartilhamentos(analytics.shares);
            estatisticas.setComentarios(analytics.comments);
            estatisticas.setVisualizacoes(analytics.impressions);
            
            if (analytics.impressions > 0) {
                int totalEngajamento = analytics.reactions + analytics.comments + analytics.shares;
                estatisticas.setEngajamento((totalEngajamento / (double)analytics.impressions) * 100);
            }
            
            return estatisticas;
            
        } catch (Exception e) {
            System.err.println("Erro ao obter analytics do LinkedIn: " + e.getMessage());
            return new Estatisticas(idPublicacao, PLATAFORMA);
        }
    }
    
    @Override
    public boolean removerPublicacao(String idPublicacao) {
        try {
            return linkedInAPI.deleteShare(idPublicacao);
        } catch (Exception e) {
            System.err.println("Erro ao remover share do LinkedIn: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public String getNomePlataforma() {
        return PLATAFORMA;
    }
    
    @Override
    public boolean isAutenticado() {
        return linkedInAPI.isAuthorized();
    }
}

