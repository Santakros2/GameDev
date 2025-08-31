
package com.game.model;

public class Review {

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getGameId() {
        return gameId;
    }

    public void setGameId(int gameId) {
        this.gameId = gameId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
    private int id;
    private int gameId;
    private int userId;
    private String reviewText;
    private int rating; // 1-5 stars
    
     public Review() {}

    public Review(int id, int gameId, int userId, String reviewText, int rating) {
        this.id = id;
        this.gameId = gameId;
        this.userId = userId;
        this.reviewText = reviewText;
        this.rating = rating;
    }
}
