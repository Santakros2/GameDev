package com.game.model;

import java.io.Serializable;

public class CartItem implements Serializable {

    private int id;
    private int gameId;
    private int userId;
    private String gameName;
    private double gamePrice;
    private int quantity;
    private double total;
    private String imageurl;

    // Constructor
    public CartItem(int gameId, String gameName, double gamePrice, int userId, int quantity, double total, String imageurl) {
        this.gameId = gameId;
        this.userId = userId;
        this.quantity = quantity;
        this.gameName = gameName;
        this.gamePrice = gamePrice;
        this.total = total;
        this.imageurl = imageurl;
    }
    
    public CartItem(){
        super();
    }

    // Getters and Setters
    public int getGameId() {
        return gameId;
    }

    public void setGameId(int gameId) {
        this.gameId = gameId;
    }
    
    public int getUserId(){
        return userId;
    }

    public void setUserId(int userId){
        this.userId = userId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Helper method to update quantity
    public void addQuantity(int qty) {
        this.quantity += qty;
    }
    
    
    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public double getGamePrice() {
        return gamePrice;
    }
    

    public void setGamePrice(double gamePrice) {
        this.gamePrice = gamePrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
    
     public String getImageurl() {
        return imageurl;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }
    
}