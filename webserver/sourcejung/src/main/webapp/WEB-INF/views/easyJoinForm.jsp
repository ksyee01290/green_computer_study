<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>시험</title>
</head>
<body>
    <h1>회원가입</h1>
    <%
    String errMsg = (String)request.getAttribute("errMsg");
    String userName = (String)request.getAttribute("userName");
    String userEmail = (String)request.getAttribute("userEmail");
    
    if(userName == null){
        userName = "";
    }
    if(userEmail == null){
        userEmail = "";
    }
    %>

    <% if(errMsg != null){ %>
    <p style="color:red"><%= errMsg %></p>
    <% } %>

    <form action="<%= request.getContextPath() %>/easy-join" method="post">
        <div>
            <lebel>이름</lebel>
            <input type="text" name="userName" value="<%= userName %>" >
        </div>
        <div>
            <lebel>이메일</lebel>
            <input type="text" name="userEmail" value="<%= userEmail %>">
        </div>

        <button type="submit">가입</button>
    </form>

</body>
</html>