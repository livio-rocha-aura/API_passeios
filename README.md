# API Passeios

Projeto da disciplina com uma **API de passeios turísticos em João Pessoa e região**, desenvolvida com **Spring Boot**.

## Visão geral

Esta API apresenta três rotas simples para demonstrar o funcionamento de endpoints HTTP com retorno em texto e JSON.

## Como rodar o projeto

Execute o comando abaixo na raiz do projeto:

```bash
./mvnw spring-boot:run
```

A aplicação será iniciada na porta **`8082`**.

Acesse:

```text
http://localhost:8082
```

## Rotas da API

| Método | Rota | O que devolve |
|---|---|---|
| `GET` | `/boas-vindas` | Uma mensagem de apresentação da API |
| `GET` | `/destaque` | Um passeio em destaque em formato JSON |
| `GET` | `/passeios` | Uma lista com os três passeios cadastrados |

### `GET /boas-vindas`

**Resposta:**

```text
API de passeios turísticos em João Pessoa e região
```

### `GET /destaque`

**Resposta:**

```json
{
  "nome": "Por do sol do Jacaré",
  "regiao": "Cabedelo - Praias",
  "minutos": 120,
  "valor": 80.0
}
```

### `GET /passeios`

**Resposta:**

```json
[
  {
    "nome": "coqueirinho",
    "regiao": "Litoral sul",
    "minutos": 240,
    "valor": 150.0
  },
  {
    "nome": "Farol do Cabo Branco",
    "regiao": "João Pessoa - Praias",
    "minutos": 120,
    "valor": 60.0
  },
  {
    "nome": "Por do sol do Jacaré",
    "regiao": "Cabedelo - Praias",
    "minutos": 120,
    "valor": 80.0
  }
]
```

## Prints das rotas no navegador

### Rota `/boas-vindas`
![Rota boas-vindas](assets/rota-boas-vindas.png)

### Rota `/destaque`
![Rota destaque](assets/rota-destaque.png)

### Rota `/passeios`
![Rota passeios](assets/rota-passeios.png)

## Tecnologias utilizadas

- Java 21+
- Spring Boot
- Maven
