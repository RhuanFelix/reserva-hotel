# Reserva Hotel

Este projeto é uma API REST de gerenciamento de reservas de um hotel desenvolvido com **Java** e **Spring Boot**. A aplicação permite manipular um banco de dados PostgreSQL por meio de requisições HTTP.

## Funcionalidades

- Cadastrar hóspedes, quartos do hotel e reservas;
- Atualizar dados de hóspedes, como **nome** e **e-mail**;
- Atualizar o preço do quarto que o cliente fica hospedado por noite;
- Atualizar os dados da reserva, como as datas de início e fim da reserva, o preço total (preço do quarto vezes a quantidade de noites que hópede fica no hotel, é digitado manualmente) e o quarto em que o cliente vai ficar hospedado.
- Deletar hóspedes, quartos do hotel e reservas pelo ID.
- Listar todos os hóspedes, quartos e reservas ou consultar individualmente pelo ID.

## Tecnologias utilizadas

- Java 21;
- Spring Boot;
- Spring Data JPA;
- Spring Web;
- SpringDoc OpenAPI;
- PostgreSQL;
- Maven

## Arquitetura do projeto

O projeto segue a arquitetura em camadas:

- **Model**: entidades JPA que representam as tabelas do banco;
- **Repository**: interfaces que acessam os dados via Spring Data JPA;
- **Service**: camada de lógica de negócio;
- **Controller**: endpoints REST para comunicação com o front-end ou ferramentas externas.

## Estrutura do Banco de Dados

O banco é composto pelas seguintes tabelas:

- hospedes;
- quartos;
- reservas.

## Como executar o projeto

### 1. Pré-requisitos

- Java 21 instalado;
- PostgreSQL rodando localmente;
- Maven instalado.

### 2. Clonando o projeto no seu computador

- Abra o seu terminal e execute o comando: ```git clone https://github.com/RhuanFelix/reserva-hotel.git```;
- Abra o projeto clonado na sua IDE de preferência.

### 3. Configuração do banco de dados

- Crie um banco de dados no PostgreSQL com o nome: ```projeto-reserva-hotel```;
- Execute o script SQL localizando em [projeto-reserva-hotel.sql](./sql/projeto-reserva-hotel.sql) para criar as tabelas necessárias.

### 4. Configuração de conexão

Para configurar a conexão com o banco de dados, vá até o arquivo [application.properties](./src/main/resources/application.properties) e substitua os campos com os seus dados reais.

### 5. Execução

- Com o projeto aberto na IDE, abra o terminal e execute o comando ```./mvnw spring-boot:run``` ou se preferir, na sua IDE, vá para o arquivo [ReservaHotelApplication.java](./src/main/java/com/rhuan/reserva_hotel/ReservaHotelApplication.java) e clique no botão de "Run".
- No seu navegador, coloque a seguinte URL: ```http://localhost:8080/swagger-ui/index.html```