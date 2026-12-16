# Encurtador de URL

[English](README.md) | **Português**

API REST que gera URLs curtas e redireciona para a URL original.

**Tecnologias:** Java 25, Spring Boot, PostgreSQL, Redis e Docker Compose.

## Arquitetura

![System design do encurtador de URL](docs/system-design.pt-BR.svg)

### Criar uma URL curta (POST)

1. O client envia a URL original.
2. O gateway encaminha para a aplicação, que valida a URL.
3. A aplicação salva a URL no banco ou reaproveita o registro, se ela já existir.
4. O `id` é convertido para Base62 e a URL curta é devolvida com `201`.

### Redirecionar (GET)

1. O client acessa `/{code}`.
2. O gateway encaminha para a aplicação.
3. A aplicação procura o `code` no Redis. Se encontrar, vai direto para o passo 6.
4. Se não encontrar, converte o `code` de volta para `id` e busca no banco. Se não existir, responde `404`.
5. Salva a URL original no Redis por 1 hora.
6. Responde `302` com a URL original.

## Modelo de dados

Tabela `urls`:

| Coluna | Descrição |
|---|---|
| `id` | Chave primária, sequencial |
| `original_url` | Até 2048 caracteres, única |

A URL curta não é armazenada, porque o `code` é calculado a partir do `id`.

## Como executar

Requisitos: Java 25 e Docker.

```bash
docker compose up -d
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080`. Para testar:

```bash
curl -X POST http://localhost:8080/v1/urls \
  -H 'Content-Type: application/json' \
  -d '{"originalUrl": "https://www.google.com"}'
```

A documentação da API (Swagger UI) fica em `http://localhost:8080/swagger-ui.html`.

Há também uma coleção do Postman em [`postman_collection.json`](postman_collection.json).
