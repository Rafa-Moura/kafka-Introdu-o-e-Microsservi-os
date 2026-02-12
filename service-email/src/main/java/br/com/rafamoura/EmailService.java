package br.com.rafamoura;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import java.util.Map;

public class EmailService {

    public static void main(String[] args) {

        EmailService emailService = new EmailService();

        var kafkaService = new KafkaService<>(EmailService.class.getSimpleName(),
                "pedido.email",
                emailService::parse,
                String.class,
                Map.of()
        );

        kafkaService.run();
    }

    public void parse(ConsumerRecord<String, String> record) {
        System.out.println("Processando: " + record);
        System.out.println("Chave: " + record.key());
        System.out.println("Valor: " + record.value());
    }
}
