<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container my-3"></div>
    <h1><c:out value="${question.subject}" /></h1>
    <div><c:out value="${question.content}" /></div>
    <h5><c:out value="${fn:length(question.answerList)}" />개의 답변이 있습니다.</h5>
    <ul>
        <c:forEach var="answer" items="${question.answerList}">
            <li><c:out value="${answer.content}" /></li>
        </c:forEach>
    </ul>
    <form:form action="${ctx}/answer/create/${question.id}" modelAttribute="answerForm" method="post" class="my-3">
        <jsp:include page="/WEB-INF/common/form_errors.jsp">
            <jsp:param name="formName" value="answerForm" />
        </jsp:include>

        <form:textarea path="content" rows="5" cssClass="form-control" />

        <input type="submit" value="답변 등록" class="btn btn-primary my-2">
    </form:form>
</div>
<a href="<c:url value='/'/>">처음으로</a>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />