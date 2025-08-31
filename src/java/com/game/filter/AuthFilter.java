package com.game.filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

// Apply this filter to all requests
@WebFilter("/*") 
public class AuthFilter implements Filter {

    // This method runs before the request reaches the servlet
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        // Convert ServletRequest to HttpServletRequest and ServletResponse to HttpServletResponse
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        
        String requestURI = req.getRequestURI();
        if (requestURI.endsWith("/login")) {
            chain.doFilter(request, response);
            return;  // Skip the filter processing if already at login page
        }
        
        // Get the user session (null if no session exists)
        HttpSession session = req.getSession(false);
        
        // Get the requested URL path
        String path = req.getRequestURI();

        // Allow access to login and registration pages without authentication
        if (path.endsWith("login.jsp")|| path.endsWith("index.jsp") || path.endsWith("homepage.jsp") || path.endsWith("LoginServlet") || path.endsWith("RegisterServlet") || path.endsWith("register.jsp") || path.endsWith("SendOTPSevlet")||path.endsWith("VerifyOTPServlet")||path.endsWith("verifyOtp.jsp")||path.endsWith("error.jsp")) {
            chain.doFilter(request, response); // Let the request continue
            return;
        }

        // Check if user is logged in (session must exist and contain a valid user)
        if (session == null || session.getAttribute("activeUser") == null) {
            // Return an Unauthorized JSON response
         
            res.sendRedirect("login.jsp");
            return; // Stop further processing
        }
        
        // User is authenticated → Allow request to continue to the servlet
        chain.doFilter(request, response);
    }

    public void init(FilterConfig fConfig) throws ServletException {} // Called when filter is initialized
    public void destroy() {} // Called when filter is destroyed
}
