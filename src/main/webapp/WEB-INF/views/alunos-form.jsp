<%@ page import="java.util.List" %>
<%@ page import="br.edu.ifto.web.model.Aluno" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Aluno aluno = (Aluno) request.getAttribute("aluno");
    if (aluno == null) aluno = new Aluno();
    List<String> erros = (List<String>) request.getAttribute("erros");
%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Formulário de Aluno</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<header><h1>Sistema Acadêmico</h1></header>
<main>
    <h2><%= aluno.getId() == null ? "Novo aluno" : "Editar aluno" %></h2>

    <% if (erros != null && !erros.isEmpty()) { %>
        <div class="alerta">
            <strong>Corrija os problemas:</strong>
            <ul>
            <% for (String erro : erros) { %>
                <li><%= erro %></li>
            <% } %>
            </ul>
        </div>
    <% } %>

    <form method="post" action="${pageContext.request.contextPath}/alunos">
        <input type="hidden" name="id" value="<%= aluno.getId() == null ? "" : aluno.getId() %>">
        <div>
            <label for="nome">Nome</label>
            <input id="nome" name="nome" value="<%= aluno.getNome() == null ? "" : aluno.getNome() %>">
        </div>
        <div>
            <label for="matricula">Matrícula</label>
            <input id="matricula" name="matricula" value="<%= aluno.getMatricula() == null ? "" : aluno.getMatricula() %>">
        </div>
        <div>
            <label for="email">E-mail</label>
            <input id="email" name="email" value="<%= aluno.getEmail() == null ? "" : aluno.getEmail() %>">
        </div>
        <div>
            <label for="curso">Curso</label>
            <input id="curso" name="curso" value="<%= aluno.getCurso() == null ? "Informática" : aluno.getCurso() %>">
        </div>
        <button type="submit">Salvar</button>
        <a href="${pageContext.request.contextPath}/alunos">Cancelar</a>
    </form>
</main>
</body>
</html>
