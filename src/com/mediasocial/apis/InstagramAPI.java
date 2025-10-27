package com.mediasocial.apis;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class InstagramAPI {
    private String accessToken;
    private boolean connected;
    private Map<String, InstagramPost> posts;
    
    public InstagramAPI(String accessToken) {
        this.accessToken = accessToken;
        this.posts = new HashMap<>();
        connect();
    }
    
    private void connect() {

        this.connected = (accessToken != null && !accessToken.isEmpty());
        if (connected) {
            System.out.println("[Instagram] Conectado com sucesso");
        }
    }
    
    public String createPost(String caption, List<String> imageUrls, List<String> tags) {
        if (!connected) {
            throw new RuntimeException("Nao conectado ao Instagram");
        }
        
        String postId = "ig_" + UUID.randomUUID().toString().substring(0, 8);
        InstagramPost post = new InstagramPost(postId, caption, imageUrls, tags);
        posts.put(postId, post);
        
        System.out.println("[Instagram] Post criado com ID: " + postId);
        return postId;
    }
    
    public InstagramMetrics getPostMetrics(String postId) {
        InstagramPost post = posts.get(postId);
        if (post == null) {
            throw new RuntimeException("Post nao encontrado: " + postId);
        }
        
        return new InstagramMetrics(
            (int)(Math.random() * 10000),
            (int)(Math.random() * 500),
            (int)(Math.random() * 2000),
            (int)(Math.random() * 50000)
        );
    }
    
    public boolean removePost(String postId) {
        return posts.remove(postId) != null;
    }
    
    public boolean isConnected() {
        return connected;
    }
    
    public static class InstagramPost {
        public String id;
        public String caption;
        public List<String> imageUrls;
        public List<String> tags;
        
        public InstagramPost(String id, String caption, List<String> imageUrls, List<String> tags) {
            this.id = id;
            this.caption = caption;
            this.imageUrls = imageUrls;
            this.tags = tags;
        }
    }
    
    public static class InstagramMetrics {
        public int likes;
        public int comments;
        public int shares;
        public int reach;
        
        public InstagramMetrics(int likes, int comments, int shares, int reach) {
            this.likes = likes;
            this.comments = comments;
            this.shares = shares;
            this.reach = reach;
        }
    }
}

