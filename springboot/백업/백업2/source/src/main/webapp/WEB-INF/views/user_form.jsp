<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container my-3">
    <div class="my-3 border-bottom">
        <div>
            <h4>개인페이지</h4>
        </div>
    </div>
    <table class="table table-bordered table-hover table-sm">
        <thead class="table-primary">
            <tr class="text-center fs-6">
                <th style="width:5%">순번</th>
                <th style="width:5%">ID</th>
                <th style="width:20%">이름</th>
                <th style="width:10%">가격</th>
                <th>설명</th>
                <th>출처</th>
                <th>출품기한</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="product" items="${paging.content}" varStatus="loop">
                <c:if test="${pageContext.request.userPrincipal.name == product.author.username or pageContext.request.userPrincipal.name == 'admin'}">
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
                        <td>
                            <c:if test="${product.author != null}">
                                <c:out value="${product.author.username}" />
                            </c:if>
                        </td>
                        <td>${product.createDate}</td>
                    </tr>
                </c:if>
            </c:forEach>
        </tbody>
    </table>
    <c:if test="${!paging.isEmpty() and paging.totalPages > 0}">
        <ul class="pagination justify-content-center">
            <li class="page-item ${!paging.hasPrevious() ? 'disabled' : ''}">
                <a class="page-link" href="?page=${paging.number - 1}"><span>이전</span></a>
            </li>
            <c:forEach var="page" begin="0" end="${paging.totalPages -1}">
                <c:if test="${page >= paging.number -5 and page <= paging.number +5}">
                    <li class="page-item ${page == paging.number ? 'active' : ''}">
                        <a class="page-link" href="?page=${page}">${page + 1}</a>
                    </li>
                </c:if>
            </c:forEach>
            <li class="page-item ${!paging.hasNext() ? 'disabled' : ''}">
                <a class="page-link" href="?page=${paging.number + 1}"><span>다음</span></a>
            </li>
        </ul>
    </c:if>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />