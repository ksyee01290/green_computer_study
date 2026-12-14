<%@ page contentType="text/plain; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<fmt:setLocale value="ko_KR" />
[숫자]
pattern #,##0           =<fmt:formatNumber value="${post.views}" pattern="#,##0" />
type currency (ko)      =<fmt:formatNumber value="89000" type="currency" />
type percent            =<fmt:formatNumber value="0.256" type="percent"
maxFractionDigits=1     =<fmt:formatNumber value=""
[날짜]
patterntype both (ko)

type currency (en)
[문자열 함수]
fn:length
fn:substring(0,10)
fn:contains('fmt')
fn:toUpperCase
fn:replace