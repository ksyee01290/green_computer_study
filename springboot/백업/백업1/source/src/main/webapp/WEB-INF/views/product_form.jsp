<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<form action="${pg}/product/create" method="post">
    <p>제품이름: <input type="text" name="name" ></p>
    <p>제품가격: <input type="number" name="price" ></p>
    <p>제품설명: <input type="text" name="description" ></p>
    <input type="submit" value="제품등록">
</form>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />