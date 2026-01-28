<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Результат</title>
</head>
<body>
<h1>${sessionScope.result}</h1>

<a href="hello">Начать заново</a>

<hr>

<h3>Статистика сессии</h3>
<p>ID сессии: ${pageContext.session.id}</p>

<%
    // Получаем время создания сессии
    long creationTime = session.getCreationTime();
    java.util.Date date = new java.util.Date(creationTime);
    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
%>

<p>Время создания: <%= sdf.format(date) %></p>
<p>Последний доступ: <%= sdf.format(new java.util.Date(session.getLastAccessedTime())) %></p>
<p>Макс. интервал бездействия: <%= session.getMaxInactiveInterval() %> секунд</p>
</body>
</html>