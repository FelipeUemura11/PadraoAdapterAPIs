package com.mediasocial.apis;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class LinkedInAPI {
    private String clientId;
    private String clientSecret;
    private boolean authorized;
    private Map<String, LinkedInShare> shares;
    
    public LinkedInAPI(String clientId, String clientSecret) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.shares = new HashMap<>();
        authorize();
    }
    
    private void authorize() {

        this.authorized = (clientId != null && clientSecret != null);
        if (authorized) {
            System.out.println("[LinkedIn] Autorizacao bem-sucedida");
        }
    }
    
    public String shareContent(String commentary, String articleUrl, String mediaUrl) {
        if (!authorized) {
            throw new RuntimeException("Nao autorizado no LinkedIn");
        }
        
        String shareId = "li_" + UUID.randomUUID().toString().substring(0, 8);
        LinkedInShare share = new LinkedInShare(shareId, commentary, articleUrl, mediaUrl);
        shares.put(shareId, share);
        
        System.out.println("[LinkedIn] Conteudo compartilhado com ID: " + shareId);
        return shareId;
    }
    
    public LinkedInAnalytics getShareAnalytics(String shareId) {
        LinkedInShare share = shares.get(shareId);
        if (share == null) {
            throw new RuntimeException("Share nao encontrado: " + shareId);
        }

        return new LinkedInAnalytics(
            (int)(Math.random() * 500),
            (int)(Math.random() * 200),
            (int)(Math.random() * 300),
            (int)(Math.random() * 10000) 
        );
    }
    
    public boolean deleteShare(String shareId) {
        return shares.remove(shareId) != null;
    }
    
    public boolean isAuthorized() {
        return authorized;
    }
    

    public static class LinkedInShare {
        public String id;
        public String commentary;
        public String articleUrl;
        public String mediaUrl;
        
        public LinkedInShare(String id, String commentary, String articleUrl, String mediaUrl) {
            this.id = id;
            this.commentary = commentary;
            this.articleUrl = articleUrl;
            this.mediaUrl = mediaUrl;
        }
    }
    
    public static class LinkedInAnalytics {
        public int reactions;
        public int comments;
        public int shares;
        public int impressions;
        
        public LinkedInAnalytics(int reactions, int comments, int shares, int impressions) {
            this.reactions = reactions;
            this.comments = comments;
            this.shares = shares;
            this.impressions = impressions;
        }
    }
}

