<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Sucesso!</title>
    <style>
        body { font-family: sans-serif; color: #28a745; text-align: center; padding-top: 50px; }
        a { color: #007bff; }
    </style>
</head>
<body>
<h1>Formulário Enviado com Sucesso!</h1>
<%-- Usa Expression Language (EL) para pegar o atributo 'nomeUsuario' definido no Servlet --%>
<h2>Olá, ${nomeUsuario}!</h2>
<p>Seu cadastro foi recebido.</p>
<br>
<a href="index.html">Voltar ao formulário</a>
</body>
</html>