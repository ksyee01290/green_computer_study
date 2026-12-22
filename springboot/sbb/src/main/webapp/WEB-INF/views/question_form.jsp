<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ include file="/WEB-INF/common/form_errors.jsp" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container">
    <h5 class="my-3 border-bottom pb-2">질문 등록</h5>

    <form:form modelAttribute="questionForm" method="post">
        <jsp:include page="/WEB-INF/common/form_errors.jsp">
            <jsp:param name="formName" value="questionForm" />
        </jsp:include>
        
        <div class="mb-3">
            <label for="subject" class="form-label">제목</label>
            <form:input path="subject" class="form-control" />
        </div>
        <div class="mb-3">
            <label for="content" class="form-label">내용</label>
            <form:textarea path="content" class="form-control" rows="10" />
        </div>
        <button type="submit" class="btn btn-primary my-2">저장하기</button>
    </form:form>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />