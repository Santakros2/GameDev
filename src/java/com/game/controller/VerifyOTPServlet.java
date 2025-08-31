
package com.game.controller;

import com.game.dao.UserDao;
import com.game.model.User;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class VerifyOTPServlet extends HttpServlet {

   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet VerifyOTPServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet VerifyOTPServlet at " + request.getContextPath() + "</h1>");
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
        int enteredOtp = Integer.parseInt(request.getParameter("otp"));
        HttpSession session = request.getSession();
        int storedOtp = (int) session.getAttribute("otp");
        
        User user = (User) session.getAttribute("user");
        
        System.out.println("old Otp is " + storedOtp);
//        int verified = 0;
        if (user != null && enteredOtp == storedOtp) {
            UserDao userDao = new UserDao();      
//         db.connection();
         System.out.println("hello - " +session.getAttribute("opt"));
         boolean done = userDao.insertUserData(user.getUsername(), user.getName(), user.getEmail(), user.getPass());
         if (done) {
             session.setAttribute("verified", null);
             session.removeAttribute("otp");
             session.removeAttribute("user");
             response.sendRedirect("success.jsp");
             
         }
        } else {
            response.getWriter().write("Invalid OTP, please try again.");
        }
       
    }
    

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
