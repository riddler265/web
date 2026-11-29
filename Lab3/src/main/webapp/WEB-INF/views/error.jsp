<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="base" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ошибка</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Kelly+Slab&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${base}/styles/index.css">
    <link rel="stylesheet" href="${base}/styles/error.css">
</head>
<body class="page">
<main class="card">
    <p class="error-code"><c:out value="${requestScope['jakarta.servlet.error.status_code']}"/></p>
    <h2>Что-то пошло не так</h2>
    <p class="error-message">
        <c:out value="${requestScope['jakarta.servlet.error.message']}"/>
    </p>
    <a class="back-link" href="${base}/controller">Вернуться к форме</a>
</main>
</body>
</html>
