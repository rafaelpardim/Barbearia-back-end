# Barbearia API - Spring Boot

Back-end para app de agendamento de barbearia.

## Tecnologias
- Java 17
- Spring Boot
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL
- Maven

## Como rodar

1. Subir PostgreSQL:
```bash
docker compose up -d
```

2. Rodar a API:
```bash
mvn spring-boot:run
```

3. Testar saúde:
```bash
GET http://localhost:8080/health
```

## Criar usuário
```http
POST /usuarios
Content-Type: application/json

{
  "nome": "Admin",
  "email": "admin@barbearia.com",
  "senha": "12345678",
  "telefone": "34999999999",
  "perfil": "ADMIN"
}
```

## Login
```http
POST /auth/login
Content-Type: application/json

{
  "email": "admin@barbearia.com",
  "senha": "12345678"
}
```

Use o token retornado em:
```text
Authorization: Bearer SEU_TOKEN
```

## Criar serviço
```http
POST /servicos
Authorization: Bearer SEU_TOKEN
Content-Type: application/json

{
  "nome": "Corte masculino",
  "descricao": "Corte tradicional ou degradê",
  "valor": 40.00,
  "duracaoMinutos": 30
}
```

## Criar cliente
```http
POST /usuarios
Content-Type: application/json

{
  "nome": "Rafael Cliente",
  "email": "cliente@email.com",
  "senha": "12345678",
  "telefone": "34999999999",
  "perfil": "CLIENTE"
}
```

## Criar barbeiro
```http
POST /usuarios
Content-Type: application/json

{
  "nome": "João Barbeiro",
  "email": "barbeiro@email.com",
  "senha": "12345678",
  "telefone": "34988888888",
  "perfil": "BARBEIRO"
}
```

## Criar agendamento
```http
POST /agendamentos
Authorization: Bearer SEU_TOKEN
Content-Type: application/json

{
  "clienteId": 1,
  "barbeiroId": 1,
  "servicoId": 1,
  "dataAgendamento": "2026-05-10",
  "horaInicio": "14:00:00",
  "observacao": "Cliente prefere corte degradê"
}
```
