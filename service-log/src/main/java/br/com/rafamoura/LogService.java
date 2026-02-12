package br.com.rafamoura;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.serialization.StringDeserializer;

import java.util.Map;
import java.util.regex.Pattern;

public class LogService {

    public static void main(String[] args) {
        Pattern topics = Pattern.compile("pedido.*");
        LogService logService = new LogService();
        var kafkaService = new KafkaService<>(LogService.class.getSimpleName(),
                topics,
                logService::function,
                String.class,
                Map.of(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName()));

        kafkaService.run();
    }

    public void function(ConsumerRecord<String, String> record) {
        System.out.println("Topico: " + record.topic());
        System.out.println("Processando: " + record);
        System.out.println("Chave: " + record.key());
        System.out.println("Valor: " + record.value());
        System.out.println("----------------------------------");
    }
}
