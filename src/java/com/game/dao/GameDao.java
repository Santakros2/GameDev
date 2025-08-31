
package com.game.dao;

import com.game.model.Game;
import com.game.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;

public class GameDao {
    
    
    
    public boolean insertGame(Game game){
         DBConnection db = new DBConnection();
         Connection con = db.connection();
        String qry = "insert into game(id, name, des, price, catId, imageurl) values(?,?,?,?,?,?);";
        try{
        PreparedStatement stmt = con.prepareStatement(qry);
        stmt.setInt(1, game.getId());
        stmt.setString(2, game.getName());
        stmt.setString(3, game.getDescription());
        stmt.setDouble(4, game.getPrice());
        stmt.setInt(5, game.getCategoryId());
        stmt.setString(6, game.getImageUrl());
        
        int res = stmt.executeUpdate();
         stmt.close();
      con.close();
      return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
        
    } 
    
    public boolean insertAdminGame(Game game){
         DBConnection db = new DBConnection();
         Connection con = db.connection();
        String qry = "insert into game( name, des, price, catId, imageurl) values(?,?,?,?,?);";
        try{
        PreparedStatement stmt = con.prepareStatement(qry);
        
        stmt.setString(1, game.getName());
        stmt.setString(2, game.getDescription());
        stmt.setDouble(3, game.getPrice());
        stmt.setInt(4, game.getCategoryId());
        stmt.setString(5, game.getImageUrl());
        
        int res = stmt.executeUpdate();
         stmt.close();
      con.close();
      return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
        
    } 
    
    public ArrayList<Game> getAllGames() throws SQLException{
        DBConnection db = new DBConnection();
         Connection con = db.connection();
       
        ArrayList<Game> games = new ArrayList<>();
        try{
        String qry = "select * from game;";
        
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(qry);;
        while(rs.next()){
            int id = (int)rs.getInt("id");
            String desc = (String)rs.getString("des");
            String name = (String)rs.getString("name");
            int catId = (int)rs.getInt("catId");
            double price = (double)rs.getInt("price");
            String imageurl = (String)rs.getString("imageurl");
            games.add(new Game(id, name, desc, price, catId, imageurl));
        }
        
        
        }catch(Exception e){
            e.printStackTrace();
            return games;
        }finally{
//            if (stmt != null) stmt.close();
            if (con !=null) con.close();
        }
        return games;
    }
    
    public ArrayList<Game> getGamesByCatId(int catId) throws SQLException{
        DBConnection db = new DBConnection();
         Connection con = db.connection();
        
        ArrayList<Game> games = new ArrayList<>();
//        Game game = new Game();
         PreparedStatement stmt = null;
         ResultSet rs = null;
        
        try{
        String qry = "select * from game where catId =?;";   
        stmt = con.prepareStatement(qry);
        stmt.setInt(1, catId);
         rs = stmt.executeQuery();
        while(rs.next()){
            Game game = new Game();
            game.setId((int)rs.getInt("id"));
            game.setDescription((String)rs.getString("des"));
            game.setName((String)rs.getString("name"));
            game.setCategoryId((int)rs.getInt("catId"));
            game.setPrice((int)rs.getInt("price"));
            game.setImageUrl((String)rs.getString("imageurl"));
            games.add(game);
        }
        
        
        }catch(Exception e){
            e.printStackTrace();
            return games;
        }finally{
            if (stmt != null) stmt.close();
            if (con !=null) con.close();
        }
        return games;
    }
    
    public Game getGameById(int id) throws SQLException{
        DBConnection db = new DBConnection();
         Connection con = db.connection();
        
        Game game = new Game();
         PreparedStatement stmt = null;
         ResultSet rs = null;
        
        try{
        String qry = "select * from game where id =? ;";
        stmt = con.prepareStatement(qry);
        stmt.setInt(1, id);
         rs = stmt.executeQuery();
        if (rs.next()){
            game.setId((int)rs.getInt("id"));
            game.setDescription((String)rs.getString("des"));
            game.setName((String)rs.getString("name"));
            game.setCategoryId((int)rs.getInt("catId"));
            game.setPrice((int)rs.getInt("price"));
            game.setImageUrl((String)rs.getString("imageurl"));
            return game;
        }
        
        
        }catch(Exception e){
            e.printStackTrace();
            return game;
        }finally{
            if (stmt != null) stmt.close();
            if (con !=null) con.close();
        }
        return game;
    }
    
    
     public ArrayList<Game> getFilteredGames(String categoryId, String sortBy) {
        ArrayList<Game> gameList = new ArrayList<>();
        String sql = "SELECT * FROM game WHERE 1=1"; 
        
        if (categoryId != null && !categoryId.isEmpty()) {
            sql += " AND catId = ?";
        }
        
        if (sortBy != null) {
            switch (sortBy) {
                case "price_asc":
                    sql += " ORDER BY price ASC";
                    break;
                case "price_desc":
                    sql += " ORDER BY price DESC";
                    break;
                case "nun" :
                    break;
            }
        }
        DBConnection db = new DBConnection();
         Connection con = db.connection();
        
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            int paramIndex = 1;
            if (categoryId != null && !categoryId.isEmpty()) {
                stmt.setInt(paramIndex++, Integer.parseInt(categoryId));
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Game game = new Game(
                    rs.getInt("id"), rs.getString("name"), rs.getString("des"), 
                    rs.getDouble("price"), rs.getInt("catId"),
                    rs.getString("imageurl")
                );
                gameList.add(game);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gameList;
    }
     
     public boolean deleteGame(int id){
          DBConnection db = new DBConnection();
         Connection con = db.connection();
         try{
             String qry= "delete from game where id =?;";
             PreparedStatement stmt = con.prepareStatement(qry);
             stmt.setInt(1, id);
             stmt.executeUpdate();
             stmt.close();
             return true;
         }catch(Exception e){
             e.printStackTrace();
             return false;
         }
         
     }

//    
//    public static void main(String args[]) throws SQLException{
//        GameDao dao = new GameDao();
//        dao.deleteGame(11);
//        
//            System.out.println("this is ");
//        
//    }
}
