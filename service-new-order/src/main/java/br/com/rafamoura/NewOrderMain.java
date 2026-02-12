package br.com.rafamoura;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

public class NewOrderMain {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        var orderDispatcher = new KafkaDispatcher<Order>();
        var emailDispatcher = new KafkaDispatcher<String>();

        var order = new Order(UUID.randomUUID(), UUID.randomUUID(), BigDecimal.valueOf(123.42));
        orderDispatcher.send("pedido.criado", order.getUserId().toString(), order);

        emailDispatcher.send("pedido.email", order.getUserId().toString(), "Novo pedido criado com sucesso");
    }
}