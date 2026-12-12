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
    <title>Вхід у систему (Варіант 14)</title>
</head>
<body>
    <h2>Авторизація користувача</h2>
    <form action="loginResult.jsp" method="post">
        <label for="login">Логін:</label><br>
        <input type="text" id="login" name="login" required><br><br>

        <label for="password">Пароль:</label><br>
        <input type="password" id="password" name="password" required><br><br>

        <input type="submit" value="Увійти">
    </form>
</body>
</html>
