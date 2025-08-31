
package com.game.controller;

import com.game.model.User;
import com.game.service.SendService;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;
import java.util.Random;
import javax.mail.*;
import javax.mail.internet.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class SendOTPServlet extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet SendOTPServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet SendOTPServlet at " + request.getContextPath() + "</h1>");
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
        //HTTP session 
       HttpSession session = request.getSession();
        
       Random ran = new Random();
       int otp = 100000 + ran.nextInt(900000);
       
       User user = (User) session.getAttribute("user");
       session.setAttribute("otp", otp);
       
       SendService service = new SendService();
       String email = user.getEmail();
       System.out.println("I am sending email");
       boolean sent = service.sendEmail(email, otp);
       if (sent) response.sendRedirect("verifyOtp.jsp");
       else response.getWriter().write("Failed to send OTP.");
       
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
