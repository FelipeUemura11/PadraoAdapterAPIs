package com.mediasocial.adapters;

import com.mediasocial.interfaces.RedeSocialAdapter;
import com.mediasocial.models.Conteudo;
import com.mediasocial.models.Estatisticas;
import com.mediasocial.models.Publicacao;
import com.mediasocial.apis.TikTokAPI;

public class TikTokAdapter implements RedeSocialAdapter {
    private TikTokAPI tikTokAPI;
    private static final String PLATAFORMA = "TikTok";
    
    public TikTokAdapter(String appId, String appSecret) {
        this.tikTokAPI = new TikTokAPI(appId, appSecret);
    }
    
    @Override
    public Publicacao publicar(Conteudo conteudo) {
        try {
            String videoUrl = conteudo.getVideoUrl();
            if (videoUrl == null || videoUrl.isEmpty()) {
                return new Publicacao(null, PLATAFORMA, false, 
                    "TikTok requer um video para publicacao");
            }
            
            String description = conteudo.getTexto();
            
            if (description == null) {
                description = "";
            }
            
            String videoId = tikTokAPI.uploadVideo(videoUrl, description, conteudo.getHashtags());
            
            Publicacao publicacao = new Publicacao(videoId, PLATAFORMA, true, "Video enviado para o TikTok com sucesso");
            publicacao.setUrlPublicacao("https://tiktok.com/@user/video/" + videoId);
            return publicacao;
            
        } catch (Exception e) {
            return new Publicacao(null, PLATAFORMA, false, "Erro ao publicar: " + e.getMessage());
        }
    }
    
    @Override
    public Estatisticas obterEstatisticas(String idPublicacao) {
        try {
            TikTokAPI.TikTokStats stats = tikTokAPI.getVideoStats(idPublicacao);
            
            Estatisticas estatisticas = new Estatisticas(idPublicacao, PLATAFORMA);
            estatisticas.setCurtidas(stats.likes);
            estatisticas.setCompartilhamentos(stats.shares);
            estatisticas.setComentarios(stats.comments);
            estatisticas.setVisualizacoes(stats.views);
            
            if (stats.views > 0) {
                int totalEngajamento = stats.likes + stats.comments + stats.shares;
                estatisticas.setEngajamento((totalEngajamento / (double)stats.views) * 100);
            }
            
            return estatisticas;
            
        } catch (Exception e) {
            System.err.println("Erro ao obter stats do TikTok: " + e.getMessage());
            return new Estatisticas(idPublicacao, PLATAFORMA);
        }
    }
    
    @Override
    public boolean removerPublicacao(String idPublicacao) {
        try {
            return tikTokAPI.deleteVideo(idPublicacao);
        } catch (Exception e) {
            System.err.println("Erro ao remover video do TikTok: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public String getNomePlataforma() {
        return PLATAFORMA;
    }
    
    @Override
    public boolean isAutenticado() {
        return tikTokAPI.isInitialized();
    }
}

