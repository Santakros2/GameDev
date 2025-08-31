
package com.game.controller;

import com.game.dao.GameDao;
import com.game.dao.ReviewDao;
import com.game.model.Game;
import com.game.model.Review;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class GameDetailServlet extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet GameDetailServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet GameDetailServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String gameid = request.getParameter("gameId");
        int gameId = 0;
        
        if (gameid == null || gameid.trim().isEmpty()) {
        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Game ID is missing or invalid");
        return;
    }
        if (gameid != null){
            gameId = Integer.parseInt(gameid);
        }
        System.out.println("game id is "+gameId);
        
        GameDao gdao = new GameDao();
        ReviewDao rdao = new ReviewDao();
        try {
            Game game = gdao.getGameById(gameId);
            ArrayList<Review> reviews = rdao.getAllReview(gameId);
            request.setAttribute("game", game);
            request.setAttribute("reviews", reviews);
        } catch (SQLException ex) {
            Logger.getLogger(GameDetailServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        RequestDispatcher dispatch = request.getRequestDispatcher("gamedetail.jsp");
        dispatch.forward(request, response);
        
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

   
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
