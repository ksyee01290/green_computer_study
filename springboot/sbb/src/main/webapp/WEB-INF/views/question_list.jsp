<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8" />
  <title>Hello JSP</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>
<body>
    <div class="container my-3">
        <table class="table table-bordered table-striped">
            <thead class="table-success">
                <tr>
                    <th>제목</th>
                    <th>콘텐츠</th>
                    <th>작성일시</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="question" items="${questionList}">
                    <tr>
                        <td><a href="<c:url value='/question/detail/${question.id}'/>">${question.subject}</a></td>
                        <td>${question.content}</td>
                        <td>${question.createDate}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <a href="${pageContext.request.contextPath}/question/create" class="btn btn-primary">질문 등록</a>
    </div>
</body>
</html>
