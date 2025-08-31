
package com.game.dao;

import com.game.model.Order;
import com.game.model.OrderInfo;
import com.game.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class OrderDao {
    
    public boolean addOrder(int userId, int gameId, double total, String orderId, int quantity){
        DBConnection db = new DBConnection();
        Connection con =  db.connection();
        
        try{
            String qry = "insert into orders(userId, gameId, total, orderId, quantity) values(?,?,?,?,?);";
            
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setInt(1, userId);
            stmt.setInt(2, gameId);
            stmt.setDouble(3, total);
            stmt.setString(4, orderId);
            stmt.setInt(5, quantity);
            stmt.executeUpdate();
//            stmt.close();
            
            
            //for second table
            qry = "insert into orderinfo(userId, orderId) values(?,?);";
            stmt = con.prepareStatement(qry);
            stmt.setInt(1, userId);
            stmt.setString(2, orderId);
            stmt.executeUpdate();
            stmt.close();
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
        
    }
    
    public boolean addPayId(String payId, String orderId){
         DBConnection db = new DBConnection();
        Connection con =  db.connection();
        
        try{
            String qry = "update orders set payId = ? where orderId =?;";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setString(1, payId);
            stmt.setString(2, orderId);
            stmt.executeUpdate();
//            stmt.close();

            qry = "update orderinfo set payId = ? where orderId =?;";
            stmt = con.prepareStatement(qry);
            stmt.setString(1, payId);
            stmt.setString(2, orderId);
            stmt.executeUpdate();
            stmt.close();
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Order> getOrder(int userId , String orderId){
        DBConnection db = new DBConnection();
        Connection con =  db.connection();
        List<Order> orders = new ArrayList<>();
        try{
            String qry = "select * from orders where userId =? and orderId =? and payId is not null;";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setInt(1, userId);
            stmt.setString(2, orderId);
            ResultSet rs =stmt.executeQuery();
            while(rs.next()){
                Order order = new Order();
                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("userId"));
                order.setGameId(rs.getInt("gameId"));
                order.setTotalPrice(rs.getDouble("total"));
                order.setOrderId(rs.getString("orderId"));
                order.setQuantity(rs.getInt("quantity"));
                orders.add(order);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return orders;
    }
    
    public boolean addOrderInfo(int userId, String orderId, double totalCost){
        DBConnection db = new DBConnection();
        Connection con =  db.connection();
        
        try{
            
            //for second table
            String qry = "insert into orderinfo(userId, orderId, totalcost) values(?,?,?);";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setInt(1, userId);
            stmt.setString(2, orderId);
            stmt.setDouble(3, totalCost);
            stmt.executeUpdate();
            stmt.close();
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
        
    }
    
    public boolean addPayIdInfo(String payId, String orderId){
         DBConnection db = new DBConnection();
        Connection con =  db.connection();
        
        try{
            String qry = "update orderinfo set payId = ? where orderId =?;";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setString(1, payId);
            stmt.setString(2, orderId);
            stmt.executeUpdate();
            stmt.close();
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    
    public List<OrderInfo> getOrderInfo(int userId){
        DBConnection db = new DBConnection();
        Connection con =  db.connection();
        List<OrderInfo> orders = new ArrayList<>();
        try{
            String qry = "select * from orderinfo where userId =? and payId is not null;";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setInt(1, userId);
            ResultSet rs =stmt.executeQuery();
            while(rs.next()){
                OrderInfo order = new OrderInfo();
                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("userId"));
                order.setOrderId(rs.getString("orderId"));
                order.setTotalCost(rs.getDouble("totalcost"));
                orders.add(order);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return orders;
    }
    
    public static void main(String args[]){
//        OrderDao dao = new OrderDao();
////        dao.addOrder(8, 1, 2000.00, "sifuihojdw");
////        dao.addPayId("jisfijwij", "sifuihojdw");
//        List<Order> orders = dao.getOrder(8);
//        for (Order order: orders){
//            System.out.println("Done."+order.getTotalPrice());
//        }
//        
    }
}
