import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/enc")
public class EncodingServlet extends HttpServlet{
    
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        if("latin1".equals(request.getParameter("mode"))){
            response.setContentType("text/plain; charset=ISO-8859-1");
        } else {
            response.setContentType("text/plain; charset=UTF-8");
        }
        PrintWriter out = response.getWriter();
        out.println("응답 인코딩: "+response.getCharacterEncoding());
        out.println("한글 테스트: 가나다 ABC 123");
    }
}
