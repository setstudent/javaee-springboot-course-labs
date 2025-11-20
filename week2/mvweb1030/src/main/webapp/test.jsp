<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page  import="model.Test" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
   Test t1=new Test();
   pageContext.setAttribute("obj", t1);
%>
<jsp:useBean id="test1"  class="model.Test"></jsp:useBean>
<h1>
    Message : ${obj.message}<br/>
    Bean test1 Message :${test1.message}
</h1>
<jsp:setProperty name="test1" property="message" value="Changed Value"></jsp:setProperty>
<h1>    
    Bean test1 Changed Message :${test1.message}
</h1>
</body>
</html>