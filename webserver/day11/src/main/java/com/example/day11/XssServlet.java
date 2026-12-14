package com.example.day11;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/xss", "/fmt"})
public class XssServlet extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        String view = request.getServletPath().equals("/xss") ? "xss.jsp" : "fmt.jsp";
        request.setAttribute("post", PostRepository.findById(5));
        request.getRequestDispatcher("/WEB-INF/views/" + view).forward(request, response);
    }
}
