# Ponto Funcionários (Sistema de Ponto)

Um sistema abrangente de controle de ponto para funcionários e administradores, com uma interface web moderna e um backend robusto.

## 🚀 Tecnologias

Este projeto foi construído utilizando as seguintes tecnologias:

### Backend
-   **Java 17**
-   **Spring Boot 3** (Web, Data JPA, Validation)
-   **PostgreSQL** (Banco de Dados)
-   **Lombok**
-   **Maven**

### Frontend
-   **Angular 17** (Componentes Standalone)
-   **Tailwind CSS** (Estilização)
-   **TypeScript**

### Infraestrutura
-   **Docker** & **Docker Compose**

## 🛠️ Como Funciona

O sistema foi projetado com dois papéis principais: **Funcionário** e **Administrador**.

### 1. Funcionário
-   **Login**: Acesso ao "Painel do Funcionário".
-   **Registrar Entrada/Saída**: Registra os horários de início e fim dos turnos de trabalho.
-   **Status**: Visualiza o status atual de trabalho (Trabalhando/Não Trabalhando) e a duração do último turno.
-   **Histórico**: Visualiza o histórico pessoal de trabalho (implementado no backend, visualizável pelo admin).

### 2. Administrador
-   **Login**: Acesso ao "Painel do Administrador".
-   **Monitoramento**: Visualiza os registros de ponto de todos os funcionários.
-   **Filtragem**: Filtra registros pelo nome do funcionário.
-   **Paginação**: Navega através de grandes conjuntos de registros.

### Segurança e Localização
-   **RBAC**: As rotas são protegidas por Controle de Acesso Baseado em Função. Funcionários não podem acessar páginas de Admin.
-   **Localização**: Toda a interface frontend e mensagens de erro do backend estão traduzidas para Português (pt-BR).

## 🐳 Como Executar com Docker

Pré-requisitos: Docker e Docker Compose instalados.

1.  **Clone o repositório** (se ainda não o fez).
2.  **Navegue até a raiz do projeto**.
3.  **Execute a aplicação**:
    ```bash
    docker-compose up --build
    ```
    Este comando irá:
    -   Iniciar o container do banco de dados PostgreSQL.
    -   Construir e iniciar o container do Backend (porta 8080).
    -   Construir e iniciar o container do Frontend (porta 4200).

4.  **Acesse a aplicação**:
    Abra seu navegador e vá para [http://localhost:4200](http://localhost:4200).

## 🔑 Como Fazer Login

O sistema vem pré-configurado com dois usuários padrão para testes:

### Usuário Administrador
-   **Email**: `admin@exemplo.com`
-   **Senha**: `admin123`
-   **Função**: ADMIN

### Usuário Funcionário
-   **Email**: `func@exemplo.com`
-   **Senha**: `func123`
-   **Função**: EMPLOYEE

