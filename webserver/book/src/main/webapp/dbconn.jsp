<%@ page contentType="text/html; charset=utf-8"%>
<%@ page import="java.sql.*"%>
<%
Connection conn = null;
// 1. 오라클 연결 URL 설정 (포트 1521, 서비스명 또는 SID 입력)
// 기본 생성된 XE 버전을 사용한다면 xe, 플러그인 DB 환경이라면 /XEPDB1 등을 사용합니다.
String url = "jdbc:oracle:thin:@localhost:1521:xe";
String user = "system"; // 오라클 스키마/계정명
String password = "1234"; // 오라클 비밀번호
// 2. 오라클 JDBC 드라이버 로드 (Modern 방식)
Class.forName("oracle.jdbc.OracleDriver");
// 3. 커넥션 연결
conn = DriverManager.getConnection(url, user, password);
%>