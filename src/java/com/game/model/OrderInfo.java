
package com.game.model;


public class OrderInfo {
    private int id;
    private int userId;
    private String orderId;
    private String payId;
    private double totalCost;
    
    public OrderInfo(int userId, String orderId, String payId, double totalCost){
        this.userId = userId;
        this.orderId = orderId;
        this.payId = payId;
        this.totalCost = totalCost;
    }
    
    public OrderInfo(){
        super();
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

     public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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
