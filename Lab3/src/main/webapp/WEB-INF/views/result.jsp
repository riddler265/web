<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="base" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Результат проверки</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Kelly+Slab&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${base}/styles/index.css">
    <link rel="stylesheet" href="${base}/styles/result.css">
</head>
<body class="page">
<main class="card">
    <h1>Результат проверки</h1>

    <table class="result-table">
        <thead>
        <tr>
            <th>X</th>
            <th>Y</th>
            <th>R</th>
            <th>Время</th>
            <th>Время работы, нс</th>
        </tr>
        </thead>
        <tbody>
        <tr>
            <td>${result.x.toPlainString()}</td>
            <td>${result.y.toPlainString()}</td>
            <td>${result.r.toPlainString()}</td>
            <td id="result-time" data-iso="${result.time}">${result.time}</td>
            <td>${result.nanos}</td>
        </tr>
        </tbody>
    </table>

    <div class="verdict ${result.hit ? 'hit' : 'miss'}">
        ${result.hit ? 'Точка попала в область' : 'Точка не попала в область'}
    </div>

    <a class="back-link" href="${base}/controller">Новый запрос</a>
</main>

<script>
    const cell = document.getElementById('result-time');
    const iso = cell.getAttribute('data-iso');
    if (iso) {
        const d = new Date(iso);
        if (!isNaN(d.getTime())) {
            cell.textContent = new Intl.DateTimeFormat('ru-RU', {
                year: 'numeric', month: '2-digit', day: '2-digit',
                hour: '2-digit', minute: '2-digit', second: '2-digit'
            }).format(d);
        }
    }
</script>
</body>
</html>
