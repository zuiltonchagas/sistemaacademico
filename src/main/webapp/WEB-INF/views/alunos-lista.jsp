<%@ page import="java.util.List" %>
<%@ page import="br.edu.ifto.web.model.Aluno" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    List<Aluno> alunos = (List<Aluno>) request.getAttribute("alunos");
    String filtro = (String) request.getAttribute("filtro");
%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Alunos</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<header><h1>Sistema Acadêmico</h1></header>
<main>
    <h2>Alunos cadastrados</h2>
    <nav>
        <a class="btn" href="${pageContext.request.contextPath}/alunos?acao=novo">Novo aluno</a>
        <a class="btn secundario" href="${pageContext.request.contextPath}/">Início</a>
    </nav>

    <% if (request.getAttribute("erro") != null) { %>
        <div class="alerta"><%= request.getAttribute("erro") %></div>
    <% } %>

    <form method="get" action="${pageContext.request.contextPath}/alunos">
        <input type="hidden" name="acao" value="listar">
        <label for="filtro">Pesquisar por nome</label>
        <input id="filtro" name="filtro" value="<%= filtro == null ? "" : filtro %>">
        <button type="submit">Pesquisar</button>
    </form>

    <table>
        <thead>
        <tr>
            <th>ID</th><th>Nome</th><th>Matrícula</th><th>E-mail</th><th>Curso</th><th>Ações</th>
        </tr>
        </thead>
        <tbody>
        <% if (alunos != null && !alunos.isEmpty()) { %>
            <% for (Aluno aluno : alunos) { %>
                <tr>
                    <td><%= aluno.getId() %></td>
                    <td><%= aluno.getNome() %></td>
                    <td><%= aluno.getMatricula() %></td>
                    <td><%= aluno.getEmail() %></td>
                    <td><%= aluno.getCurso() %></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/alunos?acao=editar&id=<%= aluno.getId() %>">Editar</a> |
                        <a href="${pageContext.request.contextPath}/alunos?acao=remover&id=<%= aluno.getId() %>" onclick="return confirm('Remover aluno?')">Remover</a>
                    </td>
                </tr>
            <% } %>
        <% } else { %>
            <tr><td colspan="6">Nenhum aluno encontrado.</td></tr>
        <% } %>
        </tbody>
    </table>
</main>
</body>
</html>
