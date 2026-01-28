<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Quest(начало)</title>
</head>
<body>
<h1>Жизненный квест</h1>


<h2>Пролог</h2>
<p>Привет, ты потратил несколько лет на обучение в ВУЗе и стал задумываться</p>
<p>о выборе будущей профессии.</p>


<!-- Заголовок страницы -->
<h1>Добро пожаловать в квест</h1>
<p>Ты стоишь на пороге во взрослую жизнь и тебе предстоит выбор кем стать по профессии. Принять вызов ?</p>


<p>Ваше имя ?</p>

<form action="start" method="post">
    <!-- Кнопки для выбора ответа --->
    <label for="playerName">"Представьтесь:"</label><br>
    <input type="text" id="playerName" name="playerName"
           placeholder="Введите Ваше имя" required
           value="${sesion.playerName != null ? sessionScope.playerName : ''}"><br><br>
    <button type="submit">Начать квест</button>

</form>



</body>
</html>