# Comando para baixar imagem docker do Apache Kafka:
```bash
docker pull apache/kafka:4.2.0
```

# Comando para iniciar container Apache Kafka:
```bash
docker run -p 9092:9092 apache/kafka:4.2.0 -name broker
```

# Comando para abrir terminal no container
```bash
docker exec --workdir /opt/kafka/bin/ -it broker sh
```
# Comando criar um tópico 'test-topic'
```bash
./kafka-topics.sh --bootstrap-server localhost:9092 --create --topic test-topic
```
# Comando para escrever strings de evento para o tópico
```bash
./kafka-console-producer.sh --bootstrap-server localhost:9092 --topic test-topic
```

# Comando para ler os eventos
```bash
./kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic test-topic --from-beginning
```