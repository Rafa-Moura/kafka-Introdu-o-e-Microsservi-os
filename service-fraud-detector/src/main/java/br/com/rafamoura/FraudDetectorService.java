package br.com.rafamoura;

import org.apache.kafka.clients.consumer.ConsumerRecord;

import java.util.Map;

public class FraudDetectorService {

    public static void main(String[] args) {
        FraudDetectorService fraudDetectorService = new FraudDetectorService();

        var kafkaService = new KafkaService<>(FraudDetectorService.class.getSimpleName(),
                "pedido.criado",
                fraudDetectorService::parse,
                Order.class,
                Map.of()
        );

        kafkaService.run();
    }

    public void parse(ConsumerRecord<String, Order> record) {
        System.out.println("Processando: " + record);
        System.out.println("Chave: " + record.key());
        System.out.println("Valor: " + record.value());
    }
}
