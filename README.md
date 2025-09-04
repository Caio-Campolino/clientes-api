# Exercício Sistemas Distribuídos e Mobile - Cliente API

## Descrição
API REST para CRUD de clientes em memória com Spring Boot.

## Tecnologias
- Java 17
- Spring Boot 3.5.5
- Maven
- Lista em memória (`ArrayList`)
- CMD no Windows para execução

## Estrutura do projeto
clientes/
├─ src/
│ ├─ main/java/com/exercicio/clientes/
│ │ ├─ ClientesApplication.java
│ │ ├─ Cliente.java
│ │ └─ ClienteController.java
├─ pom.xml
└─ README.md

## Endpoints
| Método | URL             | Descrição                 |
|--------|----------------|---------------------------|
| GET    | /clientes       | Listar todos os clientes |
| POST   | /clientes       | Adicionar cliente        |
| GET    | /clientes/{cpf} | Buscar cliente pelo CPF  |
| DELETE | /clientes/{cpf} | Remover cliente pelo CPF |

## Exemplos de requisição
### POST
```json
{
  "cpf": "123",
  "nome": "João",
  "fone": "9999-8888"
}
```

### GET - Cliente específico
```bash
curl -i http://localhost:8080/clientes/123
```

### GET - Lista de clientes
```bash
curl -i http://localhost:8080/clientes
```

### DELETE
```bash
curl -i -X DELETE http://localhost:8080/clientes/123
```

## Como executar
1. Abra o CMD na pasta do projeto.
2. Rode:
```cmd
.\mvnw.cmd spring-boot:run
```
3. A API estará disponível em: `http://localhost:8080/clientes`

## Observações
- Todos os dados são temporários e se perdem ao reiniciar a aplicação.
- Não há autenticação; a API é de uso acadêmico para demonstração de CRUD em memória.

## Gerar JAR executável (opcional)
```cmd
.\mvnw.cmd clean package
java -jar target/clientes-0.0.1-SNAPSHOT.jar
```

