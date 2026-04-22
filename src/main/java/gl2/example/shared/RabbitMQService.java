package gl2.example.shared;


import com.rabbitmq.client.*;

import java.util.List;
import java.util.function.Consumer;

public class RabbitMQService {

    private static final String QUEUE = "sales_queue";
    private final Channel channel;

    public RabbitMQService() throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        this.channel = connection.createChannel();

        channel.queueDeclare(QUEUE, false, false, false, null);
    }

    // 📤 BO → HO
    public void send(List<String> messages) throws Exception {
        for (String msg : messages) {
            channel.basicPublish("", QUEUE, null, msg.getBytes());
        }
    }

    // 📥 HO consumer (optional but powerful)
    public void consume(Consumer<String> handler) throws Exception {

        channel.basicConsume(QUEUE, true, (consumerTag, delivery) -> {

            String msg = new String(delivery.getBody());

            handler.accept(msg);

        }, consumerTag -> {});
    }

    public void close() throws Exception {
        channel.getConnection().close();
    }
}