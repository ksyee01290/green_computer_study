package com.example.book;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/board/new")
public class BookAddServlet extends HttpServlet{
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        request.setCharacterEncoding("UTF-8");

        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");
        String prices = request.getParameter("price");
        String description = request.getParameter("description");

        if(title == null || title.trim().isEmpty()){
            request.setAttribute("error", "도서명을 입력해주세요");
            request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
        }
        if(author == null || author.trim().isEmpty()){
            request.setAttribute("error", "저자를 입력해주세요");
            request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
        }
        int price ;
        try {
            price = Integer.parseInt(prices);
            if(price <= 0 ){
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "가격은 1이상의 숫자로 입력해주세요");
            request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
            return;
        }
        
        Book book = new Book();

        book.setBookid(BookRepository.nextBookId++);
        book.setTitle(title.trim());
        book.setAuthor(author.trim());
        book.setPrice(price);
        book.setPublisher(publisher);
        book.setDescription(description);
        
        BookRepository.books.add(book);
        request.getSession().setAttribute("book", book);
        response.sendRedirect(request.getContextPath() + "/board/booklist");
    }

}
