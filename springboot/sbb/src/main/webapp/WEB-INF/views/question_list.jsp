<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container my-3">
    <table class="table table-bordered table-striped">
        <thead class="table-success">
            <tr class="text-center">
                <th>번호</th>
                <th style="width:50%">제목</th>
                <th>글쓴이</th>
                <th>작성일시</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="question" items="${paging.content}" varStatus="loop">
                <tr class="text-center">
                    <td>${paging.totalElements - (paging.number * paging.size) - loop.index}</td>
                    <td class="text-start">
                        <a href="${ctx}/question/detail/${question.id}"><c:out value="${question.subject}" /></a>
                        <c:if test="${fn:length(question.answerList) >0}">
                            <span class="text-danger small ms-2">${fn:length(question.answerList)}</span>
                        </c:if>
                    </td>
                    <td>
                        <c:if test="${question.author != null}">
                            <c:out value="${question.author.username}" />
                        </c:if>
                    </td>
                    <!-- 나중에 commonUtil을 만들자 ${commonUtil.format(question.createDate)} -->
                    <td>${question.createDate}</td>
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
                    <a class="page-link" href="?page=${page}">${page + 1}</a>
                </li>
            </c:if>
        </c:forEach>
        <li class="page-item ${!paging.hasNext() ? 'disabled' : ''}">
            <a class="page-link" href="?page=${paging.number + 1}"><span>다음</span></a>
        </li>
    </ul>
    </c:if>
    <a href="${ctx}/question/create" class="btn btn-primary">질문 등록</a>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />
