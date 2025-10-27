package com.mediasocial.apis;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TikTokAPI {
    private String appId;
    private String appSecret;
    private boolean initialized;
    private Map<String, TikTokVideo> videos;
    
    public TikTokAPI(String appId, String appSecret) {
        this.appId = appId;
        this.appSecret = appSecret;
        this.videos = new HashMap<>();
        initialize();
    }
    
    private void initialize() {
        this.initialized = (appId != null && appSecret != null);
        if (initialized) {
            System.out.println("[TikTok] API inicializada com sucesso");
        }
    }
    
    public String uploadVideo(String videoUrl, String description, List<String> hashtags) {
        if (!initialized) {
            throw new RuntimeException("API do TikTok nao inicializada");
        }
        
        String videoId = "tt_" + UUID.randomUUID().toString().substring(0, 8);
        TikTokVideo video = new TikTokVideo(videoId, videoUrl, description, hashtags);
        videos.put(videoId, video);
        
        System.out.println("[TikTok] Video enviado com ID: " + videoId);
        return videoId;
    }
    
    public TikTokStats getVideoStats(String videoId) {
        TikTokVideo video = videos.get(videoId);
        if (video == null) {
            throw new RuntimeException("Video nao encontrado: " + videoId);
        }
        
        return new TikTokStats(
            (int)(Math.random() * 100000), // views
            (int)(Math.random() * 20000),  // likes
            (int)(Math.random() * 1000),   // comments
            (int)(Math.random() * 5000)    // shares
        );
    }
    
    public boolean deleteVideo(String videoId) {
        return videos.remove(videoId) != null;
    }
    
    public boolean isInitialized() {
        return initialized;
    }
    
    public static class TikTokVideo {
        public String id;
        public String videoUrl;
        public String description;
        public List<String> hashtags;
        
        public TikTokVideo(String id, String videoUrl, String description, List<String> hashtags) {
            this.id = id;
            this.videoUrl = videoUrl;
            this.description = description;
            this.hashtags = hashtags;
        }
    }
    
    public static class TikTokStats {
        public int views;
        public int likes;
        public int comments;
        public int shares;
        
        public TikTokStats(int views, int likes, int comments, int shares) {
            this.views = views;
            this.likes = likes;
            this.comments = comments;
            this.shares = shares;
        }
    }
}

