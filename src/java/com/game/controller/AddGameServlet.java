
package com.game.controller;

import com.game.dao.GameDao;
import com.game.model.Game;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.file.Paths;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class AddGameServlet extends HttpServlet {


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet AddGameServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AddGameServlet at " + request.getContextPath() + "</h1>");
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
        
        String gameName = request.getParameter("gameName");
        int category = Integer.parseInt(request.getParameter("category"));
        String desc = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));
        
        String imageUrl = "";
        
         // Get the upload directory path
        Part filePart = request.getPart("image");  // Get file from the form
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString(); // Extract file name
        
        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdir();  // Create directory if not exists

        String filePath = uploadPath + File.separator + fileName;  // Full path to save file
        try (InputStream input = filePart.getInputStream();
             FileOutputStream output = new FileOutputStream(filePath)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }
        }
        
         // Store the relative path in the database (e.g., "/uploads/game123.jpg")
        imageUrl = "uploads/" + fileName;
        
        Game game = new Game(gameName, desc, price, category, imageUrl);
        GameDao gdao = new GameDao();
        boolean done = gdao.insertAdminGame(game);
        
        if (done ){ 
            request.getSession().setAttribute("successMessage", "Game added successfully!");
            response.sendRedirect("addnewgame.jsp");
        }
        else {
            request.getSession().setAttribute("errorMessage", "Failed to add game.");
            response.sendRedirect("addnewgame.jsp");
        }
    }

 
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
