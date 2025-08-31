
package com.game.model;


public class User {

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

   
    public String getUsername() {
        return username;
    }  
    public void setUsername(String username) {
        this.username = username;
    } 
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    } 
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPass() {
        return pass;
    }
    public void setPass(String pass) {
        this.pass = pass;
    }
    public boolean getRole(){
        return role;
    }
    public void setRole(boolean role){
        this.role = role;
    }
    
    private int id ;
    private String username;
    private String name;
    private String email;
    private String pass;
    private boolean role;
    
    public User(String username, String name, String email, String pass){
        this.username = username;
        this.name = name;
        this.email = email;
        this.pass = pass;
        this.role = false;
    }
    
    public User(int id, String username, String name, String email, String pass){
        this.id = id;
        this.username = username;
        this.name = name;
        this.email = email;
        this.pass = pass;
        this.role = false;
    }
     public User(int id, String username, String name, String email, String pass, boolean role){
        this.id = id;
        this.username = username;
        this.name = name;
        this.email = email;
        this.pass = pass;
        this.role = role;
    }
     public User( String username, String name, String email, String pass, boolean role){
        
        this.username = username;
        this.name = name;
        this.email = email;
        this.pass = pass;
        this.role = role;
    }
    public User(){
        this.username =null;
        this.name =null;
        this.email =null;
        this.pass =null;
        this.role = false;
    }
    public User(User user){
        this.id = user.id;
        this.username =user.getUsername();
        this.name =user.getName();
        this.email =user.getEmail();
        this.pass =user.getPass();
        this.role =user.role;
    }

    public void getInt() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
