package com.mediasocial.adapters;

import com.mediasocial.interfaces.RedeSocialAdapter;
import com.mediasocial.models.Conteudo;
import com.mediasocial.models.Estatisticas;
import com.mediasocial.models.Publicacao;
import com.mediasocial.apis.TwitterAPI;

/**
 * Adapter para API do Twitter
 * Adapta a interface do Twitter para a interface unificada
 */
public class TwitterAdapter implements RedeSocialAdapter {
    private TwitterAPI twitterAPI;
    private static final String PLATAFORMA = "Twitter";
    
    public TwitterAdapter(String apiKey, String apiSecret) {
        this.twitterAPI = new TwitterAPI(apiKey, apiSecret);
    }
    
    @Override
    public Publicacao publicar(Conteudo conteudo) {
        try {
            // Adapta o conteúdo para o formato do Twitter
            String texto = conteudo.getTexto();
            
            // Twitter limita tweets a 280 caracteres
            if (texto != null && texto.length() > 280) {
                texto = texto.substring(0, 277) + "...";
            }
            
            // Adiciona hashtags ao texto
            if (conteudo.getHashtags() != null && !conteudo.getHashtags().isEmpty()) {
                texto += " " + String.join(" ", conteudo.getHashtags());
            }
            
            // Twitter só aceita uma mídia por tweet nesta simulação
            String mediaUrl = null;
            if (conteudo.getImagensUrl() != null && !conteudo.getImagensUrl().isEmpty()) {
                mediaUrl = conteudo.getImagensUrl().get(0);
            } else if (conteudo.getVideoUrl() != null) {
                mediaUrl = conteudo.getVideoUrl();
            }
            
            String tweetId = twitterAPI.postTweet(texto, mediaUrl);
            
            Publicacao publicacao = new Publicacao(tweetId, PLATAFORMA, true, "Tweet publicado com sucesso");
            publicacao.setUrlPublicacao("https://twitter.com/post/" + tweetId);
            return publicacao;
            
        } catch (Exception e) {
            return new Publicacao(null, PLATAFORMA, false, "Erro ao publicar: " + e.getMessage());
        }
    }
    
    @Override
    public Estatisticas obterEstatisticas(String idPublicacao) {
        try {
            TwitterAPI.TweetStats stats = twitterAPI.getTweetStats(idPublicacao);
            
            Estatisticas estatisticas = new Estatisticas(idPublicacao, PLATAFORMA);
            estatisticas.setCurtidas(stats.likes);
            estatisticas.setCompartilhamentos(stats.retweets);
            estatisticas.setComentarios(stats.replies);
            estatisticas.setVisualizacoes(stats.likes * 10);
            
            int totalEngajamento = stats.likes + stats.retweets + stats.replies;
            estatisticas.setEngajamento((totalEngajamento / 100.0) * 100);
            
            return estatisticas;
            
        } catch (Exception e) {
            System.err.println("Erro ao obter estatisticas do Twitter: " + e.getMessage());
            return new Estatisticas(idPublicacao, PLATAFORMA);
        }
    }
    
    @Override
    public boolean removerPublicacao(String idPublicacao) {
        try {
            return twitterAPI.deleteTweet(idPublicacao);
        } catch (Exception e) {
            System.err.println("Erro ao remover tweet: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public String getNomePlataforma() {
        return PLATAFORMA;
    }
    
    @Override
    public boolean isAutenticado() {
        return twitterAPI.isAuthenticated();
    }
}

