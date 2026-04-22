package gl2.example.ho;


import gl2.example.shared.RabbitMQService;

public class HOReceiverApp {

    public static void main(String[] args) throws Exception {

        RabbitMQService mq = new RabbitMQService();

        System.out.println("🏛️ HO Consumer started... waiting for messages");

        mq.consume(msg -> {
            try {
                System.out.println("📥 Received: " + msg);

                // 👉 process + store in DB
                HOService.saveSale(msg);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}