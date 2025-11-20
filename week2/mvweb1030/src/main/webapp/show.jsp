<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bean Test</title>
</head>
<body>
<jsp:useBean id="mytest" class="model.Test" scope="request"></jsp:useBean>
<h2>
  Message: ${mytest.message}
</h2>
</body>
</html>