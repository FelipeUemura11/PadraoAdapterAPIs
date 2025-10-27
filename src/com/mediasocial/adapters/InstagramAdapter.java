package com.mediasocial.adapters;

import com.mediasocial.interfaces.RedeSocialAdapter;
import com.mediasocial.models.Conteudo;
import com.mediasocial.models.Estatisticas;
import com.mediasocial.models.Publicacao;
import com.mediasocial.apis.InstagramAPI;

import java.util.ArrayList;
import java.util.List;

public class InstagramAdapter implements RedeSocialAdapter {
    private InstagramAPI instagramAPI;
    private static final String PLATAFORMA = "Instagram";
    
    public InstagramAdapter(String accessToken) {
        this.instagramAPI = new InstagramAPI(accessToken);
    }
    
    @Override
    public Publicacao publicar(Conteudo conteudo) {
        try {
            String caption = conteudo.getTexto();
            
            List<String> imagensUrl = conteudo.getImagensUrl();
            if (imagensUrl == null || imagensUrl.isEmpty()) {
                imagensUrl = new ArrayList<>();
                imagensUrl.add("https://placeholder.com/default.jpg");
            }
            
            List<String> hashtags = conteudo.getHashtags();
            if (hashtags != null && !hashtags.isEmpty()) {
                for (String tag : hashtags) {
                    if (!tag.startsWith("#")) {
                        caption += " #" + tag;
                    } else {
                        caption += " " + tag;
                    }
                }
            }
            
            String postId = instagramAPI.createPost(caption, imagensUrl, hashtags);
            
            Publicacao publicacao = new Publicacao(postId, PLATAFORMA, true, "Post do Instagram criado com sucesso");
            publicacao.setUrlPublicacao("https://instagram.com/p/" + postId);
            return publicacao;
            
        } catch (Exception e) {
            return new Publicacao(null, PLATAFORMA, false, "Erro ao publicar: " + e.getMessage());
        }
    }
    
    @Override
    public Estatisticas obterEstatisticas(String idPublicacao) {
        try {
            InstagramAPI.InstagramMetrics metrics = instagramAPI.getPostMetrics(idPublicacao);
            
            Estatisticas estatisticas = new Estatisticas(idPublicacao, PLATAFORMA);
            estatisticas.setCurtidas(metrics.likes);
            estatisticas.setCompartilhamentos(metrics.shares);
            estatisticas.setComentarios(metrics.comments);
            estatisticas.setVisualizacoes(metrics.reach);
            
            if (metrics.reach > 0) {
                int totalEngajamento = metrics.likes + metrics.comments + metrics.shares;
                estatisticas.setEngajamento((totalEngajamento / (double)metrics.reach) * 100);
            }
            
            return estatisticas;
            
        } catch (Exception e) {
            System.err.println("Erro ao obter metricas do Instagram: " + e.getMessage());
            return new Estatisticas(idPublicacao, PLATAFORMA);
        }
    }
    
    @Override
    public boolean removerPublicacao(String idPublicacao) {
        try {
            return instagramAPI.removePost(idPublicacao);
        } catch (Exception e) {
            System.err.println("Erro ao remover post do Instagram: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public String getNomePlataforma() {
        return PLATAFORMA;
    }
    
    @Override
    public boolean isAutenticado() {
        return instagramAPI.isConnected();
    }
}

