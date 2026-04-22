package gl2.example.old;

import com.rabbitmq.client.*;
import gl2.example.shared.JdbcInsert;
import gl2.example.shared.JdbcRetrieve;

import java.util.List;
import java.util.Scanner;

public class BranchOfficeSender {

    private static final String QUEUE = "sales_queue";

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("   BRANCH OFFICE SYSTEM (BO)");
        System.out.println("=================================");

        System.out.print("Select DB (BO1 / BO2 / BO3): ");
        String db = sc.nextLine().trim();

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection mq = factory.newConnection();
        Channel channel = mq.createChannel();

        channel.queueDeclare(QUEUE, false, false, false, null);

        while (true) {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Insert new sale");
            System.out.println("2. Show unsynced sales");
            System.out.println("3. Sync (send to HO)");
            System.out.println("4. Sort & display unsynced sales");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1 -> {
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("City: ");
                    String city = sc.nextLine();

                    System.out.print("Product: ");
                    String product = sc.nextLine();

                    System.out.print("Quantity: ");
                    int qty = Integer.parseInt(sc.nextLine());

                    System.out.print("Price: ");
                    double price = Double.parseDouble(sc.nextLine());

                    JdbcInsert.insertSale(db, date, city, product, qty, price);

                    System.out.println("✔ Sale inserted into " + db);
                }

                case 2 -> {
                    List<String> sales = JdbcRetrieve.getUnsynced(db);

                    System.out.println("\n--- UNSYNCED SALES ---");
                    sales.forEach(System.out::println);
                }

                case 3 -> {
                    List<String> sales = JdbcRetrieve.getUnsynced(db);

                    System.out.println("\nSending to Head Office...");

                    for (String msg : sales) {
                        channel.basicPublish("", QUEUE, null, msg.getBytes());
                    }

                    JdbcInsert.markAsSynced(db);

                    System.out.println("✔ Synced successfully!");
                }

                case 4 -> {
                    List<String> sales = JdbcRetrieve.getUnsynced(db);

                    sales.sort(String::compareTo); // simple sort (you can upgrade later)

                    System.out.println("\n--- SORTED SALES ---");
                    sales.forEach(System.out::println);
                }

                case 5 -> {
                    System.out.println("Exiting...");
                    mq.close();
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid option");
            }
        }
    }
}