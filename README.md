# 🚀 Desafio: Módulo de Viagens e Manutenções

Sistema web desenvolvido em **Spring Boot** e **MySQL** para gerenciamento de frota, controle de viagens e agendamento de manutenções, incluindo um dashboard com métricas gerenciais em tempo real.

---

## 🛠️ Tecnologias e Arquitetura Escolhida

* **Back-end:** Java 17, Spring Boot (Spring Data JPA / Hibernate)
* **Banco de Dados:** MySQL
* **Front-end:** HTML5, Bootstrap 5, JavaScript (Fetch API)
* **Arquitetura:** Padrão em camadas (MVC / REST API)
  * **Model / Entidades:** Representação das tabelas do banco (`Veiculo`, `Viagem`, `Manutencao`).
  * **Repositories:** Consultas otimizadas com SQL Nativo para cálculo de métricas de negócio.
  * **Controller:** Endpoints REST desacoplados consumidos diretamente pela interface web.

---

## 📋 Métricas Implementadas no Dashboard

1. **Total de KM Percorrido:** Soma acumulada da quilometragem da frota.
2. **Projeção Financeira:** Custo estimado em manutenções para o mês atual.
3. **Volume por Categoria:** Quantidade de viagens filtradas por tipo de veículo (Leve vs Pesado).
4. **Ranking de Utilização:** Identificação dos veículos com maior quilometragem acumulada.
5. **Cronograma de Manutenção:** Listagem ordenada das próximas manutenções agendadas.

---

## ⚙️ Instruções para Configurar e Rodar Localmente

### 1. Pré-requisitos
* Java JDK 17+ instalado.
* MySQL Server rodando localmente.
* IDE de sua preferência (Eclipse, IntelliJ) ou Maven instalado via terminal.

### 2. Configuração do Banco de Dados
1. Crie um banco de dados no MySQL com o nome correspondente ao seu projeto (ex: `modulo_de_viagens`).
2. Abra o arquivo `src/main/resources/application.properties` e ajuste as credenciais de acesso ao seu MySQL:
   properties
   spring.datasource.url=jdbc:mysql://localhost:3306/modulo_de_viagens?useSSL=false&serverTimezone=UTC
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha

   spring.jpa.hibernate.ddl-auto=validate
   spring.jpa.show-sql=true

3. Executando o Back-end (Spring Boot)
No Eclipse: Clique com o botão direito no projeto > Run As > Spring Boot App.
Pelo terminal (na pasta do projeto):
  mvn spring-boot:run

Ao executar o backend, ir no arquivo frontend e ir na pasta cadastro e se cadastrar para poder fazer o login.

## Ajustes e Justificativas no Banco de Dados
Estratégia do DDL: O parâmetro spring.jpa.hibernate.ddl-auto foi configurado como none para garantir que a estrutura física criada manualmente no MySQL seja respeitada rigidamente pelo Hibernate, evitando alterações automáticas indesejadas nas tabelas de relacionamento (veiculo_id).

## Script de Criação / Ajuste do Banco:

CREATE DATABASE IF NOT EXISTS modulo_de_viagens;
USE modulo_de_viagens;

CREATE TABLE veiculos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    modelo VARCHAR(255) NOT NULL,
    placa VARCHAR(20) NOT NULL,
    ano INT NOT NULL,
    tipo VARCHAR(50) NOT NULL -- 'LEVE' ou 'PESADO'
);
CREATE TABLE viagens (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    veiculo_id BIGINT,
    km_percorrido DOUBLE NOT NULL,
    data_viagem DATE NOT NULL,
    FOREIGN KEY (veiculo_id) REFERENCES veiculos(id)
);

CREATE TABLE manutencoes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    veiculo_id BIGINT,
    tipo_servico VARCHAR(255) NOT NULL,
    data_inicio DATE NOT NULL,
    data_finalizacao DATE,
    custo_estimado DOUBLE NOT NULL,
    status VARCHAR(50) NOT NULL,
    FOREIGN KEY (veiculo_id) REFERENCES veiculos(id)
);
