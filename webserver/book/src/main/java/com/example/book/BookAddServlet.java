package com.example.book;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/board/new")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 2 * 1024 * 1024, maxRequestSize = 5 * 1024 * 1024)
public class BookAddServlet extends HttpServlet{
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        request.setCharacterEncoding("UTF-8");

        Part coverimage = request.getPart("coverImage");
        Part title1 = request.getPart("title");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");
        String prices = request.getParameter("price");
        String description = request.getParameter("description");

        System.out.println(coverimage);
        System.out.println(title1);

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

        Part part;

        try{
            title = request.getParameter("title");
            part = request.getPart("coverImage");
        }catch(IllegalStateException e){
            response.setStatus(HttpServletResponse.SC_REQUEST_ENTITY_TOO_LARGE);
            request.setAttribute("error", "파일은 2mb 이하만 올릴수 있습니다.");
            request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
            return;
        }
        if(part == null || part.getSize() == 0){
            request.setAttribute("error", "이미지 파일을 선택해 주세요.");
            request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
            return;
        }
        String ext = imageExtension(part);
    
        if(ext == null){
            request.setAttribute("error", "png 또는 jpg 만 올릴수 있습니다.");
            request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
            return;
        }
        FileStore store = FileStore.of(getServletContext());
        String storedName = UUID.randomUUID() + ext;
        try(InputStream in = part.getInputStream()){
            Files.copy(in, store.dir().resolve(storedName));
        }
        String original = part.getSubmittedFileName();
        original = original.substring(Math.max(original.lastIndexOf('/'), original.lastIndexOf('\\'))+1);
        UploadedFile uploadedFile = new UploadedFile(storedName, original, title.trim(), part.getSize());
        store.add(uploadedFile);

        UploadedFile upl = new UploadedFile(storedName, original, title, part.getSize());
        System.out.println(upl.getStoredName());
        System.out.println(upl.getOriginalName());
        System.out.println(upl.getImagetitle());
        System.out.println(upl.getSize());

        Book book = new Book();

        book.setBookid(BookRepository.nextBookId++);
        book.setTitle(title.trim());
        book.setAuthor(author.trim());
        book.setPrice(price);
        book.setPublisher(publisher);
        book.setDescription(description);

        book.setUploadedFile(uploadedFile);
        BookRepository.books.add(book);

        // request.getSession().setAttribute("book", book);
        response.sendRedirect(request.getContextPath() + "/board/booklist");
        
    }

    private String imageExtension(Part part) throws IOException{
        byte[] head = new byte[8];
        int n;
        try(InputStream in = part.getInputStream()){
            n = in.readNBytes(head,0,8);
        }
        if(n >= 8 && head[0] == (byte) 0x89 && head[1] == 'P' && head[2] == 'N' && head[3] == 'G'){
            return ".png";
        }
        if(n >= 3 && head[0] == (byte) 0xFF && head[1] == (byte) 0xD8 && head[2] == (byte) 0xFF){
            return ".jpg";
        }
        return null;
    }

}
