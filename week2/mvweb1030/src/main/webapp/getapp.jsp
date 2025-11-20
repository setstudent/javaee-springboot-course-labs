<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="Company"  class="java.lang.String" scope="application"></jsp:useBean>

<h1>
   Company is ${Company}
</h1>
</body>
</html>