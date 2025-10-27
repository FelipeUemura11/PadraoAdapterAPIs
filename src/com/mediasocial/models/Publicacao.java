package com.mediasocial.models;

import java.time.LocalDateTime;

public class Publicacao {
    private String id;
    private String plataforma;
    private boolean sucesso;
    private String mensagem;
    private LocalDateTime dataPublicacao;
    private String urlPublicacao;
    
    public Publicacao(String id, String plataforma, boolean sucesso, String mensagem) {
        this.id = id;
        this.plataforma = plataforma;
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.dataPublicacao = LocalDateTime.now();
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getPlataforma() {
        return plataforma;
    }
    
    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }
    
    public boolean isSucesso() {
        return sucesso;
    }
    
    public void setSucesso(boolean sucesso) {
        this.sucesso = sucesso;
    }
    
    public String getMensagem() {
        return mensagem;
    }
    
    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
    
    public LocalDateTime getDataPublicacao() {
        return dataPublicacao;
    }
    
    public void setDataPublicacao(LocalDateTime dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }
    
    public String getUrlPublicacao() {
        return urlPublicacao;
    }
    
    public void setUrlPublicacao(String urlPublicacao) {
        this.urlPublicacao = urlPublicacao;
    }
    
    @Override
    public String toString() {
        return "Publicacao{" + "id='" + id + '\'' +", plataforma='" + plataforma + '\'' +", sucesso=" + sucesso +", mensagem='" + mensagem + '\'' +", dataPublicacao=" + dataPublicacao + '}';
    }
}

