package com.game.util;


import java.sql.*;

public class DBConnection {
    
    public static Connection connection(){
         Connection con = null;
        String url = "jdbc:mysql://localhost:3306/gamedb";
        String user = "root";
        String pass = "Admin@1234";
        
        try{
            if (con == null){
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("connected successfully");
            return con;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return con;
    }
    
    
    
    
            
}
