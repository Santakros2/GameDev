
package com.game.dao;

import com.game.model.CartItem;

import com.game.util.DBConnection;
import java.sql.*;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;


public class CartDao {
    DBConnection db = new DBConnection();
    Connection con = db.connection();
    
    
    public int insertCart(ArrayList<CartItem> items) throws SQLException{
        
        int res =0;
        for(CartItem item: items){
            String qry = "insert into carts(game_id, user_id, gprice, quantity) values(?,?,?,?);";
            
                PreparedStatement stmt = con.prepareStatement(qry);
              try{  
                stmt.setInt(1, item.getUserId());
                stmt.setInt(2, item.getGameId());
                stmt.setDouble(3, item.getGamePrice());
                stmt.setInt(4, item.getQuantity());


               res = stmt.executeUpdate();


                
            }catch(Exception e){
                e.printStackTrace();
                return res;
            }
        }
        
        return res;
    } 
    
    public int insertOneCart(CartItem item) throws SQLException{
        
        int res =0;
        
            String qry = "insert into carts( user_id, game_id, gname, gprice, quantity) values(?,?,?,?,?);";
            
                PreparedStatement stmt = con.prepareStatement(qry);
            try{    
                stmt.setInt(1, item.getUserId());
                stmt.setInt(2, item.getGameId());
                stmt.setString(3, item.getGameName());
                stmt.setDouble(4, item.getGamePrice());
                stmt.setInt(5, item.getQuantity());


               res = stmt.executeUpdate();


                
            }catch(Exception e){
                e.printStackTrace();
                return res;
            }finally{
            if (stmt != null) stmt.close();
            if (con !=null) con.close();
        }
        
        
        return res;
    } 
    
    public List<CartItem> getCartById(int id) throws SQLException{
        
        List<CartItem> cartItems = new ArrayList<>();
        
        
            String qry = "select * from carts where user_id =?";
            
                PreparedStatement stmt = con.prepareStatement(qry);
            try{    
                stmt.setInt(1, id);
               ResultSet rs = stmt.executeQuery();
               while (rs.next()) {
                CartItem item = new CartItem();
                item.setId(rs.getInt("id"));
                item.setUserId(rs.getInt("userid"));
                item.setGameId(rs.getInt("gameid"));
                item.setQuantity(rs.getInt("quantity"));
                item.setGameName(rs.getString("gname"));
                item.setGamePrice(rs.getDouble("gprice"));
                cartItems.add(item);
            }


                
            }catch(Exception e){
                e.printStackTrace();
                return cartItems;
            }finally{
            if (stmt != null) stmt.close();
            if (con !=null) con.close();
        }
        
        
        return cartItems;
    } 
    
    public CartItem getOneCartById(int id) throws SQLException{
        
        CartItem item = new CartItem();
        
        
            String qry = "select * from carts where user_id =?";
            
                PreparedStatement stmt = con.prepareStatement(qry);
            try{    
                stmt.setInt(1, id);
               ResultSet rs = stmt.executeQuery();
               if (rs.next()) {
               
                item.setId(rs.getInt("id"));
                item.setUserId(rs.getInt("userid"));
                item.setGameId(rs.getInt("gameid"));
                item.setQuantity(rs.getInt("quantity"));
                item.setGameName(rs.getString("gname"));
                item.setGamePrice(rs.getDouble("gprice"));
               
            }
      
            }catch(Exception e){
                e.printStackTrace();
                return item;
            }finally{
            if (stmt != null) stmt.close();
            if (con !=null) con.close();
        }
        
        
        return item;
    } 
    
    
    public void updateCart(int userId, int gameId, int quantity) throws SQLException{
        
//        CartItem item = new CartItem();
        
        
            String qry = "update carts set quantity = ? where game_id = ? and user_id = ?;";
            
                PreparedStatement stmt = con.prepareStatement(qry);
            try{    
                stmt.setInt(1, quantity);
                stmt.setInt(2, gameId);
                stmt.setInt(3, userId);
                
                stmt.executeUpdate();
               
            }catch(Exception e){
                e.printStackTrace();
            }finally{
            if (stmt != null) stmt.close();
            if (con !=null) con.close();
        }
    } 
    
    
    
     
     public void addToCart(int userId, int gameId, int quantity) throws Exception {
        String checkQuery = "SELECT quantity FROM carts WHERE user_id = ? AND game_id = ?";
        PreparedStatement checkStmt = con.prepareStatement(checkQuery);
        checkStmt.setInt(1, userId);
        checkStmt.setInt(2, gameId);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
            int existingQuantity = rs.getInt("quantity");
            int newQuantity = existingQuantity + quantity;

           
            String updateQuery = "UPDATE carts SET quantity = ? WHERE user_id = ? AND game_id = ?";
            PreparedStatement updateStmt = con.prepareStatement(updateQuery);
            updateStmt.setInt(1, newQuantity);
            updateStmt.setInt(2, userId);
            updateStmt.setInt(3, gameId);
            updateStmt.executeUpdate();
        } else {
            
            String insertQuery = "INSERT INTO carts (game_id, user_id, quantity) VALUES (?, ?, ?)";
            PreparedStatement insertStmt = con.prepareStatement(insertQuery);
            insertStmt.setInt(2, userId);
            insertStmt.setInt(1, gameId);
            insertStmt.setInt(3, quantity);
            insertStmt.executeUpdate();
        }
    }

    
    public ResultSet getCartItems(int userId) throws Exception {
        String query = "SELECT g.name, g.imageurl ,g.price,c.game_id, c.quantity, (g.price * c.quantity) AS total_price FROM carts c JOIN game g ON c.game_id = g.id WHERE c.user_id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, userId);
        
        return stmt.executeQuery();
        
    }

 
    public void removeFromCart(int userId, int gameId) throws Exception {
        String query = "DELETE FROM carts WHERE user_id = ? AND game_id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, userId);
        stmt.setInt(2, gameId);
        stmt.executeUpdate();
    }

    
    public void clearCart(int userId) throws Exception {
        String query = "DELETE FROM carts WHERE user_id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, userId);
        stmt.executeUpdate();
        
    }
    
//    public static void main (String args[]) throws Exception{
//        CartDao dao = new CartDao();
//        dao.removeFromCart(8, 8);
//    }
}
