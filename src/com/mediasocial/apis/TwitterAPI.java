package com.mediasocial.apis;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TwitterAPI {
    private String apiKey;
    private String apiSecret;
    private boolean authenticated;
    private Map<String, TweetData> tweets;
    
    public TwitterAPI(String apiKey, String apiSecret) {
        this.apiKey = apiKey;
        this.apiSecret = apiSecret;
        this.tweets = new HashMap<>();
        authenticate();
    }
    
    private void authenticate() {
        this.authenticated = (apiKey != null && apiSecret != null);
        if (authenticated) {
            System.out.println("[Twitter] Autenticacao bem-sucedida");
        }
    }
    
    public String postTweet(String text, String mediaUrl) {
        if (!authenticated) {
            throw new RuntimeException("Nao autenticado no Twitter");
        }
        
        String tweetId = "tw_" + UUID.randomUUID().toString().substring(0, 8);
        TweetData tweet = new TweetData(tweetId, text, mediaUrl);
        tweets.put(tweetId, tweet);
        
        System.out.println("[Twitter] Tweet postado com ID: " + tweetId);
        return tweetId;
    }
    
    public TweetStats getTweetStats(String tweetId) {
        TweetData tweet = tweets.get(tweetId);
        if (tweet == null) {
            throw new RuntimeException("Tweet nao encontrado: " + tweetId);
        }
        
        return new TweetStats(
            (int)(Math.random() * 1000),  // retweets
            (int)(Math.random() * 5000),  // likes
            (int)(Math.random() * 100)    // replies
        );
    }
    
    public boolean deleteTweet(String tweetId) {
        return tweets.remove(tweetId) != null;
    }
    
    public boolean isAuthenticated() {
        return authenticated;
    }
    
    public static class TweetData {
        public String id;
        public String text;
        public String mediaUrl;
        
        public TweetData(String id, String text, String mediaUrl) {
            this.id = id;
            this.text = text;
            this.mediaUrl = mediaUrl;
        }
    }
    
    public static class TweetStats {
        public int retweets;
        public int likes;
        public int replies;
        
        public TweetStats(int retweets, int likes, int replies) {
            this.retweets = retweets;
            this.likes = likes;
            this.replies = replies;
        }
    }
}

