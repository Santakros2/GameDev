
package com.game.model;

public class Category {

    public int getCatGame() {
        return catGame;
    }

    public void setCatGame(int catGame) {
        this.catGame = catGame;
    }

    private int id;
    private String name;
    private int catGame;
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
}
