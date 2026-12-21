<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>질문 등록</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>
<body>
    <div class="container">
        <h5 class="my-3 border-bottom pb-2">질문 등록</h5>

        <form action="${pageContext.request.contextPath}/question/create" method="post">
            <spring:hasBindErrors name="questionForm">
                <c:if test="${errors.hasGlobalErrors() or errors.hasFieldErrors()}">
                    <div class="alert alert-danger" role="alert">
                        <C:forEach items="${errors.allErrors}" var="err">
                            <div>${err.defaultMessage}</div>
                        </C:forEach>
                    </div>
                </c:if>
            </spring:hasBindErrors>
            <!-- <jsp:include page="/WEB-INF/jsp/form_errors.jsp" /> -->
            
            <div class="mb-3">
                <label for="subject" class="form-label">제목</label>
                <input type="text" name="subject" id="subject" class="form-control" value="${questionForm.subject}" />
                <spring:hasBindErrors name="questionForm">
                    <c:if test="${errors.hasFieldErrors('subject')}">
                        <div class="text-danger small">
                            <c:forEach items="${errors.getFieldErrors('subject')}" var="err">
                                <div>${err.defaultMessage}</div>
                            </c:forEach>
                        </div>
                    </c:if>
                </spring:hasBindErrors>
            </div>
            <div class="mb-3">
                <label for="content" class="form-label">내용</label>
                <textarea name="content" id="content" class="form-control" rows="10">${questionForm.content}</textarea>
                <spring:hasBindErrors name="questionForm">
                    <c:if test="${errors.hasFieldErrors('content')}">
                        <div class="text-danger small">
                            <c:forEach items="${errors.getFieldErrors('content')}" var="err">
                                <div>${err.defaultMessage}</div>
                            </c:forEach>
                        </div>
                    </c:if>
                </spring:hasBindErrors>
            </div>
            <button type="submit" class="btn btn-primary my-2">저장하기</button>
        </form>
    </div>
</body>
</html>