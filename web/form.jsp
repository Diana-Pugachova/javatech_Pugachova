<%--
  Created by IntelliJ IDEA.
  User: diana
  Date: 12.12.2026
  Time: 20:26
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
 <title>Форма введення імені</title>
</head>
<body>
 <h2>Введіть своє ім'я:</h2>
 <form action="greeting.jsp" method="post">
  <label for="name">Ім'я:</label>
  <input type="text" id="name" name="name"><br><br>
  <input type="submit" value="Привітати">
  </form>
 </body>
 </html>
