import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/visit") 
public class VisitServlet extends HttpServlet{

    @Override 
    public void init(){
        ServletContext ctx = getServletContext();
        ctx.setAttribute("totalHits", new AtomicInteger());
        ctx.setAttribute("visitors", new AtomicInteger());
    }
    
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        ServletContext ctx = getServletContext();
        AtomicInteger totalHits = (AtomicInteger) ctx.getAttribute("totalHits");
        AtomicInteger visitors = (AtomicInteger) ctx.getAttribute("visitors");

        int hits = totalHits.incrementAndGet();
        HttpSession session = request.getSession();
        if(session.getAttribute("counted") == null){
            session.setAttribute("counted", Boolean.TRUE);
            visitors.incrementAndGet();
        }

        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("전체 조회 수 = "+hits);
        out.println("방문자 수    = "+visitors.get());
    }
}
