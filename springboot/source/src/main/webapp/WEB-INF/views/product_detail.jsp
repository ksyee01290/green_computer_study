<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container my-3">
    <h2 class="border-bottom py-2"><c:out value="${product.name}"/></h2>
    <div class="card my-3">
        <div class="card-body">
            <div class="card-text" style="white-space: pre-line;">
                <c:out value="가격: ${product.price}" />
                <c:out value="설명: ${product.description}" />
            </div>
            <div class="d-flex justify-content-end">
                <div class="badge bg-light text-dark p-2 text-start mx-3">
                    <c:if test="${product.modifyDate != null}">
                        <div class="mb-2">${product.author.username}, 수정</div>
                        <div>${commonUtil.format(product.modifyDate)}</div>
                    </c:if>
                </div>
                <div class="badge bg-light text-dark p2 text-start">
                    <div class="mb-2">
                        <c:if test="${product.author != null}">
                            <c:out value="${product.author.username}" />
                        </c:if>
                    </div>
                    <div>${commonUtil.format(product.createDate)}</div>
                </div>
            </div>
            <div class="my-3">
                <a href="javascript:void(0);" class="recommend btn btn-sm btn-outline-secondary" data-uri="${pg}/product/vote/${product.id}">
                    추천<span class="badge rounded-pill bg-success">${fn:length(product.voter)}</span>
                </a>
                <c:if test="${pageContext.request.userPrincipal != null and product.author != null and pageContext.request.userPrincipal.name == product.author.username or pageContext.request.userPrincipal.name == 'admin'}">
                    <a href="${pg}/product/modify/${product.id}" class="btn btn-sm btn-outline-secondary">수정</a>
                    <a href="javascript:void(0);" data-uri="${pg}/product/delete/${product.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
                </c:if>
            </div>
        </div>
    </div>
    <div class="border-bottom my-3 py-2"><c:out value="${fn:length(product.reviewList)}" />개의 리뷰가 있습니다.</div>
    <c:forEach var="review" items="${product.reviewList}">
    <a id="review_${review.id}"></a>
    <div class="card my-3">
        <div class="card-body">
            <div class="card-text">
                ${commonUtil.markdown(review.content)}
            </div>
            <div class="d-flex justify-content-end">
                <c:if test="${review.modifyDate != null}">
                    <div class="badge bg-light text-dark p-2 text-start mx-3">
                        <div class="mb-2">${review.author.username}, 수정</div>
                        <div>${commonUtil.format(review.modifyDate)}</div>
                    </div>
                </c:if>
                <div class="badge bg-light text-dark p-2 text-start">
                    <div class="mb-2">
                        <c:if test="${review.author != null}">
                            <c:out value="${review.author.username}" />
                        </c:if>
                    </div>
                    <div>${commonUtil.format(review.createDate)}</div>
                </div>
            </div>
            <div class="my-3">
                <a href="javascript:void(0);" class="recommend btn btn-sm btn-outline-secondary" data-uri="${pg}/review/vote/${review.id}">
                    추천<span class="badge rounded-pill bg-success">${fn:length(review.voter)}</span>
                </a>
                <c:if test="${pageContext.request.userPrincipal != null and review.author != null and pageContext.request.userPrincipal.name == review.author.username or pageContext.request.userPrincipal.name == 'admin'}">
                    <a href="${pg}/review/modify/${review.id}" class="btn btn-sm btn-outline-secondary">수정</a>
                    <a href="javascript:void(0);" data-uri="${pg}/review/delete/${review.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
                </c:if>
            </div>
        </div>
    </div>
    </c:forEach>
    <form:form action="${pg}/review/create/${product.id}" modelAttribute="reviewForm" method="post" class="my-3">
        <jsp:include page="/WEB-INF/common/form_errors.jsp">
            <jsp:param name="formName" value="reviewForm" />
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

<script type='text/javascript'>
    const delete_elements = document.getElementsByClassName("delete");
    Array.from(delete_elements).forEach(function(element){
        element.addEventListener('click', function(){
            if(confirm("정말로 삭제하시겠습니까?")){
                location.href = this.dataset.uri;
            };
        });
    });
    const recommend_elements = document.getElementsByClassName("recommend");
    Array.from(recommend_elements).forEach(function(element){
        element.addEventListener('click', function(){
            if(confirm("정말로 추천하시겠습니까?")){
                location.href = this.dataset.uri;
            };
        });
    });
</script>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />