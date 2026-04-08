package org.example;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;

import com.fasterxml.jackson.databind.ObjectMapper;


public class Main {
    public static void main(String[] args) {

        // Objeto que agrupa todas as configurações do consumer Kafka
        KafkaConsumer<String, String> consumer = getStringStringKafkaConsumer();

        // Inscreve o consumer no tópico "pedidos" para receber suas mensagens
        consumer.subscribe(List.of("pedidos"));

        List<Pedido> pedidos = new ArrayList<>();

        ObjectMapper mapper = new ObjectMapper();

        try {
            while (true) {
                // Busca um lote de mensagens no broker; aguarda até 100ms por novas mensagens
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));

                // Itera sobre cada mensagem recebida no lote
                for (ConsumerRecord<String, String> record : records)
                {
                    System.out.printf("\noffset = %d, key = %s, partition = %d", record.offset(), record.key(), record.partition());
                    try{
                        Pedido pedido = mapper.readValue(record.value(), Pedido.class);
                        pedidos.add(pedido);

                        consumer.commitAsync(((offsets, exception) -> {
                            if (exception != null) {
                                System.out.println("\nErro ao realizar commit assíncrono: " + exception.getMessage());
                            } else {
                                System.out.println("\nCommit assíncrono realizado com sucesso para os offsets: " + offsets);
                            }
                        }));
                    }
                    catch (Exception e){
                        System.out.println("Erro ao desserializar pedido: " + e.getMessage());
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Erro no loop de consumo: " + e.getMessage());
        } finally {
            try {
                consumer.commitSync(); // garante o último commit antes de fechar
            } finally {
                consumer.close();
            }
        }


    }

    private static KafkaConsumer<String, String> getStringStringKafkaConsumer() {
        Properties props = new Properties();

        // Endereço do broker Kafka (ponto de entrada do cluster)
        props.setProperty("bootstrap.servers", "0.0.0.0:9092");

        // Grupo de consumidores: consumers no mesmo grupo dividem as partições do tópico
        // Serve para definir a qual grupo de consumidores esse consumer pertence.
        props.setProperty("group.id", "test");

        // Habilita o commit automático de offset (posição da última mensagem lida)
        //props.setProperty("enable.auto.commit", "true");

        // Desabilita o commit automatico.
        props.setProperty("enable.auto.commit", "false");

        // Intervalo do commit automático: a cada 1000ms (1 segundo) o offset é salvo
        //props.setProperty("auto.commit.interval.ms", "1000");

        // Desserializador da chave: converte os bytes recebidos do Kafka para String
        props.setProperty("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");

        // Desserializador do valor: converte os bytes recebidos do Kafka para String
        props.setProperty("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");

        // Cria o consumer Kafka com as configurações acima; <String, String> = tipo da chave e do valor
        KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props);
        return consumer;
    }
}