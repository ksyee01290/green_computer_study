<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container my-3">

    <h2 class="border-bottom py-2">
        <c:out value="${member.username}" />
    </h2>

    <div class="card my-3">
        <div class="card-body">
            <div class="card-text" style="white-space: pre-line;">
                <c:out value="이메일: ${member.email}" />
                <c:out value="소개: ${member.bio}" />
            </div>
            <div class="my-3">
                <a href="${pg}/member/modify/${member.id}" class="btn btn-sm btn-outline-secondary">수정</a>
                <a href="javascript:void(0);" data-uri="${pg}/member/delete/${member.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
            </div>
        </div>
    </div>

    <div class="border-bottom my-3 py-2">
        <c:out value="${fn:length(member.comtList)}" />개의 댓글이 있습니다.
    </div>

    <c:forEach var="comt" items="${member.comtList}">
        <a id="comt_${comt.id}"></a>

        <div class="card my-3">
            <div class="card-body">
                <div class="card-text" style="white-space: pre-line;">
                    <c:out value="${comt.content}" />
                </div>
                <div class="my-3">
                    <a href="javascript:void(0);" data-uri="${pg}/comt/delete/${comt.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
                </div>
            </div>
        </div>
    </c:forEach>

    <form:form action="${pg}/comt/create/${member.id}"
               modelAttribute="memberUpdateDto"
               method="post" class="my-3">

        <jsp:include page="/WEB-INF/common/form_errors.jsp">
            <jsp:param name="formName" value="memberUpdateDto" />
        </jsp:include>

        <form:textarea path="content" rows="5"
                       cssClass="form-control" />

        <input type="submit" value="댓글 등록"
               class="btn btn-primary my-2">

    </form:form>

</div>

<script type="text/javascript">
    const delete_elements = document.getElementsByClassName("delete");

    Array.from(delete_elements).forEach(function(element){
        element.addEventListener('click', function(event){
            if(confirm("정말로 삭제하시겠습니까?")){
                location.href = this.dataset.uri;
            };
        });
    });
</script>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />