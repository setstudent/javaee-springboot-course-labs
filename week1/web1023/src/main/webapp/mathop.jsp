<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>OP Jsp page</title>
</head>
<body>
<%
String n1=request.getParameter("no1");
String n2=request.getParameter("no2");
int v1=Integer.parseInt(n1);
int v2=Integer.parseInt(n2);
String op=request.getParameter("submit");
String msg="";
switch(op) {
	case "add":
		msg="<h1> + op result :"+(v1+v2)+"</h1>";break;
	case "substract":
		msg="<h1> - op result :"+(v1-v2)+"</h1>";break;
	case "multiply":
		msg="<h1> * op result :"+(v1*v2)+"</h1>";break;
	case "divide":
		msg="<h1> / op result :"+(1.0*v1/v2)+"</h1>";break;
    default:
	    msg="unknown op  : "+op;
	
}
out.print(msg);
%>
</body>
</html>