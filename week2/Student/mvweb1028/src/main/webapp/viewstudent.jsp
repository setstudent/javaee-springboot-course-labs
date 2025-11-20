<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>viewstudent</title>
</head>

	<body>
	<h3>
	<form action="student" method="post">
      
    Student ID:<input type="text" name="id"  value="4" ><br/>
    Name:<input type="text" name="sname"  value="Danny" ><br/>
    Class Year:<input type="text" name="year"  value="6年級" ><br/>
    GPA:<input type="text" name="gpa"  value="4.0" ><br/>
    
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
      <th>學號</th><th>學生名字</th><th>學生年級</th><th>學生GPA</th>
     </tr>
   </thead>
   <c:forEach var="s" items="${students}">
       <tr>
          <td>${s.sid}</td>
          <td>${s.name}</td>
          <td>${s.classYear}</td>
          <td>${s.grade}</td>
       </tr>
   </c:forEach>
</table>
</h3>
</body>
</html>