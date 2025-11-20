<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Received From Servlet</title>
</head>
<body>
<h1>
  Received: ${requestScope.user}
  <table border="1" width="40%">
   <thead>
      <th>Name</th><th>Author</th><th>Price</th>
   </thead>
   <c:forEach var="book" items="${requestScope.books}">
       <tr>
          <td>${book.name}</td>
          <td>${book.author}</td>
          <td>${book.price}</td>
       </tr>
   </c:forEach>
</table>
</h1>
</body>
</html>