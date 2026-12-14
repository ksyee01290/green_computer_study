package com.example.book;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/board/booklist", "/board/view"})
public class BookListServlet extends HttpServlet{
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException{
        if(request.getServletPath().equals("/board/view")){
            Book book = null;
            try{
                book = BookRepository.findById(Integer.parseInt(request.getParameter("bookid")));
            } catch(NumberFormatException e){
                book = null;
            }
            if(book == null){
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            request.setAttribute("book",book);
            request.getRequestDispatcher("/WEB-INF/views/board/view.jsp").forward(request, response);
            return;
        }
        String q = request.getParameter("q");
        request.setAttribute("books", BookRepository.findAll(q));
        request.getRequestDispatcher("/WEB-INF/views/board/booklist.jsp").forward(request, response);
    }
}
