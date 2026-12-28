<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container">
    <h5 class="my-3 border-bottom pb-2">답변 수정</h5>
    <form:form modelAttribute="reviewForm" method="post">
        <jsp:include page="/WEB-INF/common/form_errors.jsp">
            <jsp:param name="formName" value="reviewForm" />
        </jsp:include>
        <div class="mb-3">
            <label for="content" class="form-label">내용</label>
            <form:textarea path="content" cssClass="form-control" rows="5" />
        </div>
        <input type="submit" value="저장하기" class="btn btn-primary my-2">
    </form:form>
</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />