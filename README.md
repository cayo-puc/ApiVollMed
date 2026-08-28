# Voll Med API 

API REST desenvolvida em **Java com Spring Boot** para gerenciamento de médicos e pacientes de uma clínica médica.

O projeto permite cadastrar, listar, atualizar e desativar médicos e pacientes, utilizando persistência em banco de dados MySQL, validação de dados e migrations para controle da estrutura do banco.

## Tecnologias

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Flyway
- Bean Validation
- Lombok
- Maven

## Funcionalidades

### Médicos

- Cadastro de médicos
- Listagem paginada de médicos ativos
- Atualização de informações
- Exclusão lógica (soft delete)
- Associação de especialidade e endereço

### Pacientes

- Cadastro de pacientes
- Listagem paginada de pacientes ativos
- Atualização de informações
- Exclusão lógica (soft delete)
- Armazenamento de dados pessoais e endereço

## Estrutura do projeto

O projeto utiliza separação de responsabilidades entre diferentes camadas:

```text
src/main/java/med/voll/api
│
├── controller/
│   ├── MedicoController.java
│   └── PacienteController.java
│
├── DTO/
│   ├── MedicoDTO.java
│   ├── PacienteDTO.java
│   ├── AtualizarMedicoDTO.java
│   ├── AtualizarPacienteDTO.java
│   ├── ListagemMedicoDTO.java
│   ├── ListagemPacienteDTO.java
│   └── EnderecoDTO.java
│
├── model/
│   ├── Medico.java
│   ├── Paciente.java
│   ├── Endereco.java
│   └── EspecialidadeENUM.java
│
├── Repository/
│   ├── MedicoRepository.java
│   └── PacientesRepository.java
│
└── ApiApplication.java
```

## Endpoints

### Médicos

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/medicos` | Cadastra um novo médico |
| `GET` | `/medicos` | Lista os médicos ativos |
| `PUT` | `/medicos` | Atualiza os dados de um médico |
| `DELETE` | `/medicos/{id}` | Desativa um médico |

### Pacientes

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/pacientes` | Cadastra um novo paciente |
| `GET` | `/pacientes` | Lista os pacientes ativos |
| `PUT` | `/pacientes` | Atualiza os dados de um paciente |
| `DELETE` | `/pacientes/{id}` | Desativa um paciente |

## Paginação

As listagens de médicos e pacientes utilizam paginação através do Spring Data.

Exemplo:

```http
GET /medicos?size=10&page=0
```

Também é possível utilizar os parâmetros de paginação e ordenação disponibilizados pelo Spring.

## Exclusão lógica

A remoção de médicos e pacientes utiliza **soft delete**.

Ao realizar uma requisição `DELETE`, o registro não é removido fisicamente do banco de dados. O campo `ativo` é alterado para `false`.

Dessa forma, os dados permanecem armazenados, mas deixam de aparecer nas consultas de registros ativos.

## Banco de dados

O projeto utiliza **MySQL** como banco de dados relacional.

A evolução da estrutura do banco é controlada através do **Flyway**, utilizando migrations SQL localizadas em:

```text
src/main/resources/db/migration
```

As migrations incluem a criação das tabelas de médicos e pacientes e alterações posteriores na estrutura do banco.

## Configuração

Para executar o projeto localmente, é necessário possuir:

- Java 17 ou superior
- MySQL
- Maven ou utilizar o Maven Wrapper incluído no projeto

Configure o acesso ao banco de dados no arquivo:

```text
src/main/resources/application.properties
```

Exemplo de configuração:

```properties
spring.datasource.url=jdbc:mysql://localhost/vollmed_api
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

> Não publique senhas ou outras credenciais reais no repositório.

## Compilação

Clone o repositório:

```bash
git clone https://github.com/cayo-puc/ApiVollMed.git
```

Entre na pasta:

```bash
cd ApiVollMed
```

### Linux / macOS

```bash
./mvnw spring-boot:run
```

### Windows

```bash
mvnw.cmd spring-boot:run
```

Após a inicialização, a API estará disponível, por padrão, em:

```text
http://localhost:8080
```

## Testes

As requisições podem ser realizadas utilizando ferramentas como **Postman** ou **Insomnia**.

Exemplo de cadastro de médico:

```http
POST /medicos
Content-Type: application/json
```

```json
{
  "nome": "João da Silva",
  "email": "joao@email.com",
  "crm": "123456",
  "telefone": "31999999999",
  "especialidade": "CARDIOLOGIA",
  "endereco": {
    "logradouro": "Rua das Flores",
    "bairro": "Centro",
    "cep": "30100000",
    "cidade": "Belo Horizonte",
    "uf": "MG",
    "numero": "100",
    "complemento": "Sala 10"
  }
}
```

## Conceitos aplicados

Durante o desenvolvimento do projeto foram aplicados conceitos como:

- Programação Orientada a Objetos (POO)
- API REST
- Injeção de dependências
- Repository Pattern
- DTOs (Data Transfer Objects)
- Persistência com JPA/Hibernate
- Validação de dados
- Paginação
- Transações
- Migrations de banco de dados
- Exclusão lógica (soft delete)
- Separação de responsabilidades

## Sobre o projeto

O projeto foi desenvolvido como parte dos meus estudos de **Java e Spring Boot**, com o objetivo de colocar em prática conceitos relacionados ao desenvolvimento de APIs REST, persistência de dados e boas práticas de desenvolvimento back-end.

## Autor

**Caio Santos Borges**

Engenharia de Software — PUC Minas

- GitHub: `cayo-puc`
