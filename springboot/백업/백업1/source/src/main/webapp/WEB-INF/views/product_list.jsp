<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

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
                        <form action="${pg}/product/update/${product.id}" method="get">
                            <input type="submit" value="제품 수정">
                        </form>
                        <form action="${pg}/product/delete/${product.id}" method="post">
                            <input type="submit" value="제품 삭제">
                        </form>
                        
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />