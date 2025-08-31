
package com.game.model;

public class Cart {
    private int id;
    private int userId;
    private int gameId;
    private int quantity;

    public Cart() {}

    public Cart(int id, int userId, int gameId, int quantity) {
        this.id = id;
        this.userId = userId;
        this.gameId = gameId;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
