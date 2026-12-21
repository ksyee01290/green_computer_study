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
        <h1 class="border-bottom py-2"><c:out value="${product.name}" /></h1>
        <div class="card-text">가격: <c:out value="${product.price}" /></div>
        <div class="card-text">설명: <c:out value="${product.description}" /></div>
        <div class="border-bottom my-3 py-2"><c:out value="${fn:length(product.reviewList)}" />개의 리뷰가 있습니다.</div>
        <div>
            <ul>
                <c:forEach var="review" items="${product.reviewList}">
                    <li><c:out value="${review.content}" />
                        <form action="${pageContext.request.contextPath}/review/delete/${review.id}" method="post">
                            <input type="hidden" name="productid" value="${product.id}">
                            <input type="submit" value="삭제">
                        </form>
                    </li>
                </c:forEach>
            </ul>
        </div>
        <form action="${pageContext.request.contextPath}/review/create/${product.id}" method="post" class="my-3">
            <textarea name="content" id="content" rows="5" class="form-control"></textarea>
            <input type="submit" value="리뷰 작성" class="btn btn-primary my-2">
        </form>
        <a href="<c:url value='/product/list'/>">목록</a>
    </div>
</body>
</html>
