import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String msg = request.getParameter("logout") != null ? "로그아웃했습니다." : "";
        render(response, "", msg);
    }

    private void render(HttpServletResponse response, String id, String msg) throws IOException{
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>로그인</title></head><body>");
        out.println("<h1>로그인</h1>");
        //out.println("<p class=\"msg\">"+Html.escape(msg)+"</p>");
    }
}
