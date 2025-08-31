
package com.game.model;

import java.util.Date;

public class Order {

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
     private int id;
    private int userId;
    private int gameId;
    private double totalPrice;
    private String orderId;
    private String payId;
    private int quantity;
    
    public Order() {}

    public Order(int id, int userId, int gameId, Date orderDate, double totalPrice, String orderId, String payId, int quantity) {
        this.id = id;
        this.userId = userId;
        this.gameId = gameId;
        this.totalPrice = totalPrice;
        this.orderId = orderId;
        this.payId = payId;
        this.quantity = quantity;
    }
    
     public Order(int userId, int gameId, double totalPrice, String orderId, int quantity) {
        this.userId = userId;
        this.gameId = gameId;
        this.totalPrice = totalPrice;
        this.orderId = orderId;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getGameId() {
        return gameId;
    }

    public void setGameId(int gameId) {
        this.gameId = gameId;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
     public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getPayId() {
        return payId;
    }

    public void setPayId(String payId) {
        this.payId = payId;
    }
}
