
package com.game.controller;

import com.game.dao.CartDao;
import com.game.model.CartItem;
import com.game.model.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class CartServlet extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CartServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CartServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      HttpSession session = request.getSession();
      
      
      
        User user = (session != null) ? (User) session.getAttribute("activeUser") : null;
    
        CartDao cartDao = new CartDao();
        ArrayList<CartItem> items = new ArrayList<>();
        try{
             ResultSet cartItems = cartDao.getCartItems(user.getId());
             while (cartItems.next()){
                int  gameId = cartItems.getInt("game_id");
                String gameName = cartItems.getString("name");
                double price = cartItems.getDouble("price");
                String imageurl= cartItems.getString("imageurl");
                int quantity = cartItems.getInt("quantity");
                double total = cartItems.getDouble("total_price");
                int userId = user.getId();
                 CartItem item = new CartItem(gameId, gameName, price, userId, quantity, total, imageurl);
                items.add(item);
            }
            session.setAttribute("items", items);

        }catch(Exception e){
            e.printStackTrace();
        }
     response.sendRedirect("cart.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }


    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
