package com.example.book;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/board/image")
public class BookImageServlet extends HttpServlet{
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        
        String name = request.getParameter("name");
        FileStore store = FileStore.of(getServletContext());
        UploadedFile f = name == null || !name.matches("[0-9a-f\\-]{36}\\.(png|jpg)") ? null : store.find(name);
        if(f == null){
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        Path path = store.dir().resolve(f.getStoredName());
        response.setContentType(name.endsWith(".png") ? "image/png" : "image/jpeg");
        response.setContentLengthLong(Files.size(path));

        Files.copy(path, response.getOutputStream());        
    }
}
