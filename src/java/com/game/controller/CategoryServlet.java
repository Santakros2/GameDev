
package com.game.controller;

import com.game.dao.CategoryDao;
import com.game.dao.GameDao;
import com.game.model.Category;
import com.game.model.Game;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class CategoryServlet extends HttpServlet {


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CategoryServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CategoryServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        CategoryDao dao = new CategoryDao();
        GameDao gdao = new GameDao();
        List<Category> category = new ArrayList<>();
        try {
            category = dao.getAllCategories();
            request.setAttribute("category", category);
        } catch (SQLException ex) {
            Logger.getLogger(CategoryServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        ArrayList<ArrayList<Game>> gameCat = new ArrayList<>();
        for(Category cat: category){
             int catId =  cat.getId();
            try {
                ArrayList<Game> games = gdao.getGamesByCatId(catId);
                int i =0;
//                if (games.size() == 0) {
//                    for(Category item: category){
//                       if(item.getId() == catId){
//                           category.remove(i);
//                       }
//                       i++;
//                    }
//                }
                gameCat.add(games);
            } catch (SQLException ex) {
                Logger.getLogger(CategoryServlet.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
        
        request.setAttribute("gameCat", gameCat);
//        request.setAttribute("category", category);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("categories.jsp");
        
        dispatcher.forward(request, response);
    }

  
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

   
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
