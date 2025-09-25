# Sistema de Login Seguro com Spring Boot, Thymeleaf e MongoDB

![Java](https://img.shields.io/badge/Java-17+-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-green)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-blue)

## 📄 Sobre o Projeto

Este projeto é um sistema de autenticação e autorização de usuários desenvolvido como atividade acadêmica. Foi construído de forma modular e genérica para servir como uma base robusta e segura para futuros projetos, como a implementação em um Projeto Final de Curso (PFC).

O sistema permite o cadastro completo de usuários, controle de acesso baseado em perfis (roles) e um fluxo de login e logout seguro. A configuração de ambiente é gerenciada de forma segura através de variáveis de ambiente com um arquivo `.env`.

---

## ✨ Funcionalidades

- **Cadastro de Usuários:** Formulário para registro de novos usuários com nome, e-mail, idade e senha.
- **Autenticação Segura:** Login utilizando e-mail e senha, com validação e criptografia de senhas (BCrypt).
- **Gerenciamento Seguro de Segredos:** Utilização de arquivo `.env` para carregar dados sensíveis, como a URL do banco de dados, sem expô-los no código-fonte.
- **Interface Reativa:** Páginas construídas com Thymeleaf, permitindo a exibição dinâmica de informações.

---

## 🚀 Tecnologias Utilizadas

- **Java 17:** Versão da linguagem utilizada no projeto.
- **Spring Boot:** Framework principal para a construção da aplicação.
- **Spring Security:** Gerenciamento de autenticação e autorização.
- **Spring Data MongoDB:** Integração e comunicação com o banco de dados MongoDB.
- **MongoDB Atlas:** Banco de dados NoSQL em nuvem para armazenamento das informações.
- **Thymeleaf:** Motor de templates para a construção das páginas HTML.
- **Dotenv Spring:** Biblioteca para carregar variáveis de ambiente a partir de um arquivo `.env`.
- **Maven:** Gerenciador de dependências e build do projeto.

---

## ⚙️ Como Executar o Projeto

Siga os passos abaixo para configurar e executar o projeto em sua máquina local.

### Pré-requisitos

- **JDK 17** ou superior.
- **Maven** 3.8 ou superior.
- **Git** instalado.
- Uma conta no **MongoDB Atlas** com um cluster criado.

### Passo a Passo

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/seu-usuario/seu-repositorio.git](https://github.com/seu-usuario/seu-repositorio.git)
    cd seu-repositorio
    ```

2.  **Crie o arquivo de ambiente `.env`:**
    - Na **raiz do projeto**, crie um arquivo chamado `.env`.
    - Dentro dele, adicione sua string de conexão do MongoDB Atlas, como no exemplo abaixo:
      ```
      MONGO_URI=mongodb+srv://<SEU_USUARIO>:<SUA_SENHA>@<SEU_CLUSTER>.mongodb.net/<NOME_DO_BANCO>?retryWrites=true&w=majority
      ```
    - **Importante:** O arquivo `.env` já está incluído no `.gitignore` e não deve ser enviado para o repositório.

3.  **Execute a aplicação:**
    - Pelo terminal, na raiz do projeto, execute o comando:
      ```bash
      ./mvnw spring-boot:run
      ```
    - A aplicação estará disponível em `http://localhost:8080`.

---

## 🏛️ Estrutura do Projeto

O projeto foi organizado nos seguintes pacotes para garantir a modularidade e a separação de responsabilidades:

- **`config`**: Contém as configurações do Spring Security.
- **`controller`**: Responsável por gerenciar as requisições web e retornar as views.
- **`model`**: Define as entidades do banco de dados (User, Role).
- **`repository`**: Interfaces para acesso e manipulação dos dados no MongoDB.
- **`service`**: Contém a lógica de negócio da aplicação, como o serviço de autenticação de usuários.
