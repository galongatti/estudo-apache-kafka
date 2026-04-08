package org.example;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;

import java.io.InputStream;
import java.util.List;
import java.util.Properties;

public class Main {

    static List<Pedido> LerListaDePedidos() throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        try (InputStream is = Main.class.getClassLoader().getResourceAsStream("mock_list.json")) {
            if (is == null) {
                throw new IllegalStateException("Arquivo mock_list.json não encontrado em resources.");
            }
            return mapper.readValue(is, new TypeReference<List<Pedido>>() {
            });
        }
    }

    public static void main(String[] args) {

        Properties props = new Properties();
        props.put("bootstrap.servers", "0.0.0.0:9092");
        props.put("linger.ms", 6);
        props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        props.put("batch.size", 20);
        
        try {
            List<Pedido> pedidos = LerListaDePedidos();
            ObjectMapper mapper = new ObjectMapper();

            Producer<String, String> producer = new KafkaProducer<>(props);

            for (Pedido pedido : pedidos) {
                String pedidoJson = mapper.writeValueAsString(pedido);
                producer.send(new ProducerRecord<>("pedidos", Integer.toString(pedido.orderId()), pedidoJson));
            }

            producer.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}