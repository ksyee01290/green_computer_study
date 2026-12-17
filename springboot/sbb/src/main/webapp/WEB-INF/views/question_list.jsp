<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8" />
  <title>Hello JSP</title>
  <style>
    table, th, td{
        border:1px solid #ccc;
    }
    td{
        width:250px;
        padding:5px;
    }
  </style>
</head>
<body>
  <table>
    <thead>
        <tr>
            <th>제목</th>
            <th>콘텐츠</th>
            <th>작성일시</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="question" items="${questionList}">
            <tr>
                <td>${question.subject}</td>
                <td>${question.content}</td>
                <td>${question.createDate}</td>
            </tr>
        </c:forEach>
    </tbody>
  </table>
</body>
</html>
