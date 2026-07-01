# POC Arquitetura Hexagonal - Microserviço Pessoa

Projeto: `br.com.droide.rvm.hexagonal.poc.pessoa`  
Java: 21  
Spring Boot: 4.0.5  
Banco: H2 (in-memory)  
Arquitetura: Hexagonal (Ports & Adapters)

## Endpoints principais

- `GET /api/pessoas` — Listar todas as pessoas
- `GET /api/pessoas/{cpf}` — Consultar pessoa por CPF
- `GET /api/pessoas/relatorio` — Relatório de pessoas
- `POST /api/pessoas` — Incluir pessoa
- `PUT /api/pessoas/{cpf}` — Alterar pessoa
- `DELETE /api/pessoas/{cpf}` — Excluir pessoa

## Rodando localmente

```bash
mvn spring-boot:run

Remove-Item -Recurse -Force "C:\Users\roger\.m2\repository\br\com\droide\rvm\hexagonal\poc\pessoa\0.0.1-SNAPSHOT"
Remove-Item -Recurse -Force "C:\Users\roger\.m2\repository"

mvn clean install
mvn clean install -U
