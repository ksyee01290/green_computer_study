<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container my-3">
    <table class="table table-bordered table-striped">
        <thead>
            <th>제품순번</th>
            <th>제품ID</th>
            <th>제품이름</th>
            <th>제품가격</th>
            <th>제품설명</th>
            <th>유통기한</th>
            <th>제품삭제</th>
        </thead>
        <tbody>
            <c:forEach var="product" items="${paging.content}" varStatus="loop">
                <tr>
                    <td>${paging.totalElements - (paging.number * paging.size) - loop.index}</td>
                    <td>${product.id}</td>
                    <td>
                        <a href="${pg}/product/detail/${product.id}"><c:out value="${product.name}" /></a>
                        <c:if test="${fn:length(product.reviewList) >0}">
                            <span class="text-danger small ms-2">${fn:length(product.reviewList)}</span>
                        </c:if>
                    </td>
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
    <c:if test="${!paging.isEmpty()}">
    <ul class="pagination justify-content-center">
        <li class="page-item ${!paging.hasPrevious() ? 'disabled' : ''}">
            <a class="page-link" href="?page=${paging.number - 1}"><span>이전</span></a>
        </li>
        <c:forEach var="page" begin="0" end="${paging.totalPages - 1}">
            <c:if test="${page >= paging.number -5 and page <= paging.number +5}">
                <li class="page-item ${page == paging.number ? 'active' : ''}">
                    <a class="page-link" href="?page=${page}">${page}</a>
                </li>
            </c:if>
        </c:forEach>
        <li class="page-item ${!paging.hasNext() ? 'disabled' : ''}">
            <a class="page-link" href="?page=${paging.number + 1}"><span>다음</span></a>
        </li>
    </ul>
    </c:if>
    <a href="${pg}/product/create" class="btn btn-primary">제품 등록</a>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />