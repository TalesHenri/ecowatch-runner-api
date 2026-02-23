# 🌿 EcoWatch Runner API

API backend desenvolvida em **Java + Spring Boot** para gerenciamento e processamento de solicitações de monitoramento ambiental por quadrantes mensais.

O projeto simula um fluxo real de monitoramento onde:

- Um pedido de monitoramento é criado
- O sistema valida se os quadrantes já foram monitorados no mês
- Gera avisos inteligentes (warnings)
- Processa a solicitação de forma assíncrona (worker simulado)
- Atualiza o status do pedido automaticamente

---

## 🚀 Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL (via Docker)
- Maven
- JUnit 5
- Mockito
- Git

---

## 🏗️ Arquitetura

O projeto segue arquitetura em camadas:


controller → service → repository → database


### Camadas

- **Controller** → Exposição da API REST
- **Service** → Regras de negócio e transações
- **Repository** → Acesso a dados via Spring Data JPA
- **Entity** → Modelagem do banco
- **DTO** → Contrato da API
- **Scheduler/Worker** → Processamento assíncrono simulado
- **Exception Handler** → Tratamento global de erros

---

## 📌 Funcionalidades Implementadas

### ✔ Criar Solicitação de Monitoramento

`POST /monitor-requests`

- Valida formato do mês (`YYYY-MM`)
- Valida quadrantes (2 dígitos)
- Verifica histórico de monitoramento
- Gera warnings se já monitorado
- Cria pedido com status inicial `PENDENTE`

---

### ✔ Consultar Solicitação

`GET /monitor-requests/{id}`

- Retorna status atual
- Retorna timestamps
- Retorna quadrantes do pedido

---

### ✔ Processamento Assíncrono (Worker)

- Worker executado via `@Scheduled`
- Processa pedidos `PENDENTE`
- Atualiza status:
  - `PENDENTE`
  - `PROCESSANDO`
  - `CONCLUIDO`
  - `ERRO`

---

### ✔ Testes

- Teste unitário do parser de mês (regex + YearMonth)
- Teste de Service com Mockito
- Validação de regras de negócio e warnings

---

## 🗄️ Modelagem de Dados

### MonitorRequest
- id
- referenceMonth
- quadrants (ElementCollection)
- status (Enum)
- createdAt
- updatedAt

### MonitoredQuadrant
- Histórico mensal de monitoramento
- Constraint única (quadrante + mês)

---

## ▶ Como Rodar o Projeto

### 1️⃣ Subir o banco (Docker)

```bash
docker-compose up -d
2️⃣ Rodar aplicação
mvn spring-boot:run
📌 Próximas Evoluções Planejadas

Implementação de autenticação JWT

Mensageria real (RabbitMQ ou Kafka)

Actuator + métricas

Pipeline CI/CD

Tratamento de concorrência avançado

🎯 Objetivo do Projeto

Este projeto foi desenvolvido como parte da evolução técnica em backend Java, com foco em:

Arquitetura limpa

Modelagem JPA correta

Processamento assíncrono

Testes automatizados

Versionamento profissional

Preparação para entrevistas técnicas

👨‍💻 Autor

Tales Henrique
Backend Java Developer
