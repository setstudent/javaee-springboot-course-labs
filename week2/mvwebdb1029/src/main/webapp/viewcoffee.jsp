<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Coffees</title>
</head>
<body>
<h3>   
  <form action="coffee" method="post">
    
    Coffee Name:<input type="text" name="cfname"  value="CoffeeA" ><br/>  
    Supplier ID:<input type="text" name="sid"  value="101" ><br/>    
    Price:<input type="text" name="price"  value="100" ><br/>
    Sales:<input type="text" name="sales"  value="200" ><br/>
    Total:<input type="text" name="total"  value="250" ><br/>
       
    
    <input type="submit" name="submit" value="add">
    <input type="submit" name="submit" value="update">
    <input type="submit" name="submit" value="delete">
    <input type="submit" name="submit" value="list"><br/>
    Supplier Name:<input type="text" name="spName"  value="Superior Coffee" >
    <input type="submit" name="submit" value="storedProcedure">
    <p>    
</form>
<p/>
  <table border="1" style="width:60%;">
   <thead>
     <tr>
      <th>咖啡名稱</th><th>供應商編號</th><th>價格</th><th>銷售數量</th><th>總數量</th>
     </tr>
   </thead>
   <c:forEach var="c" items="${coffees}">
       <tr>
          <td>${c.cofName}</td>
          <td>${c.supId}</td>
          <td>${c.price}</td>
          <td>${c.sales}</td>
          <td>${c.total}</td>
       </tr>
   </c:forEach>
</table>
</h3>
</body>
</html>