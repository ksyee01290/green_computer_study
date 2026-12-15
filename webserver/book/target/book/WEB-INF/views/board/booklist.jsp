<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp">
    <jsp:param name="title" value="도서 목록" />
</jsp:include>
<h1>도서 목록</h1>
<form action="<c:url value='/board/booklist'/>" method="get">
    <input name="q" value="${fn:escapeXml(param.q)}"> <button>검색</button>
</form>
<c:if test="${not empty param.q}">
    <p>검색어 '<c:out value="${param.q}" />'의 결과 ${fn:length(books)}건</p>
</c:if>
<c:choose>
    <c:when test="${empty books}">
        <p>도서목록이 없습니다.</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>순번</th>
                <th>번호</th>
                <th>제목</th>
                <th>저자</th>
                <th>출판사</th>
                <th>가격</th>
                <th>원본 파일명</th>
                <th>세이브 파일명</th>
                <th>생성 일시</th>
            </tr>
            <c:forEach var="p" items="${books}" varStatus="s">
                <tr>
                    <td>${s.count}</td>
                    <td>${p.bookid}</td>
                    <td>
                        <c:if test="${p.notice}"><span class="notice">[대박]</span></c:if>
                        <c:url var="viewUrl" value="/board/view"><c:param name="bookid" value="${p.bookid}" /></c:url>
                        <a href="${viewUrl}"><c:out value="${fn:length(p.title) > 20 ? fn:substring(p.title, 0, 20) += '...' : p.title}" /></a>
                    </td>
                    <td><c:out value="${p.author}" /></td>
                    <td><c:out value="${p.publisher}" /></td>
                    <td><fmt:formatNumber value="${p.price}" pattern="#,##0" /></td>
                    <td><c:out value="${p.uploadedFile.originalName}" /></td>
                    <td><c:out value="${p.uploadedFile.storedName}" /></td>
                    <td><fmt:formatDate value="${p.createdDate}" pattern="yyyy-MM-dd" /></td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>
<jsp:include page="/WEB-INF/views/layout/footer.jsp" />