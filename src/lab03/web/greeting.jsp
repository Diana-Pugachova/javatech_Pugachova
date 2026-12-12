<%--
  Created by IntelliJ IDEA.
  User: diana
  Date: 12.12.2026
  Time: 20:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
 <title>Привітання</title>
</head>
<body>
 <%
 String name = request.getParameter("name");
 if (name != null && !name.isEmpty()) {
 %>
 <h1>Привіт, <%= name %>!</h1>
 <%
 } else {
 %>
 <p>Будь ласка, введіть ім'я.</p>
 <%
 }
 %>
 <p><a href="form.jsp">Повернутися до форми</a></p>
</body>
</html>
