<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Rokor-main
  Date: 23.12.2025
  Time: 16:08
  To change this template use File | Settings | File Templates.
--%>
<html>
<head>
    <title>Квест</title>
</head>
<body>

<h1>Квест</h1>

<div>
    <p>Игрок : ${sessionScope.playerName}</p>
    <p>Сыграно игр: ${sessionScope.gamesPlayed != null ? sessionScope.gamesPlayed : 0}</p>
</div>

<hr>
<h2>${step.text}</h2>
<c:choose>

    <c:when test="${not empty step.option1}">
        <form action="game" method="post">
            <input type="hidden" name="currentStep" value="${step.id}">
            <p>
                <input type="radio" name="answer" value="1" required>
                    ${step.option1}
            </p>

            <p>
                <input type="radio" name="answer" value="2" required>
                    ${step.option2}
            </p>

            <button type="submit">Ответить</button>

        </form>
    </c:when>

    <c:otherwise>
        <h3>${step.text}</h3>
        <p>
            <a href="game?step=start">Играть снова</a>
            <a href="start">Начать с начала</a>
        </p>
    </c:otherwise>

</c:choose>

<hr>
<div></div>
<p>ID: сессии: ${pageContext.session.id}</p>
<p>Текущий шаг: ${step.id}</p>
</body>
</html>
