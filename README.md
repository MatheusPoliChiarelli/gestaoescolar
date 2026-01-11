# Sistema de Gestão Escolar (API REST)

API desenvolvida em Java com Spring Boot para gerenciamento de alunos e professores. O sistema automatiza o cadastro de endereços integrando com a API do ViaCEP e possui validações de integridade de dados.

## Tecnologias Utilizadas

* **Java 17 ou superior** (Testado e compatível com **Java 25 LTS**)
* **Spring Boot 3** (Web, Data JPA, Validation)
* **Banco de Dados H2** (Em memória / In-memory)
* **OpenAPI / Swagger UI** (Documentação interativa)
* **Lombok** (Produtividade e redução de código)
* **ViaCEP API** (Integração externa REST)
* **JUnit 5 & Mockito** (Testes Unitários)

## Funcionalidades

### 1. Gestão de Pessoas (CRUD Completo)
* **Alunos e Professores:** Cadastro, Leitura, Atualização e Remoção.
* **Validações:** Campos obrigatórios e tratamento de duplicidade.
* **Regra de Negócio:** O sistema impede automaticamente o cadastro de dois usuários com o mesmo **CPF** ou **E-mail**, retornando erro `409 Conflict` com mensagem amigável.

### 2. Integração Automática de Endereço (ViaCEP)
* Ao cadastrar um Aluno ou Professor informando apenas o `CEP`, o sistema consome a API externa e preenche:
    * Logradouro (Rua/Av)
    * Bairro
    * Cidade
    * Estado

### 3. Tratamento de Exceções (Global Exception Handler)
* Interceptador global que captura erros do banco de dados e validações, retornando JSONs limpos e códigos HTTP adequados em vez de "stack traces" de erro.

---

## Como Executar o Projeto

### Pré-requisitos
* Java JDK instalado (Versão 17 a 25)
* Maven (Opcional, pois o projeto inclui o Wrapper)

### Passos
1.  Clone este repositório ou baixe os arquivos.
2.  Abra o terminal na pasta raiz do projeto.
3.  Execute o comando para iniciar:
    ```bash
    ./mvnw spring-boot:run
    ```
    *(No Windows PowerShell, use `.\mvnw spring-boot:run`)*

---

## Documentação e Testes (Swagger)

Com a aplicação rodando, acesse a interface visual para testar todos os endpoints sem precisar instalar nada:

**http://localhost:8080/swagger-ui/index.html**

### Endpoints Principais

| Recurso | Método | Endpoint | Descrição |
| :--- | :---: | :--- | :--- |
| **Alunos** | `GET` | `/api/alunos` | Lista todos os alunos |
| | `POST` | `/api/alunos` | Cria aluno (Busca endereço auto) |
| **Professores** | `GET` | `/api/professores` | Lista todos os professores |
| | `POST` | `/api/professores` | Cria professor (Busca endereço auto) |

---

## Testes Unitários

O projeto inclui testes automatizados para validar a regra de negócio principal (Integração do Service com o ViaCEP e Repository).

Para rodar os testes:
```bash
./mvnw test