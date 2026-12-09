import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/chain/test")
public class ChainServlet extends HttpServlet{

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        System.out.println("[ChainServlet] doGet 실행");
        response.setContentType("text/plain; charset=UTF-8");
        response.getWriter().println("필터 순서는 Tomcat 콘솔에서 확인하세요");
    }
}
