package com.game.controller;

import com.game.dao.CartDao;
import com.game.dao.GameDao;
import com.game.model.CartItem;
import com.game.model.Game;
import com.game.model.User;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class AddToCartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
////        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        User user = (User) session.getAttribute("activeUser");
////        if (cart == null) {
////            cart = new ArrayList<>();
////            session.setAttribute("cart", cart);
////        }
////        int gameId = Integer.parseInt(request.getParameter("gameId"));
//        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
       
      
        
        int gameId = Integer.parseInt(request.getParameter("gameId"));
        int quantity = Integer.parseInt(request.getParameter("count"));

        System.out.println("Button for Game ID: " + gameId + " clicked " + quantity + " times");
        
        response.getWriter().write("Received gameId: " + gameId + " with count: " + quantity);
        
        
        if (user == null) {
            response.getWriter().write("User not logged in");
            return;
        }
         if (quantity <= 0) {
            response.getWriter().write("Invalid quantity");
            return;
        }

        // Fetch game details
        GameDao gameDao = new GameDao();
        Game game;
        try {
            game = gameDao.getGameById(gameId);
            if (game == null) {
            response.getWriter().write("Game not found");
            return;
        }
        } catch (SQLException ex) {
            Logger.getLogger(AddToCartServlet.class.getName()).log(Level.SEVERE, null, ex);
        }

        
//        
//        
//        System.out.println("gameId   :    " +gameId +"\nQuanty      :      "+quantity);
//        session.setAttribute("activeUser", user);

            CartDao cdao = new CartDao();
            try {
                 cdao.addToCart(user.getId(), gameId, 1);
            } catch (SQLException ex) {
                Logger.getLogger(AddToCartServlet.class.getName()).log(Level.SEVERE, null, ex);
            } catch (Exception ex) {
                Logger.getLogger(AddToCartServlet.class.getName()).log(Level.SEVERE, null, ex);
            }
            System.out.println("items are adding to database");
//        
        
       
//        response.getWriter().write("Success");
    }
}
