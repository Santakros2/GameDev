package com.game.controller;

import com.game.dao.OrderDao;
import com.game.model.CartItem;
import com.game.model.User;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Order;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.json.JSONObject;


public class CreateOrderServlet extends HttpServlet {
    
    private static final String KEY_ID = "rzp_test_WvCItjOOd0lblh";
    private static final String KEY_SECRET = "2IBHjh9iyTGaZ8RYbYahEbrN";
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CreateOrderServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CreateOrderServlet at " + request.getContextPath() + "</h1>");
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
        double amount = Double.parseDouble(request.getParameter("total")) *100;
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String number = request.getParameter("number");
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("activeUser");
        ArrayList<CartItem> cart = (ArrayList<CartItem>) session.getAttribute("order");
        String currency = "INR";
        
        try {
            // Initialize Razorpay client
            RazorpayClient razorpay = new RazorpayClient(KEY_ID, KEY_SECRET);
            
//            Create order
            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", amount); // Amount in paise
            orderRequest.put("currency", currency);
            orderRequest.put("receipt", "order_receipt_" + System.currentTimeMillis());
            
//            save order id
            Order order = razorpay.orders.create(orderRequest);
            String orderId = order.get("id").toString();
             OrderDao dao = new OrderDao();
             int userId = user.getId();
             dao.addOrderInfo(userId, orderId, amount);
             for(CartItem item: cart){
                 dao.addOrder(userId, item.getGameId(), amount, orderId, item.getQuantity());
             }
             
            
            String order_info = order.toString();
            System.out.println("your order id is "+ orderId);
            
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            JSONObject jsonResponse = new JSONObject();
            jsonResponse.put("order", order_info);
            out.print(jsonResponse.toString());  // Send the order ID as JSON
            out.flush();
        } catch (RazorpayException ex) {
            Logger.getLogger(CreateOrderServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
