<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp">
    <jsp:param name="title" value="도서 보기" />
</jsp:include>
<h1><c:out value="${book.title}" /></h1>

<p>표지 </p>
<img src="${pageContext.request.contextPath}/board/image?name=${book.uploadedFile.storedName}" alt="${book.title}" width="200">

<p>작성자: <c:out value="${book.author}" /> · 가격: <fmt:formatNumber value="${book.price}" pattern="#,##0" /> · <fmt:formatDate value="${book.createdDate}" pattern="yyyy-MM-dd HH:mm" /></p>
<p>출판사: <c:out value="${book.publisher}" /> · 원본파일명: <c:out value="${book.uploadedFile.originalName}" /> · 세이브파일명: <c:out value="${book.uploadedFile.storedName}" /> </p>
<div style="white-space: pre-wrap"><c:out value="${book.description}" /></div>
<p><a href="<c:url value='/board/booklist'/>">목록</a></p>
<jsp:include page="/WEB-INF/views/layout/footer.jsp" />