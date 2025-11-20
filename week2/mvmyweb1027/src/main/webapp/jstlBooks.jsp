<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page import="java.util.*" %>
<%@page import="model.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Books</title>
</head>
<body>
<%
   List<Book> data=List.of(new Book("Java","A",500),new Book("DB","B",550),new Book("C#","C",600));
   pageContext.setAttribute("books",data);
%>
<table border="1" width="40%">
   <thead>
      <th>Name</th><th>Author</th><th>Price</th>
   </thead>
   <c:forEach var="book" items="${books}">
       <tr>
          <td>${book.name}</td>
          <td>${book.author}</td>
          <td>${book.price}</td>
       </tr>
   </c:forEach>
</table>
</body>
</html>