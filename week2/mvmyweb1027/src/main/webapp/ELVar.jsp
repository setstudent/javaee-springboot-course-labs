<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>EL Variable</title>
</head>
<body>
<%   
    pageContext.setAttribute("username", "Tom Lee");
    pageContext.setAttribute("qty", 5);
    pageContext.setAttribute("price", 50);
    
%>
<h2>
   User Name : ${username}<br/>
   Qty*Price : ${qty*price}
</h2>
</body>
</html>