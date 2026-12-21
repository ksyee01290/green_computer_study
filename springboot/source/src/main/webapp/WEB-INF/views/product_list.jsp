<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>근포폴</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>
<body>
    <div class="container my-3">
        <table class="table table-bordered table-striped">
            <thead>
                <th>제품ID</th>
                <th>제품이름</th>
                <th>제품가격</th>
                <th>제품설명</th>
                <th>유통기한</th>
                <th>제품삭제</th>
            </thead>
            <tbody>
                <c:forEach var="product" items="${productList}">
                    <tr>
                        <td>${product.id}</td>
                        <td><a href="<c:url value='/product/detail/${product.id}' />">${product.name}</a></td>
                        <td>${product.price}</td>
                        <td>${product.description}</td>
                        <td>${product.createDate}</td>
                        <td>
                            <form action="${pageContext.request.contextPath}/product/update/${product.id}" method="get">
                                <input type="submit" value="제품 수정">
                            </form>
                            <form action="${pageContext.request.contextPath}/product/delete/${product.id}" method="post">
                                <input type="submit" value="제품 삭제">
                            </form>
                            
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>