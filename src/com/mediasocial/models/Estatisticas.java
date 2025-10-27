package com.mediasocial.models;

public class Estatisticas {
    private String idPublicacao;
    private String plataforma;
    private int curtidas;
    private int compartilhamentos;
    private int comentarios;
    private int visualizacoes;
    private double engajamento;
    
    public Estatisticas(String idPublicacao, String plataforma) {
        this.idPublicacao = idPublicacao;
        this.plataforma = plataforma;
    }
    
    public String getIdPublicacao() {
        return idPublicacao;
    }
    
    public void setIdPublicacao(String idPublicacao) {
        this.idPublicacao = idPublicacao;
    }
    
    public String getPlataforma() {
        return plataforma;
    }
    
    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }
    
    public int getCurtidas() {
        return curtidas;
    }
    
    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }
    
    public int getCompartilhamentos() {
        return compartilhamentos;
    }
    
    public void setCompartilhamentos(int compartilhamentos) {
        this.compartilhamentos = compartilhamentos;
    }
    
    public int getComentarios() {
        return comentarios;
    }
    
    public void setComentarios(int comentarios) {
        this.comentarios = comentarios;
    }
    
    public int getVisualizacoes() {
        return visualizacoes;
    }
    
    public void setVisualizacoes(int visualizacoes) {
        this.visualizacoes = visualizacoes;
    }
    
    public double getEngajamento() {
        return engajamento;
    }
    
    public void setEngajamento(double engajamento) {
        this.engajamento = engajamento;
    }
    
    @Override
    public String toString() {
        return "Estatisticas{" +
                "plataforma='" + plataforma + '\'' +
                ", curtidas=" + curtidas +
                ", compartilhamentos=" + compartilhamentos +
                ", comentarios=" + comentarios +
                ", visualizacoes=" + visualizacoes +
                ", engajamento=" + String.format("%.2f", engajamento) + "%" +
                '}';
    }
}

