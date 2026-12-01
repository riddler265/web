<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:useBean id="resultsBean" class="lab3.ResultsBean" scope="session"/>
<c:set var="base" value="${pageContext.request.contextPath}"/>
<c:set var="rRows" value="${[['1', '2', '3'], ['4', '5']]}"/>
<c:set var="xValues" value="${['-2', '-1.5', '-1', '-0.5', '0', '0.5', '1', '1.5', '2']}"/>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Лабораторная работа №3</title>
    <link href="${base}/styles/index.css" rel="stylesheet" type="text/css" />
    <link href="https://fonts.googleapis.com/css2?family=Overpass:wght@100..900&display=swap" rel="stylesheet">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Kelly+Slab&display=swap" rel="stylesheet">
</head>
<body>
    <table cellspacing="10">
        <thead>
            <tr>
                <td colspan="3">
                    <h1>Копылов Егор Вадимович</h1>
                    <h2>P3208 Вариант: 663247</h2>
                </td>
            </tr>
        </thead>
        <tbody>
            <tr id="canvas">
                <td colspan="3">
                    <canvas id="coordinatePlane" class="coordinatePlane" width="1000" height="1000"></canvas>
                </td>
            </tr>
            <tr id="logger">
                <td colspan="3"><p>...</p></td>
            </tr>
            <tr id="sform">
                <td id="SectionParametrR" rowspan="2">
                    <form id="form" method="get" action="${base}/controller"></form>
                    <legend>Параметр R</legend>
                    <c:forEach var="row" items="${rRows}">
                        <div>
                            <c:forEach var="r" items="${row}">
                                <div class="button">
                                    <label for="${r}R">${r}</label>
                                    <input type="radio" name="R" id="${r}R" value="${r}" form="form"
                                           ${param.R == r ? 'checked' : ''} required>
                                </div>
                            </c:forEach>
                        </div>
                    </c:forEach>
                </td>
                <td id="SectionParametrX">
                    <label for="SelectParametrX">Параметр X</label>
                    <select id="SelectParametrX" name="X" form="form" required>
                        <c:forEach var="x" items="${xValues}">
                            <option value="${x}" ${param.X == x ? 'selected' : ''}>${x}</option>
                        </c:forEach>
                    </select>
                </td>
                <td id="SectionParametrY">
                    <label for="parametrY">Параметр Y</label>
                    <input type="text" id="parametrY" name="Y" placeholder="Введите Y (от -3 до 5)" value="1"
                           class="parametrYInput" inputmode="decimal" form="form" required>
                </td>
            </tr>
            <tr>
                <td id="SectionButton" colspan="2">
                    <div>
                        <button type="submit" id="shootButton" form="form">Выстрел</button>
                        <button type="button" id="clearButton" form="form">Очистка</button>
                    </div>
                </td>
            </tr>
            <tr id="footer">
                <td colspan="3" align="center">
                    <h2>Результаты</h2>
                    <table width="100%" border="1" cellspacing="0" cellpadding="10" id="hitRecordTable" class="hitRecordTable">
                        <thead id="HitRecordThead">
                            <tr>
                                <th>X</th><th>Y</th><th>R</th><th>Попадание</th><th>Время</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="res" items="${resultsBean.results}">
                                <tr>
                                    <td>${res.x.toPlainString()}</td>
                                    <td>${res.y.toPlainString()}</td>
                                    <td>${res.r.toPlainString()}</td>
                                    <td>${res.hit ? 'Попадание' : 'Мимо'}</td>
                                    <td class="time-cell" data-iso="${res.time}">${res.time}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </td>
            </tr>
        </tbody>
    </table>

    <script>
        // Данные для перерисовки графика после проверки
        window.CONTROLLER_URL = "${base}/controller";
        window.RESULTS = [
            <c:forEach var="res" items="${resultsBean.results}" varStatus="st">
            {x: ${res.x.toPlainString()}, y: ${res.y.toPlainString()}, r: ${res.r.toPlainString()}, hit: ${res.hit}}${st.last ? '' : ','}
            </c:forEach>
        ];
    </script>
    <script>
        document.querySelectorAll('.time-cell').forEach(function (cell) {
            var d = new Date(cell.getAttribute('data-iso'));
            if (!isNaN(d.getTime())) {
                cell.textContent = new Intl.DateTimeFormat('ru-RU', {
                    year: 'numeric', month: '2-digit', day: '2-digit',
                    hour: '2-digit', minute: '2-digit', second: '2-digit'
                }).format(d);
            }
        });
    </script>
    <script type="module" src="${base}/script/script.js"></script>
</body>
</html>
