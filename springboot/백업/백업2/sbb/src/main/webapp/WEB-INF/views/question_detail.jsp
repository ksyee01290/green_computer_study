<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container my-3"></div>
    <h2 class="border-bottom py-2"><c:out value="${question.subject}" /></h2>
    <div class="card my-3">
        <div class="card-body">
            <div class="card-text" style="white-space: pre-line;">
                <c:out value="${question.content}" />
            </div>
            <div class="d-flex justify-content-end">
                <div class="badge bg-light text-dark p2 text-start">
                    <c:if test="${question.modifyDate != null}">
                        <div class="badge bg-light text-dark p-2 text-start mx-3">
                            <div class="mb-2">modified at</div>
                            <div>${question.modifyDate}</div>
                        </div>
                    </c:if>
                    <div class="mb-2">
                        <c:if test="${question.author != null}">
                            <c:out value="${question.author.username}" />
                        </c:if>
                    </div>
                    <div>${question.createDate}</div>
                </div>
            </div>
                <div class="my-3">
                    <c:if test="${pageContext.request.userPrincipal != null and question.author != null and pageContext.request.userPrincipal.name == question.author.username}">
                        <a href="${ctx}/question/modify/${question.id}" class="btn btn-sm btn-outline-secondary">수정</a>
                        <a href="javascript:void(0);" data-uri="${ctx}/question/delete/${question.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
                    </c:if>
                </div>
            </div>
    </div>
    <h5 class="border-bottom my-3 py-2">${fn:length(question.answerList)}개의 답변이 있습니다.</h5>
    <c:forEach var="answer" items="${question.answerList}">
        <div class="card my-3">
            <div class="card-body">
                <div class="card-text" style="white-space: pre-line;"><c:out value="${answer.content}" /></div>
                <div class="d-flex justify-content-end">
                    <div class="badge bg-light text-dark p-2 text-start">
                        <div class="mb-2">
                            <c:if test="${answer.author != null}">
                                <c:out value="${answer.author.username}" />
                            </c:if>
                        </div>
                        <div>${answer.createDate}</div>
                    </div>
                </div>
            </div>
        </div>
    </c:forEach>
    <form:form action="${ctx}/answer/create/${question.id}" modelAttribute="answerForm" method="post" class="my-3">
        <jsp:include page="/WEB-INF/common/form_errors.jsp">
            <jsp:param name="formName" value="answerForm" />
        </jsp:include>
        <sec:authorize access="isAnonymous()">
            <form:textarea path="content" disabled="true" rows="5" cssClass="form-control" />
        </sec:authorize>
        <sec:authorize access="isAuthenticated()">
            <form:textarea path="content" rows="5" cssClass="form-control" />
        </sec:authorize>
        <input type="submit" value="답변 등록" class="btn btn-primary my-2">
    </form:form>
</div>
<a href="<c:url value='/'/>">처음으로</a>

<script type='text/javascript'>
    const delete_elements = document.getElementsByClassName("delete");
    Array.from(delete_elements).forEach(function(element){
        element.addEventListener('click', function(){
            if(confirm("정말로 삭제하시겠습니까?")){
                location.href = this.dataset.uri;
            };
        });
    });
</script>
<jsp:include page="/WEB-INF/views/layout/footer.jsp" />