
package com.game.controller;

import com.game.dao.ReviewDao;
import com.game.model.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class RatingServlet extends HttpServlet {


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet RatingServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet RatingServlet at " + request.getContextPath() + "</h1>");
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
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("activeUser");
        ReviewDao rdao = new ReviewDao();
        if (request.getParameter("gameId") == null && request.getParameter("rating") == null && request.getParameter("review") == null ){
            return;
        }
        if (request.getParameter("rating") == null){
            if (request.getParameter("gameId") != null && request.getParameter("review") != null){
                int gameId = Integer.parseInt(request.getParameter("gameId"));
                int userId = user.getId();
                String review = request.getParameter("review");
                try {
                    rdao.insertReview(gameId, userId, review);
                } catch (SQLException ex) {
                    Logger.getLogger(RatingServlet.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }else{
                int gameId = Integer.parseInt(request.getParameter("gameId"));
                int userId = user.getId();
                String review = request.getParameter("review");
                int rating = Integer.parseInt(request.getParameter("rating"));
                try {
                    rdao.insertReviewWithRating(gameId, userId, review, rating);
                } catch (SQLException ex) {
                    Logger.getLogger(RatingServlet.class.getName()).log(Level.SEVERE, null, ex);
                }
        }
        
        response.sendRedirect("GameDetailServlet?gameId=" +request.getParameter("gameId"));
    }


    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
