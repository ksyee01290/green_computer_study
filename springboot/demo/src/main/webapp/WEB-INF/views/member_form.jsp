<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container">
    <h5 class="my-3 border-bottom pb-2">제품 등록</h5>
    <form:form modelAttribute="memberCreateDto" method="post">

        <jsp:include page="/WEB-INF/common/form_errors.jsp">
            <jsp:param name="formName" value="memberCreateDto" />
        </jsp:include>

        <div class="mb-3">
            <label for="username" class="form-label">이름</label>
            <form:input path="username" class="form-control" />
        </div>
        <div class="mb-3">
            <label for="email" class="form-label">email</label>
            <form:input path="email" class="form-control" />
        </div>
        <div class="mb-3">
            <label for="bio" class="form-label">bio</label>
            <form:input path="bio" class="form-control" />
        </div>
        <button type="submit" class="btn btn-primary my-2">회원 등록</button>
    </form:form>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />