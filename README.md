# BFF Rick and Morty API – Java Spring Boot

## 📌 Descrição
Este projeto é um **BFF (Backend for Frontend)** desenvolvido em **Java com Spring Boot**, que consome a **API pública do Rick and Morty** e expõe endpoints simplificados para uso por aplicações frontend.

O objetivo é abstrair a API externa, padronizar respostas e aplicar boas práticas como **DTOs, cache e testes automatizados**.

---

## 🛠️ Stack utilizada
- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Cache
- Maven
- JUnit 5
- Mockito
- MockMvc

---

## 🚀 Como executar o projeto

### Pré-requisitos
- Java 17+
- Maven (ou Maven Wrapper incluído no projeto)

### Executando a aplicação
No diretório raiz do projeto, execute:


./mvnw spring-boot:run


aplicação será iniciada em:
http://localhost:8080

## 🔗 Endpoints disponíveis

### Listar personagens
GET http://localhost:8080/personagens?page=1


### Buscar Personagens
GET http://localhost:8080/personagens/rick


## 🧪 Testes automatizados
./mvnw test








