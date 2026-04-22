package gl2.example.old;

import com.rabbitmq.client.*;
import gl2.example.shared.JdbcInsert;

public class HeadOfficeReceiver {

    private static final String QUEUE = "sales_queue";

    public static void main(String[] args) throws Exception {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection mq = factory.newConnection();
        Channel channel = mq.createChannel();

        channel.queueDeclare(QUEUE, false, false, false, null);

        System.out.println("HO waiting...");

        DeliverCallback callback = (tag, delivery) -> {

            String msg = new String(delivery.getBody());
            String[] d = msg.split(";");

            try {
                JdbcInsert.insertSale(
                        "HO",
                        d[0],
                        d[1],
                        d[2],
                        Integer.parseInt(d[3]),
                        Double.parseDouble(d[4])
                );

                System.out.println("HO inserted → " + msg);

            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        channel.basicConsume(QUEUE, true, callback, tag -> {});
    }
}