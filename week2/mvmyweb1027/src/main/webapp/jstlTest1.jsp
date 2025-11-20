<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSTL Loop</title>
</head>
<body>
        <UL>            
            <c:forEach var="i" begin="1" end="10">
                <li>
                    <c:out value="${i}"/>
                    <c:if test="${i > 7}">
                        (greater than 7)
                    </c:if>
                 </li>
            </c:forEach>
        </UL>
        <ul>
          <%
             for(int j=1;j<=10;j++){
          %>
          <li>
        	  <%    
        	     out.print(j);
        	     if(j>7){
        	    	    out.print(" greater than 7");
        	     }%>
        	  </li>
         <%
           }
         %>
       </ul>
</body>
</html>