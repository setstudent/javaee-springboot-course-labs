<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSP Page</title>
</head>
<body>
<% request.setCharacterEncoding("UTF-8"); %>
<h2>  
    接收喜愛的動物:<%= request.getParameter("favoriteAnimal") %>
</h2>
</body>
</html>