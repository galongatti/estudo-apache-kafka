# 🗺️ Roteiro Prático de Estudos — Apache Kafka com Java 21

---

## ⚙️ Fase 0 — Ambiente Local (1–2 dias)

Antes de codar, suba o Kafka localmente sem complicação:

**Opção recomendada: Docker Compose**

```yaml
# docker-compose.yml
services:
  kafka:
    image: confluentinc/cp-kafka:latest
    ports:
      - "9092:9092"
    environment:
      KAFKA_NODE_ID: 1
      KAFKA_PROCESS_ROLES: broker,controller
      KAFKA_LISTENERS: PLAINTEXT://0.0.0.0:9092,CONTROLLER://localhost:9093
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
      CLUSTER_ID: "seu-cluster-id-aqui"
```

Instale também o **Kafka UI** (Conduktor ou Kafdrop) para visualizar topics, partições e mensagens via browser — isso acelera muito o aprendizado.

---

## 🟢 Fase 1 — Producer e Consumer "na raça" (3–5 dias)

O objetivo aqui é entender o Kafka **sem frameworks**, usando só o cliente Java puro.

### Projeto: Sistema de Pedidos Simples

Crie um projeto Maven/Gradle com a dependência `kafka-clients` e implemente:

1. **OrderProducer** — publica pedidos em JSON no topic `orders`
2. **OrderConsumer** — lê os pedidos e imprime no console
3. Experimente com e sem **key** nas mensagens e observe em qual partição cada uma cai
4. Crie o topic com **3 partições** e rode **3 instâncias do consumer** no mesmo grupo — veja o rebalanceamento acontecer

### Conceitos solidificados
- Offset e partição
- Consumer group e rebalance
- Configuração de `acks`
- Serialização/deserialização manual

---

## 🟡 Fase 2 — Spring Boot + Kafka (5–7 dias)

Aqui você entra no ecossistema real com `spring-kafka`.

### Projeto: Plataforma de Notificações

Simule um fluxo de e-commerce com 3 microsserviços (podem ser módulos no mesmo projeto):

```
[order-service] →(topic: order-created)→ [payment-service]
                                               ↓
                                    (topic: payment-confirmed)
                                               ↓
                                    [notification-service]
```

### O que implementar

- `@KafkaListener` com `@Payload` e `@Header`
- Configuração de **Dead Letter Topic (DLT)** para mensagens que falham
- **Retry automático** com backoff exponencial
- Serialização/desserialização com **Avro** ou **JSON Schema**
- **Idempotent consumer** — garantir que processar a mesma mensagem duas vezes não cause problema

---

## 🔴 Fase 3 — Cenários Avançados (7–10 dias)

### Projeto: Sistema de Rastreamento em Tempo Real

Simule veículos enviando localização GPS a cada segundo e explore:

#### 3.1 — Kafka Streams
- Agrupe posições por veículo usando `KStream` e `KTable`
- Calcule velocidade média em janelas de tempo (`windowed aggregation`)
- Detecte "alertas" quando velocidade > 120 km/h e publique em outro topic

#### 3.2 — Exactly-Once Semantics
- Configure transações no producer (`enable.idempotence=true`, `transactional.id`)
- Implemente um consumer transacional que lê, processa e commita atomicamente

#### 3.3 — Change Data Capture (CDC)
- Use **Debezium** + Kafka Connect para capturar mudanças de um banco PostgreSQL automaticamente
- Cada INSERT/UPDATE/DELETE no banco vira um evento Kafka

---

## 🔵 Fase 4 — Observabilidade e Produção (3–5 dias)

### O que configurar

- **Micrometer + Prometheus + Grafana** para métricas do consumer (lag, throughput, erros)
- **Consumer Lag** — aprenda a monitorar se o consumer está atrasado em relação ao producer
- Simule um **consumer lento** e observe o lag crescer no dashboard
- Teste **compactação de topics** (`cleanup.policy=compact`) — útil para manter só o último estado por key

---

## 📦 Projeto Final Integrador

### "Mini Banco Digital" — junte tudo

```
[app-mobile mock] → topic: transactions
      ↓
[fraud-detection-service]  ← Kafka Streams analisando padrões
      ↓
[account-service]          ← atualiza saldo (exactly-once)
      ↓
[notification-service]     ← SMS/email mock
      ↓
[audit-service]            ← grava tudo em PostgreSQL via Kafka Connect
```

---

## 🛠️ Stack Sugerida

| Ferramenta | Uso |
|---|---|
| Java 21 + Maven | Base do projeto |
| Spring Boot 3.x + spring-kafka | Produtores e consumidores |
| Docker Compose | Kafka + KRaft local |
| Kafdrop ou Kafka UI | Visualização |
| Testcontainers | Testes de integração com Kafka real |
| Avro + Schema Registry | Serialização tipada |
| Debezium | CDC do PostgreSQL |

---

## 💡 Dica de Ouro

A cada fase, **quebre o sistema intencionalmente**: derrube um broker, cause exceção no consumer, mande mensagem malformada. Observar como o Kafka se comporta em falha ensina mais do que qualquer tutorial.
