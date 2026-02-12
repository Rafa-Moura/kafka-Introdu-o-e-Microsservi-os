package br.com.rafamoura;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;

import java.time.Duration;
import java.util.Collections;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;
import java.util.regex.Pattern;

public class KafkaService<T> {

    private final KafkaConsumer<String, T> kafkaConsumer;

    private final ConsumerFunction<T> function;
    public KafkaService(String groupId, String topic, ConsumerFunction<T> function, Class<T> type, Map<String, String> overrideProperties) {
        this(function, groupId, type, overrideProperties);
        kafkaConsumer.subscribe(Collections.singletonList(topic));

    }

    public KafkaService(String groupId, Pattern topic, ConsumerFunction<T> function, Class<T> type, Map<String, String> overrideProperties) {
        this(function, groupId, type, overrideProperties);
        kafkaConsumer.subscribe(topic);
    }

    private KafkaService(ConsumerFunction<T> function, String groupId, Class<T> type, Map<String, String> overrideProperties) {
        this.function = function;
        this.kafkaConsumer = new KafkaConsumer<>(properties(groupId, type, overrideProperties));
    }

    public void run() {
        while (true) {
            var records = kafkaConsumer.poll(Duration.ofMillis(100));
            if (!records.isEmpty()) {
                for (var record : records) {
                    function.consume(record);
                }
            }
        }
    }

    public Properties properties(String groupId, Class<T> type, Map<String, String> overrideProperties) {
        Properties properties = new Properties();

        properties.setProperty(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        properties.setProperty(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        properties.setProperty(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, GsonDeserializer.class.getName());
        properties.setProperty(ConsumerConfig.GROUP_ID_CONFIG, groupId);
        properties.setProperty(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, "true");
        properties.setProperty(ConsumerConfig.CLIENT_ID_CONFIG, UUID.randomUUID().toString());
        properties.setProperty(GsonDeserializer.TYPE_CONFIG, type.getName());
        properties.putAll(overrideProperties);

        return properties;
    }
}
