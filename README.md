# Java + PostgreSQL com JDBC e padrão DAO
 
Projeto de estudo que implementa manualmente a camada de acesso a dados de uma aplicação Java, sem frameworks de ORM. Comecei usando JPA e fiz este projeto para entender na prática o trabalho de mapeamento objeto-relacional que ele faz por nós.
 
## O que o projeto faz
 
- CRUD de departamentos (`Department`) e vendedores (`Seller`)
- Busca de vendedores por departamento, usando `JOIN`
- Interfaces DAO separadas das implementações JDBC, criadas por uma `DaoFactory`
- Consultas parametrizadas com `PreparedStatement`
- Reaproveitamento do mesmo objeto `Department` entre vendedores de uma consulta
- Exceção própria (`DbException`) para erros de banco
 
## Tecnologias
 
Java, JDBC e PostgreSQL.
 
## Estrutura
 
```
application/     Program.java (testes pelo console)
BancoDB/         conexão e exceções
model/entities/  Department e Seller
model/dao/       interfaces e DaoFactory
model/dao/impl/  implementações JDBC
```
 
## Como executar
 
1. Crie o banco no PostgreSQL e as tabelas:
 
```sql
CREATE TABLE department (
    Id SERIAL PRIMARY KEY,
    Name VARCHAR(60) NOT NULL
);
 
CREATE TABLE seller (
    Id SERIAL PRIMARY KEY,
    Name VARCHAR(60) NOT NULL,
    Email VARCHAR(100) NOT NULL,
    BirthDate DATE NOT NULL,
    BaseSalary DOUBLE PRECISION NOT NULL,
    DepartmentId INTEGER NOT NULL REFERENCES department (Id)
);
```
 
2. Crie o arquivo `db.properties` na raiz do projeto (não envie para o GitHub):
 
```properties
dburl=jdbc:postgresql://localhost:5432/nome_do_banco
user=seu_usuario
password=sua_senha
```
 
3. Adicione o driver JDBC do PostgreSQL ao projeto e execute `application.Program`.
 
Os testes de `Seller` estão comentados no `Program.java`. Os de `Department` inserem, alteram e excluem registros, então use um banco de testes.
 
