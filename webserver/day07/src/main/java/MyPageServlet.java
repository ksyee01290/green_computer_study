import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/mypage")
public class MyPageServlet extends HttpServlet{
    
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        HttpSession session = request.getSession(false);
        LoginUser user = session == null ? null : (LoginUser) session.getAttribute("loginUser");
        if(user == null){
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>마이페이지</title></head><body>");
        out.println("<h1>마이페이지</h1>");
        out.println("<p>"+Html.escape(user.getName())+"("+Html.escape(user.getId())+")님, 환영합니다.</p>");
        out.println("<form action=\"logout\" method=\"post\"><button type=\"submit\">로그아웃</button></form>");
        out.println("</body></html>");
    }
}
