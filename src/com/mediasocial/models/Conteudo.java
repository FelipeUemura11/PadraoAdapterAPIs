package com.mediasocial.models;
import java.time.LocalDateTime;
import java.util.List;

public class Conteudo {
    private String texto;
    private List<String> imagensUrl;
    private String videoUrl;
    private List<String> hashtags;
    private LocalDateTime dataAgendamento;
    
    public Conteudo(String texto, List<String> imagensUrl, String videoUrl, List<String> hashtags) {
        this.texto = texto;
        this.imagensUrl = imagensUrl;
        this.videoUrl = videoUrl;
        this.hashtags = hashtags;
        this.dataAgendamento = LocalDateTime.now();
    }
    
    public String getTexto() {
        return texto;
    }
    
    public void setTexto(String texto) {
        this.texto = texto;
    }
    
    public List<String> getImagensUrl() {
        return imagensUrl;
    }
    
    public void setImagensUrl(List<String> imagensUrl) {
        this.imagensUrl = imagensUrl;
    }
    
    public String getVideoUrl() {
        return videoUrl;
    }
    
    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }
    
    public List<String> getHashtags() {
        return hashtags;
    }
    
    public void setHashtags(List<String> hashtags) {
        this.hashtags = hashtags;
    }
    
    public LocalDateTime getDataAgendamento() {
        return dataAgendamento;
    }
    
    public void setDataAgendamento(LocalDateTime dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
    }
    
    @Override
    public String toString() {
        return "Conteudo{" + "texto='" + texto + '\'' +", hashtags=" + hashtags + ", dataAgendamento=" + dataAgendamento + '}';
    }
}

