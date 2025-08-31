
package com.game.controller;

import com.game.dao.CartDao;
import com.game.model.CartItem;
import com.game.model.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class UpdateCartServlet extends HttpServlet {

  
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet UpdateCartServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet UpdateCartServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int gameId = Integer.parseInt(request.getParameter("gameId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
        HttpSession session = request.getSession();
        int userId = ((User)session.getAttribute("activeUser")).getId();
//        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        
        CartDao cdao = new CartDao();
        try {
            cdao.updateCart(userId, gameId, quantity);
        } catch (SQLException ex) {
            Logger.getLogger(UpdateCartServlet.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(UpdateCartServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        
//        try {
//            cart = cdao.getCartById(gameId);
//        } catch (SQLException ex) {
//            Logger.getLogger(UpdateCartServlet.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        session.setAttribute("cart", cart);
        response.sendRedirect("cartshop.jsp");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
