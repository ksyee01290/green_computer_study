<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Document</title>
</head>
<body>
    <form action="" method="post">
        <div>
            <lebel>제목</lebel>
            <input type="text" name="userName" value="<%= userName %>" >
        </div>
        <div>
            <lebel>내용</lebel>
            <input type="text" name="userEmail" value="<%= userEmail %>">
        </div>

        <button type="submit">가입</button>
    </form>
</body>
</html>