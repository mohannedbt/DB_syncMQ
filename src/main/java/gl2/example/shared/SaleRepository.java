package gl2.example.shared;

import java.util.List;

public class SaleRepository {

    // ========================
    // 🔵 BO OPERATIONS
    // ========================

    public static void insertBO(String db, Sale sale) throws Exception {
        JdbcInsert.insertSale(
                db,
                sale.getDate(),
                sale.getCity(),
                sale.getProduct(),
                sale.getQuantity(),
                sale.getPrice()
        );
    }

    public static List<String> getUnsyncedBO(String db) throws Exception {
        return JdbcRetrieve.getUnsynced(db);
    }

    public static void markSyncedBO(String db) throws Exception {
        JdbcInsert.markAsSynced(db);
    }

    // ========================
    // 🟢 HO OPERATIONS
    // ========================

    public static void insertHO(String data) throws Exception {
        // data comes from RabbitMQ: BO1|date,city,product,qty,price
        JdbcInsert.insertHO(data);
    }

    public static List<String> getAllHO() throws Exception {
        return JdbcRetrieve.getall("HO");
    }


}