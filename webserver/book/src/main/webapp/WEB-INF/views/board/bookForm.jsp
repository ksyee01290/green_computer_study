<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<jsp:include page="/WEB-INF/views/layout/header.jsp">
    <jsp:param name="title" value="도서 목록" />
</jsp:include>
<h1>도서 등록</h1>

<form action="${pageContext.request.contextPath}/board/new" method="post" enctype="multipart/form-data">
    <div>
        <lebel>도서이미지</lebel>
        <p>제목<input type="text" name="imagetitle"></p>
        <p>파일<input type="file" name="coverImage" accept="image/*" ></p>
    </div>
    <div>
        <lebel>도서명</lebel>
        <input type="text" name="title" value="${param.title}" >
    </div>
    <div>
        <lebel>저자</lebel>
        <input type="text" name="author" value="${param.author}" >
    </div>
    <div>
        <lebel>출판사</lebel>
        <input type="text" name="publisher" value="${param.publisher}" >
    </div>
    <div>
        <lebel>가격</lebel>
        <input type="text" name="price" value="${param.price}" >
    </div>
    <div>
        <lebel>도서 설명</lebel>
        <input type="text" name="description" value="${param.description}" >
    </div>
    <button type="submit">도서 등록</button>
</form>
<p style="color:red">${error}</p>
<jsp:include page="/WEB-INF/views/layout/footer.jsp" />