<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>시험</title>
</head>
<body>
    <%
    String userName = (String)request.getAttribute("userName");
    String userEmail = (String)request.getAttribute("userEmail");
    
    if(userName == null){
        userName = "";
    }
    if(userEmail == null){
        userEmail = "";
    }
    %>
    <h1>가입 완료</h1>

    <p>이름: <%= userName %></p>
    <p>이메일: <%= userEmail %></p>

</body>
</html>