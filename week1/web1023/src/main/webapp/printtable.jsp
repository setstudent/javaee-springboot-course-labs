<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Show Table</title>
</head>
<body>
<b>Table of numbers squared:</b>
  <table border="1" style="width:30%">
  <thead><th>number</th><th>squared</th></thead>
  <tbody>
  <% for ( int i=1; i<=10; i++ ) { %>
   <tr>
   <td><% out.print(i); %></td>
   <td><% out.print(i * i); %></td>
   </tr>
   <% } %>
 </tbody>
 </table>

</body>
</html>