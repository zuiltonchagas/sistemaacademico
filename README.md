# Etapa 6 — CRUD completo

    ## Objetivo da etapa
    Implementar cadastro, listagem, edição, exclusão e pesquisa de alunos com Servlets, JSP, JDBC e DAO.

    ## Conceitos trabalhados
    - PostgreSQL com Docker
- JDBC
- ConnectionFactory
- DAO
- CRUD
- Servlet + JSP + banco

    ## Como executar

    ```bash
    docker compose up --build
    ```

    Acesse:

    ```text
    http://localhost:8080
    ```

    Para parar e remover os contêineres:

    ```bash
    docker compose down
    ```

    Para remover volumes do banco, quando houver banco de dados:

    ```bash
    docker compose down -v
    ```

    Login padrão, nas etapas com autenticação: `admin` / `admin123`.

    ## Atividade sugerida
    1. Execute o projeto.
    2. Leia o código-fonte da etapa.
    3. Identifique o que mudou em relação à etapa anterior.
    4. Faça uma pequena alteração e teste novamente.
