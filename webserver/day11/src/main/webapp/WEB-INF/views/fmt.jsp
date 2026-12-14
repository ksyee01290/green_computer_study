<%@ page contentType="text/plain; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<fmt:setLocale value="ko_KR" />
[숫자]
pattern #,##0           =<fmt:formatNumber value="${post.price}" pattern="#,##0" />
type currency (ko)      =<fmt:formatNumber value="89000" type="currency" />
type percent            =<fmt:formatNumber value="0.256" type="percent" />
maxFractionDigits=1     =<fmt:formatNumber value="3.14159" maxFractionDigits="1" />
[날짜]
pattern                 =<fmt:formatDate value="${post.createdDate}" pattern="yyyy-MM-dd HH:mm" />
type both (ko)          =<fmt:formatDate value="${post.createdDate}" type=""both" dateStyle="long" timeStyle="short" />
<fmt:setLocale value="en_US" />type both (en) = <fmt:formatDate value="${post.createdDate}" type="both" dateStyle="long" timeStyle="short" />
type currency (en)      =<fmt:formatNumber value="89000" type="currency" />
[문자열 함수]
fn:length               =${fn:length(post.title)}
fn:substring(0,10)      =${fn:substring(post.title, 0, 10)}
fn:contains('fmt')      =${fn:contains(post.title, 'fmt')}
fn:toUpperCase          =${fn:toUpperCase('jstl')}
fn:replace              =${fn:replace('a-b-c', '-', '/')}