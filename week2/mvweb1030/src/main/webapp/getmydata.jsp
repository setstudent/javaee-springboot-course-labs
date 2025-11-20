<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="mydata"  class="java.lang.String"   scope="session"></jsp:useBean>

<h2>
  mydata is ${mydata}
</h2>
<% session.invalidate(); %>
</body>
</html>