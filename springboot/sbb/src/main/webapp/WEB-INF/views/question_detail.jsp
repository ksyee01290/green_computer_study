<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8" />
  <title>Hello JSP</title>
  <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
  <style>
  </style>
</head>
<body>
    <h1><c:out value="${question.subject}" /></h1>
    <div><c:out value="${question.content}" /></div>
    <h5><c:out value="${fn:length(question.answerList)}" />개의 답변이 있습니다.</h5>
    <div>
        <ul>
            <c:forEach var="answer" items="${question.answerList}">
                <li><c:out value="${answer.content}" /></li>
            </c:forEach>
        </ul>
    </div>
    <form action="${pageContext.request.contextPath}/answer/create/${question.id}" method="post">
        <textarea name="content" id="content" rows="15"></textarea>
        <input type="submit" value="답변 등록">
    </form>
    <a href="<c:url value='/'/>">처음으로</a>
</body>
</html>
