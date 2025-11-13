# API de Agência de Viagens

Este projeto é uma API RESTful desenvolvida em Java com Spring Boot para gerenciar destinos de viagem.

O objetivo principal é fornecer endpoints para operações de CRUD (Criar, Ler, Atualar, Excluir) e outras ações relacionadas a destinos, demonstrando a criação de uma API com separação de responsabilidades (Controladores e Serviços).

Este projeto não foca em integração com banco de dados (os dados são simulados em memória) ou segurança, mas sim na arquitetura da API.

---

### 🚀 Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3**
* **Maven:** Para gerenciamento de dependências e build do projeto.

---

### 📋 Funcionalidades Implementadas

A API implementa as seguintes operações para o gerenciamento de destinos de viagem:

* **Cadastrar Destino:** Adiciona um novo destino de viagem.
* **Listar Destinos:** Retorna a lista completa de destinos disponíveis.
* **Pesquisar Destinos:** Permite a busca de destinos por nome ou localização através de um termo único.
* **Visualizar Detalhes:** Exibe informações detalhadas de um destino específico.
* **Avaliar Destino:** Recebe uma nova nota (1-10) e recalcula a média de avaliação do destino.
* **Excluir Destino:** Remove um destino do sistema.

---

### 🔧 Endpoints da API

Abaixo estão os endpoints desenvolvidos e os métodos HTTP correspondentes.

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/destinos` | Cadastra um novo destino (envie o JSON no corpo). |
| `GET` | `/destinos` | Lista todos os destinos disponíveis. |
| `GET` | `/destinos/pesquisar` | Pesquisa destinos. Ex: `?termo=Brasil` |
| `GET` | `/destinos/{id}` | Busca informações detalhadas de um destino pelo seu ID. |
| `PATCH` | `/destinos/{id}/avaliar` | Recebe uma nova avaliação. Ex: `?nota=9` |
| `DELETE` | `/destinos/{id}` | Exclui um destino pelo seu ID. |

---

### ▶️ Como Executar o Projeto

1.  Clone este repositório:
    ```bash
    git clone https://github.com/mandradexx/api-viagem.git
    cd api-viagem
    ```

2.  Navegue até o diretório do projeto e execute (via Maven Wrapper):
    ```bash
    ./mvnw spring-boot:run
    ```
    (Ou simplesmente execute a classe `ApiDestinosApplication` principal em sua IDE).

3.  A API estará disponível em `http://localhost:8080`.

---

### ⭐ Exemplos de Uso (curl)

**1. Cadastrar um novo destino:**

```bash
curl -X POST "http://localhost:8080/destinos" \
-H "Content-Type: application/json" \
-d '{
    "nome": "Fernando de Noronha",
    "localizacao": "Brasil",
    "informacoesDetalhadas": "Um arquipélago com praias deslumbrantes."
}'
```

**2. Listar todos os destinos:**

```bash
curl -X GET "http://localhost:8080/destinos"
```

**3. Avaliar o destino de ID 1 com nota 10:**

```bash
curl -X PATCH "http://localhost:8080/destinos/1/avaliar?nota=10"
```

