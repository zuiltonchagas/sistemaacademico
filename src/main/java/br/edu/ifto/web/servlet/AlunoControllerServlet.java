package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.AlunoDAO;
import br.edu.ifto.web.model.Aluno;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/alunos")
public class AlunoControllerServlet extends HttpServlet {

    private final AlunoDAO alunoDAO = new AlunoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String acao = valorOuPadrao(request.getParameter("acao"), "listar");

        try {
            switch (acao) {
                case "novo":
                    encaminhar(request, response, "/WEB-INF/views/alunos-form.jsp");
                    break;
                case "editar":
                    editar(request, response);
                    break;
                case "remover":
                    remover(request, response);
                    break;
                default:
                    listar(request, response);
                    break;
            }
        } catch (RuntimeException e) {
            request.setAttribute("erro", e.getMessage());
            listar(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        salvar(request, response);
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String filtro = request.getParameter("filtro");
        request.setAttribute("alunos", alunoDAO.listarPorNome(filtro));
        request.setAttribute("filtro", filtro);
        request.setAttribute("total", alunoDAO.contar());
        encaminhar(request, response, "/WEB-INF/views/alunos-lista.jsp");
    }

    private void editar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.valueOf(request.getParameter("id"));
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno == null) {
            request.setAttribute("erro", "Aluno não encontrado.");
            listar(request, response);
            return;
        }
        request.setAttribute("aluno", aluno);
        encaminhar(request, response, "/WEB-INF/views/alunos-form.jsp");
    }

    private void remover(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Long id = Long.valueOf(request.getParameter("id"));
        alunoDAO.remover(id);
        response.sendRedirect(request.getContextPath() + "/alunos");
    }

    private void salvar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Aluno aluno = preencherAluno(request);
        List<String> erros = validar(aluno);

        if (!erros.isEmpty()) {
            request.setAttribute("erros", erros);
            request.setAttribute("aluno", aluno);
            encaminhar(request, response, "/WEB-INF/views/alunos-form.jsp");
            return;
        }

        if (aluno.getId() == null) {
            alunoDAO.adicionar(aluno);
        } else {
            alunoDAO.atualizar(aluno);
        }
        response.sendRedirect(request.getContextPath() + "/alunos");
    }

    private Aluno preencherAluno(HttpServletRequest request) {
        Aluno aluno = new Aluno();
        String id = request.getParameter("id");
        if (id != null && !id.isBlank()) {
            aluno.setId(Long.valueOf(id));
        }
        aluno.setNome(request.getParameter("nome"));
        aluno.setMatricula(request.getParameter("matricula"));
        aluno.setEmail(request.getParameter("email"));
        aluno.setCurso(request.getParameter("curso"));
        return aluno;
    }

    private List<String> validar(Aluno aluno) {
        List<String> erros = new ArrayList<>();
        if (aluno.getNome() == null || aluno.getNome().isBlank()) erros.add("Nome é obrigatório.");
        if (aluno.getMatricula() == null || aluno.getMatricula().isBlank()) erros.add("Matrícula é obrigatória.");
        if (aluno.getEmail() == null || aluno.getEmail().isBlank()) erros.add("E-mail é obrigatório.");
        if (aluno.getCurso() == null || aluno.getCurso().isBlank()) erros.add("Curso é obrigatório.");
        return erros;
    }

    private void encaminhar(HttpServletRequest request, HttpServletResponse response, String caminho)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher(caminho);
        dispatcher.forward(request, response);
    }

    private String valorOuPadrao(String valor, String padrao) {
        return valor == null || valor.isBlank() ? padrao : valor;
    }
}
