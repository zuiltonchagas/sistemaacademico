<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<header><h1>Sistema Acadêmico</h1></header>
<main>
    <h2>Login</h2>
    <% if (request.getAttribute("erro") != null) { %>
        <div class="alerta"><%= request.getAttribute("erro") %></div>
    <% } %>
    <form method="post" action="${pageContext.request.contextPath}/login">
        <div>
            <label for="usuario">Usuário</label>
            <input id="usuario" name="usuario" value="admin">
        </div>
        <div>
            <label for="senha">Senha</label>
            <input id="senha" name="senha" type="password" value="admin123">
        </div>
        <button type="submit">Entrar</button>
    </form>
</main>
</body>
</html>
