package com.mediasocial.factory;

import com.mediasocial.interfaces.RedeSocialAdapter;
import com.mediasocial.adapters.*;
import java.util.HashMap;
import java.util.Map;


public class RedeSocialFactory {
    
    public enum TipoPlataforma {
        TWITTER,
        INSTAGRAM,
        LINKEDIN,
        TIKTOK
    }

    public static class ConfiguracaoAuth {
        private Map<String, String> credenciais;
        
        public ConfiguracaoAuth() {
            this.credenciais = new HashMap<>();
        }
        
        public void adicionar(String chave, String valor) {
            credenciais.put(chave, valor);
        }
        
        public String obter(String chave) {
            return credenciais.get(chave);
        }
        
        public boolean contem(String chave) {
            return credenciais.containsKey(chave);
        }
    }
    
    public static RedeSocialAdapter criarAdapter(TipoPlataforma tipo, ConfiguracaoAuth config) {
        if (config == null) {
            throw new IllegalArgumentException("Configuracao nao pode ser nula");
        }
        
        switch (tipo) {
            case TWITTER:
                return criarTwitterAdapter(config);
                
            case INSTAGRAM:
                return criarInstagramAdapter(config);
                
            case LINKEDIN:
                return criarLinkedInAdapter(config);
                
            case TIKTOK:
                return criarTikTokAdapter(config);
                
            default:
                throw new IllegalArgumentException("Tipo de plataforma nao suportado: " + tipo);
        }
    }

    private static RedeSocialAdapter criarTwitterAdapter(ConfiguracaoAuth config) {
        String apiKey = config.obter("apiKey");
        String apiSecret = config.obter("apiSecret");
        
        if (apiKey == null || apiSecret == null) {
            throw new IllegalArgumentException("Twitter requer 'apiKey' e 'apiSecret'");
        }
        
        return new TwitterAdapter(apiKey, apiSecret);
    }
    
    private static RedeSocialAdapter criarInstagramAdapter(ConfiguracaoAuth config) {
        String accessToken = config.obter("accessToken");
        
        if (accessToken == null) {
            throw new IllegalArgumentException("Instagram requer 'accessToken'");
        }
        
        return new InstagramAdapter(accessToken);
    }
    
    private static RedeSocialAdapter criarLinkedInAdapter(ConfiguracaoAuth config) {
        String clientId = config.obter("clientId");
        String clientSecret = config.obter("clientSecret");
        
        if (clientId == null || clientSecret == null) {
            throw new IllegalArgumentException("LinkedIn requer 'clientId' e 'clientSecret'");
        }
        
        return new LinkedInAdapter(clientId, clientSecret);
    }
    
    private static RedeSocialAdapter criarTikTokAdapter(ConfiguracaoAuth config) {
        String appId = config.obter("appId");
        String appSecret = config.obter("appSecret");
        
        if (appId == null || appSecret == null) {
            throw new IllegalArgumentException("TikTok requer 'appId' e 'appSecret'");
        }
        
        return new TikTokAdapter(appId, appSecret);
    }
    
    public static Map<TipoPlataforma, RedeSocialAdapter> criarMultiplosAdapters(
            Map<TipoPlataforma, ConfiguracaoAuth> configuracoes) {
        
        Map<TipoPlataforma, RedeSocialAdapter> adapters = new HashMap<>();
        
        for (Map.Entry<TipoPlataforma, ConfiguracaoAuth> entry : configuracoes.entrySet()) {
            try {
                RedeSocialAdapter adapter = criarAdapter(entry.getKey(), entry.getValue());
                adapters.put(entry.getKey(), adapter);
            } catch (Exception e) {
                System.err.println("Erro ao criar adapter para " + entry.getKey() + ": " + e.getMessage());
            }
        }
        
        return adapters;
    }

    public static Map<TipoPlataforma, ConfiguracaoAuth> criarConfiguracoesExemplo() {
        Map<TipoPlataforma, ConfiguracaoAuth> configs = new HashMap<>();
        
        ConfiguracaoAuth twitterConfig = new ConfiguracaoAuth();
        twitterConfig.adicionar("apiKey", "twitter_api_key_123");
        twitterConfig.adicionar("apiSecret", "twitter_api_secret_456");
        configs.put(TipoPlataforma.TWITTER, twitterConfig);

        ConfiguracaoAuth instagramConfig = new ConfiguracaoAuth();
        instagramConfig.adicionar("accessToken", "instagram_access_token_789");
        configs.put(TipoPlataforma.INSTAGRAM, instagramConfig);
        
        ConfiguracaoAuth linkedInConfig = new ConfiguracaoAuth();
        linkedInConfig.adicionar("clientId", "linkedin_client_id_abc");
        linkedInConfig.adicionar("clientSecret", "linkedin_client_secret_def");
        configs.put(TipoPlataforma.LINKEDIN, linkedInConfig);
        
        ConfiguracaoAuth tikTokConfig = new ConfiguracaoAuth();
        tikTokConfig.adicionar("appId", "tiktok_app_id_xyz");
        tikTokConfig.adicionar("appSecret", "tiktok_app_secret_uvw");
        configs.put(TipoPlataforma.TIKTOK, tikTokConfig);
        
        return configs;
    }
}

