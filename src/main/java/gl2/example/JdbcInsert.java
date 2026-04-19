package gl2.example;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class JdbcInsert {

    /* ================= BO + HO INSERT ================= */
    public static void insertSale(
            String db,
            String date,
            String region,
            String product,
            int qty,
            double cost
    ) throws Exception {

        double amt = qty * cost;
        double tax = amt * 0.19;
        double total = amt + tax;

        String sql = """
                    INSERT INTO sales
                    (sale_date, region, product, qty, cost, amt, tax, total)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection con = DBConnection.getConnection(db);
                PreparedStatement pst = con.prepareStatement(sql)
        ) {

            pst.setDate(1, java.sql.Date.valueOf(date));
            pst.setString(2, region);
            pst.setString(3, product);
            pst.setInt(4, qty);
            pst.setDouble(5, cost);
            pst.setDouble(6, amt);
            pst.setDouble(7, tax);
            pst.setDouble(8, total);

            pst.executeUpdate();
        }
    }

    /* ================= SYNC FUNCTION ================= */
    public static void markAsSynced(String db) throws Exception {

        String sql =
                "UPDATE sales SET synced = TRUE WHERE synced = FALSE";

        try (
                Connection con = DBConnection.getConnection(db);
                PreparedStatement pst = con.prepareStatement(sql)
        ) {
            pst.executeUpdate();
        }
    }
}