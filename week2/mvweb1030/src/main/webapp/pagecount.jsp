<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Page Counting</title>
</head>
<body>
<jsp:useBean id="app1"  class="model.MyValue" scope="application"></jsp:useBean>
<jsp:useBean id="ss1"  class="model.MyValue" scope="session"></jsp:useBean>
<% 
app1.setValue(app1.getValue()+1);
ss1.setValue(ss1.getValue()+1);
%>
<h1>Visit Count: ${app1.value}</h1>
<h1>Visit Count: ${ss1.value}</h1>
</body>
</html>