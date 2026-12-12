<%--
  Created by IntelliJ IDEA.
  User: diana
  Date: 12.12.2026
  Time: 20:42
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Введені дані (Варіант 14)</title>
</head>
<body>
<%
    request.setCharacterEncoding("UTF-8");
    String login = request.getParameter("login");
    String password = request.getParameter("password");
%>
    <h2>Результат введення даних:</h2>
    <%
        if (login != null && !login.isEmpty() && password != null && !password.isEmpty()) {
    %>
        <p><strong>Логін:</strong> <%= login %></p>
        <p><strong>Пароль:</strong> <%= password %></p>
    <%
        } else {
    %>
        <p>Будь ласка, заповніть обидва поля.</p>
    <%
        }
    %>
    <p><a href="login.jsp">Повернутися до форми</a></p>
</body>
</html>
