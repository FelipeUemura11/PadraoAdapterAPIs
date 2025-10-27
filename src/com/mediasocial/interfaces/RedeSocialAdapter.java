package com.mediasocial.interfaces;

import com.mediasocial.models.Conteudo;
import com.mediasocial.models.Publicacao;
import com.mediasocial.models.Estatisticas;

public interface RedeSocialAdapter {
    
    Publicacao publicar(Conteudo conteudo);
    Estatisticas obterEstatisticas(String idPublicacao);
    boolean removerPublicacao(String idPublicacao);
    String getNomePlataforma();
    boolean isAutenticado();
}

