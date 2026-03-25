<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<form action="<%= request.getContextPath() %>/register" method="post">

Name:
<input type="text" name="name" required>

Email:
<input type="email" name="email" required>

Password:
<input type="password" name="password" required>

<button type="submit">Register</button>

</form>

<a href="<%= request.getContextPath() %>/login.jsp">Back to Login</a>