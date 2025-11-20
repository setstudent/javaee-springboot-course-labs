<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>view book</title>
</head>

	<body>
	<h3>
	<form action="book" method="post">      
    
    Book Name:<input type="text" name="bookname"  value="MySQL DB" ><br/>
    Author:<input type="text" name="author"  value="Brian" ><br/>
    Price:<input type="text" name="price"  value="600" ><br/>
    
    <!-- 運算按鈕 -->
    <input type="submit" name="submit" value="add">
    <input type="submit" name="submit" value="update">
    <input type="submit" name="submit" value="delete">
    <input type="submit" name="submit" value="list">
	</form>
	<p/>
	<table border="1" style="width:40%;">
   <thead>
     <tr>
      <th>書名</th><th>作者</th><th>價格</th>
     </tr>
   </thead>
   <c:forEach var="s" items="${books}">
       <tr>          
          <td>${s.name}</td>
          <td>${s.author}</td>
          <td>${s.price}</td>
       </tr>
   </c:forEach>
</table>
</h3>
</body>
</html>