<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<jsp:include page="/WEB-INF/views/layout/header.jsp">
    <jsp:param name="title" value="도서 목록" />
</jsp:include>
<h1>도서 등록</h1>

<form action="${pageContext.request.contextPath}/board/new" method="post" enctype="multipart/form-data">
    <div>
        <label>도서이미지</label>
        <p>파일<input type="file" name="coverImage" accept="image/*" ></p>
    </div>
    <div>
        <label>도서명</label>
        <input type="text" name="title" value="${param.title}" >
    </div>
    <div>
        <label>저자</label>
        <input type="text" name="author" value="${param.author}" >
    </div>
    <div>
        <label>출판사</label>
        <input type="text" name="publisher" value="${param.publisher}" >
    </div>
    <div>
        <label>가격</label>
        <input type="text" name="price" value="${param.price}" >
    </div>
    <div>
        <label>도서 설명</label>
        <input type="text" name="description" value="${param.description}" >
    </div>
    <button type="submit">도서 등록</button>
</form>
<p style="color:red">${error}</p>
<jsp:include page="/WEB-INF/views/layout/footer.jsp" />