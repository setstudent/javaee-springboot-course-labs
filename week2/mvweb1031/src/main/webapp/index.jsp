<html>
<body>
<h2><%= "Hello World!" %></h2>
<%
   request.setAttribute("demo", "Hello World");
   request.setAttribute("demo", "changed");
   request.removeAttribute("demo");
%>
</body>
</html>
