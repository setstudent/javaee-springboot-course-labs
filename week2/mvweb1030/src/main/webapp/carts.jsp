<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>shopping cart</title>
</head>
<body>
<jsp:useBean id="cart" scope="session" class="model.MyBean" />
<jsp:setProperty name="cart" property="*" />
<%
	cart.processRequest(request);
%>

<br> You have the following items in your cart:
<ol>
<% 
	String[] items = cart.getItems();
	for (int i=0; i<items.length; i++) {
%>
<li> <% out.print(items[i]); %> 
<%
	}
%>
</ol>
<p>
<ul>
<c:forEach var="item" items="${cart.items}">
    <li><c:out value="${item}"></c:out></li>
</c:forEach>
</ul>

</body>
</html>