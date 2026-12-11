package com.example.sourcejung;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/easy-join", "/join/form"})
public class EasyJoinServlet extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException{
        request.getRequestDispatcher("/WEB-INF/views/easyJoinForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException{
        request.setCharacterEncoding("UTF-8");
        String userName = request.getParameter("userName");
        String userEmail = request.getParameter("userEmail");

        if(userName == null){
            userName = "";
        } else{
            userName = userName.trim();
        }

        if(userEmail == null){
            userEmail = "";
        } else{
            userEmail = userEmail.trim();
        }

        String errMsg = null;
        if(userName.isBlank()){
            errMsg = "이름을 입력하세요";
        } else if(userEmail.isBlank() || !userEmail.contains("@")){        
            errMsg = "이메일 형식이 올바르지 않습니다.";
        }

        if(errMsg != null){
            request.setAttribute("errMsg", errMsg);
            request.setAttribute("userName", userName);
            request.setAttribute("userEmail", userEmail);
            
            request.getRequestDispatcher("/WEB-INF/views/easyJoinForm.jsp").forward(request, response);
            
            return;
        }

        request.setAttribute("userName", userName);
        request.setAttribute("userEmail", userEmail);

        request.getRequestDispatcher("/WEB-INF/views/easyJoinResult.jsp").forward(request, response);
    }

}
