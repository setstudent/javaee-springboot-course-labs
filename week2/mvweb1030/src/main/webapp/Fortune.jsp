<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<jsp:useBean id="Fortune" class="domain.GuessGameLogic" scope="session">
     <% Fortune.initialize(1 , 10); %>
</jsp:useBean>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Guess Jsp</title>
</head>
<body>
 <%
	String guess = request.getParameter("number");
	int guessNum = Integer.parseInt(guess);
	if (Fortune.isCorrectGuess(guessNum)) {
	     session.invalidate();
	%><jsp:forward page="bingo.jsp" /><%
	} else {
	  int remainder = Fortune.getRemainder();
	  if (remainder > 0) {
	    %>The number <%=guess%> is not correct.</br>
    	    You still have <%=remainder%> chances.</br>
            <%= Fortune.getHint() %> <br/>
    	    <a href="guess.html">Try again</a><%
	  } else {
	    session.invalidate();
	    %><jsp:forward page="guess.html" /><%
	  }
	}
    %>


</body>
</html>