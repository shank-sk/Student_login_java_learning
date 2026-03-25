<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
String error = (String) request.getAttribute("error");
%>

<form action="<%= request.getContextPath() %>/login" method="post">

<% if (error != null) { %>
<p style="color:red;"><%= error %></p>
<% } %>

Email:
<input type="email" name="email" required>

Password:
<input type="password" name="password" required>

<button type="submit">Login</button>

</form>

<a href="<%= request.getContextPath() %>/register.jsp">Register</a>