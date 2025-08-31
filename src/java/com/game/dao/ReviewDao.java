
package com.game.dao;

import com.game.model.Review;
import com.game.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;


public class ReviewDao {
    
    
    public void insertReview(int gameId, int userId, String review) throws SQLException{
        DBConnection db = new DBConnection();
        Connection con = db.connection();
        try{
            String qry = "insert into review(gameId, userId, review) values (?,?,?);";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setInt(1, gameId);
            stmt.setInt(2, userId);
            stmt.setString(3, review);
            stmt.executeUpdate();
            stmt.close();
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            if (con != null){
                con.close();
            }
            
        }
    }
    
    public void insertReviewWithRating(int gameId, int userId, String review, int rating) throws SQLException{
        DBConnection db = new DBConnection();
        Connection con = db.connection();
        try{
            String qry = "insert into review(gameId, userId, review, rating) values (?,?,?, ?);";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setInt(1, gameId);
            stmt.setInt(2, userId);
            stmt.setString(3, review);
            stmt.setInt(4, rating);
            stmt.executeUpdate();
            stmt.close();
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            if (con != null){
                con.close();
            }
            
        }
    }
    
    public Review getReview(int gameId) throws SQLException{
        Review review = new Review();
        
        DBConnection db = new DBConnection();
        Connection con = db.connection();
        
        try{
            String qry = "select * from review where gameId = ?;";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setInt(1, gameId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()){
                review.setId(rs.getInt("id"));
                review.setGameId(rs.getInt("gameId"));
                review.setUserId(rs.getInt("userId"));
                review.setReviewText(rs.getString("review"));
                review.setRating(rs.getInt("rating"));
            }
            stmt.close();
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            if (con != null){
                con.close();
            }
        }
        
        return review;
    }
    
    public ArrayList<Review> getAllReview(int gameId) throws SQLException{
        DBConnection db = new DBConnection();
        Connection con = db.connection();
        ArrayList<Review> reviews = new ArrayList<>();
        try{
            String qry = "select * from review where gameId = ?;";
            PreparedStatement stmt = con.prepareStatement(qry);
            stmt.setInt(1, gameId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                Review review = new Review();
                review.setId(rs.getInt("id"));
                review.setGameId(rs.getInt("gameId"));
                review.setUserId(rs.getInt("userId"));
                review.setReviewText(rs.getString("review"));
                review.setRating(rs.getInt("rating"));
                reviews.add(review);
            }
            stmt.close();
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            if (con != null){
                con.close();
            }
        }
        return reviews;
    }
    
    public static void main(String args[]) throws SQLException{
        ReviewDao dao = new ReviewDao();
//        dao.insertReview(1, 8, "Wow amazing Game");
//          dao.insertReviewWithRating(2, 8, "Perfect game for me", 5);
          ArrayList<Review> reviews = dao.getAllReview(2);
          for(Review review: reviews){
            System.out.println("game review:" +review.getReviewText()+"\nRating is : "+review.getRating());
          }
    }
}
