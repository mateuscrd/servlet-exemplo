<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- Importa a biblioteca JSTL Core para usar o forEach --%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Erro de Validação</title>
    <style>
        body { font-family: sans-serif; color: #dc3545; }
        .container { border: 1px solid #dc3545; padding: 20px; margin: 2em; }
        ul { list-style-type: none; padding: 0; }
        li { margin-bottom: 10px; }
        a { color: #007bff; }
    </style>
</head>
<body>
<div class="container">
    <h1>Ocorreram Erros de Validação</h1>
    <p>Por favor, corrija os seguintes problemas:</p>
    <ul>
        <%-- Itera sobre a 'listaErros' definida no Servlet e exibe cada erro --%>
        <c:forEach var="erro" items="${listaErros}">
            <li>- ${erro}</li>
        </c:forEach>
    </ul>
    <br>
    <a href="index.html">Tentar Novamente</a>
</div>
</body>
</html>