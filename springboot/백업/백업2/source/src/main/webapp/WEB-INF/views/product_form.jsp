<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ include file="/WEB-INF/common/form_errors.jsp" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container">
    <h5 class="my-3 border-bottom pb-2">제품 등록</h5>
    <form:form modelAttribute="productForm" method="post">
        <jsp:include page="/WEB-INF/common/form_errors.jsp">
            <jsp:param name="formName" value="productForm" />
        </jsp:include>

        <div class="mb-3">
            <label for="name" class="form-label">제품이름</label>
            <form:input path="name" class="form-control" />
        </div>
        <div class="mb-3">
            <label for="price" class="form-label">제품가격</label>
            <form:input path="price" class="form-control" />
        </div>
        <div class="mb-3">
            <label for="description" class="form-label">제품설명</label>
            <form:input path="description" class="form-control" />
        </div>
        <button type="submit" class="btn btn-primary my-2">제품 등록</button>
    </form:form>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />