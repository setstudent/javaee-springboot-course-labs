<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"  isErrorPage="true"  %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Exception Page</title>
</head>
<body>
<h2>
   Error Message is   <% out.print(exception.getMessage()); %> 

</h2>
</body>
</html>