<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Suppliers</title>
</head>
<body>
<h3>   
  <form action="supplier" method="post">
      
    Supplier ID:<input type="text" name="sid"  value="1" ><br/>
    Supplier Name:<input type="text" name="sname"  value="Gjun Corp.," ><br/>
    Street:<input type="text" name="street"  value="Kung Yuan Road" ><br/>
    City:<input type="text" name="city"  value="Taipei" ><br/>
    State:<input type="text" name="state"  value="TW" ><br/>
    Zip:<input type="text" name="zip"  value="100" ><br/>   
    
    <input type="submit" name="submit" value="add">
    <input type="submit" name="submit" value="update">
    <input type="submit" name="submit" value="delete">
    <input type="submit" name="submit" value="list">
    <p>    
</form>
<p/>
  <table border="1" style="width:60%;">
   <thead>
     <tr>
      <th>供應商編號</th><th>供應商名字</th><th>街道地址</th><th>城市</th><th>省/州</th><th>郵遞區號</th>
     </tr>
   </thead>
   <c:forEach var="s" items="${suppliers}">
       <tr>
          <td>${s.supId}</td>
          <td>${s.supName}</td>
          <td>${s.street}</td>
          <td>${s.city}</td>
          <td>${s.state}</td>
          <td>${s.zip}</td>
       </tr>
   </c:forEach>
</table>
</h3>
</body>
</html>