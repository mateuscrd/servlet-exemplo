package br.com.exemplo.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@WebServlet("/saudacao")
public class SaudacaoServlet extends HttpServlet {

    // Regex simples para validação de email
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$"
    );

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Se alguém tentar acessar a URL diretamente via GET, redirecionamos para o formulário
        resp.sendRedirect("index.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. OBTENÇÃO DOS DADOS DA REQUISIÇÃO
        request.setCharacterEncoding("UTF-8"); // Garante o encoding correto
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");

        // 2. PROCESSAMENTO (VALIDAÇÃO)
        List<String> erros = new ArrayList<>();
        if (nome == null || nome.trim().length() < 2) {
            erros.add("O campo 'nome' é obrigatório e deve ter no mínimo 2 caracteres.");
        }
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            erros.add("O campo 'email' é obrigatório e deve ser um endereço válido.");
        }

        // 3. GERAÇÃO DA RESPOSTA (ENCAMINHAMENTO)
        if (erros.isEmpty()) {
            // Sucesso: encaminha para a página de sucesso
            request.setAttribute("nomeUsuario", nome); // Passa o nome para o JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("/sucesso.jsp");
            dispatcher.forward(request, response);
        } else {
            // Erro: encaminha para a página de erro
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // Define o Status HTTP 400
            request.setAttribute("listaErros", erros); // Passa a lista de erros para o JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("/erro.jsp");
            dispatcher.forward(request, response);
        }
    }
}