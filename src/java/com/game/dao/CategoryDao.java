
package com.game.dao;

import com.game.model.Category;
import com.game.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDao {
    Connection con = null;
    PreparedStatement stmt = null;
    ResultSet rs = null;
    
    
    public Category getCategory(int categoryId) {
        Category category = new Category();
        String query = "SELECT * FROM category WHERE id = " + categoryId;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            DBConnection db = new DBConnection();
            con = db.connection();
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();
            if (rs.next()) {
                category.setId(rs.getInt(1));
                category.setName(rs.getString(2));
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // Call method to set category amount for category.
//        queryCategoryProductAmount(category);

        return category;
    }
    
     public List<Category> getAllCategories() throws SQLException {
        List<Category> list = new ArrayList<>();
        String query = "SELECT * FROM category";
        try {
            
//            DBConnection db = new DBConnection();
            con = DBConnection.connection();
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();
            while (rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt(1));
                category.setName(rs.getString(2));
                list.add(category);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            if (con!= null){
                stmt.close();
                con.close();
            }
        }
//        System.out.println("hello i am in categoryDaoGetallcat");

        // Call method to set category amount for category.
//        for (Category category : list) {
////            queryCategoryProductAmount(category);
//        }

        return list;
    }
     
      private void queryCategoryProductAmount(Category category) {
        int gameid = category.getId();
        String query = "SELECT COUNT(*) FROM product WHERE catId = " + gameid ;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = new DBConnection().connection();
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();
            if (rs.next()) {
                category.setCatGame(rs.getInt(1));
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Get category products amount catch: ");
            System.out.println(e.getMessage());
        }
    }
      
//      public static void main(String args[]) throws SQLException{
//          CategoryDao dao = new CategoryDao();
//          List<Category> list= dao.getAllCategories();
//          for(Category cat: list){
//              System.out.println(cat.getName());
//          }
//      }
}
