<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<c:set var="errors" value="${requestScope.errors}" />
    <c:if test="${not empty errors and errors.hasErrors()}">
        <div class="alert alert-danger" role="alert">
            <c:forEach var="err" items="${errors.allErrors}">
                <div>
                    <spring:message message="${err}" />
                </div>
            </c:forEach>
        </div>
    </c:if>
