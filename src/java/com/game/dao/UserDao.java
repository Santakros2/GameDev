
package com.game.dao;

import com.game.model.User;
import com.game.util.DBConnection;
import java.sql.*;



public class UserDao {
    
    
    
    public boolean insertUserData(String username, String name, String email, String pass){
        
        DBConnection db = new DBConnection();
        Connection con = db.connection();

        String qry = "insert into users(username, name, email, password) values(?,?,?,?)";
        PreparedStatement stmt = null;
        try{
        stmt = con.prepareStatement(qry);
        stmt.setString(1, username);
        stmt.setString(2, name);
        stmt.setString(3, email);
        stmt.setString(4, pass);
        stmt.executeUpdate();
        stmt.close();
        con.close();
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }finally{ try {
//                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
    }
        return true;
    }
    
    public User getUserByEmail(String email, String pass,boolean role){
        
        DBConnection db = new DBConnection();
        Connection con = db.connection();
        String qry = "";
       if (role){
           qry = "select * from admin where email = ? and password = ?;";
       }else{
           qry = "select * from users where email = ? and password = ?;";
       }
        
        PreparedStatement stmt = null;
           
        try{
            stmt = con.prepareStatement(qry);
            stmt.setString(1, email);
            stmt.setString(2, pass);
//            System.out.println(pass);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
//                rs.getString("name");
                User user = new User(rs.getInt("uid"),rs.getString("username"), rs.getString("name"),rs.getString("email"),rs.getString("password"),role);
                System.out.println("User name is "+user.getName());
                return user;
                
            }
            stmt.close();
            con.close();
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }finally{
            try {
//                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        return null;
    }
    
    public String getUserName(int userId){
         DBConnection db = new DBConnection();
        Connection con = db.connection();
        String userName = "User";
        try{
            String qry = "select name from users where uid = ?;";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setInt(1, userId);
            ResultSet rs= stmt.executeQuery();
            if (rs.next()){
                userName = rs.getString("name");
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return userName;
    }
    
//    public boolean deleteUserBy
}
