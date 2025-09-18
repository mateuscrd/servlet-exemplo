# Exemplo de Servlet Básico com Validação

Este é um projeto simples que demonstra os conceitos fundamentais de Servlets (Jakarta EE) sem o uso de banco de dados.

A aplicação consiste em um formulário de saudação que captura um nome e um e-mail, realiza uma validação no lado do servidor e exibe uma página de sucesso ou de erro.

## Conceitos Demonstrados

- Ciclo Requisição -> Processamento -> Resposta.
- Diferença entre `doGet` e `doPost`.
- Validação de dados no servidor.
- Encaminhamento de requisições (`RequestDispatcher`).
- Mapeamento de Servlet com a anotação `@WebServlet`.
- Empacotamento de uma aplicação web em um arquivo `.war`.
- Uso de JSPs para visualização dinâmica com JSTL.

## Pré-requisitos

- **JDK 11** ou superior.
- **Apache Maven** 3.6 ou superior.
- Um contêiner de Servlets compatível com Jakarta EE 9+, como o **Apache Tomcat 10+** ou **Jetty 11+**.

## Como Compilar e Empacotar

1.  Clone este repositório ou crie os arquivos conforme a estrutura.
2.  Abra um terminal na raiz do projeto (onde o arquivo `pom.xml` está localizado).
3.  Execute o seguinte comando Maven:

    ```bash
    mvn clean package
    ```
4.  Após a compilação, um arquivo chamado `servlet-tde.war` será gerado no diretório `target/`.

## Como Executar no Apache Tomcat

1.  Inicie seu servidor Apache Tomcat 10+.
2.  Copie o arquivo `target/servlet-tde.war` para o diretório `webapps` da sua instalação do Tomcat.
3.  O Tomcat fará o deploy (instalação) da aplicação automaticamente.
4.  Acesse a aplicação no seu navegador através da URL:

    [http://localhost:8080/servlet-exemplo/](http://localhost:8080/servlet-exemplo/)

## Como a Aplicação Funciona

1.  Ao acessar a URL acima, o `index.html` é exibido.
2.  Preencha o formulário e clique em "Enviar".
3.  Os dados são enviados via `POST` para o `SaudacaoServlet` na rota `/saudacao`.
4.  O servlet valida os dados:
    - Se o nome tiver menos de 2 caracteres ou o e-mail for inválido, você será redirecionado para a página `erro.jsp` com as mensagens de erro.
    - Se os dados forem válidos, você será redirecionado para a página `sucesso.jsp` com uma mensagem de boas-vindas.