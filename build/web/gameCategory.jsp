
<%@page import="java.util.List"%>
<%@page import="com.game.model.Category"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.game.dao.CategoryDao"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            CategoryDao cdao = new CategoryDao();
            List<Category> categories = cdao.getAllCategories();
        %>
          <section class="text-center py-12">
        <h2 class="text-3xl font-bold" data-aos="fade-up">Explore Categories</h2>
        <div class="grid grid-cols-2 md:grid-cols-4 gap-4 px-6 mt-6">
            <%for(Category cat: categories){%>
            <div class="bg-gray-800 p-6 rounded-lg" data-aos="flip-left"><a href="GameStoreServlet?category=<%=cat.getId()%>" class="text-[1.30rem] hover:text-yellow-500"><%=cat.getName()%></a></div>
            <%}%>
           
        </div>
    </section>
    </body>
</html>
