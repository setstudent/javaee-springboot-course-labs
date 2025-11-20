<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="user"  class="model.LoginBean"  scope="session">
         <jsp:setProperty name="user" property="*" />
</jsp:useBean>
<h2>
    User Name is ${user.username}<p>
    Password is ${user.password}<p>
    Phone is ${user.phone}
</h2>
</body>
</html>