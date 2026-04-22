package gl2.example.shared;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class JdbcRetrieve {
    public static List<String> getall(String db) throws Exception {

        List<String> list = new ArrayList<>();

        String sql = "SELECT * FROM sales";

        try (
                Connection con = DBConnection.getConnection(db);
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {

                String msg =
                        rs.getDate("sale_date") + ";" +
                                rs.getString("region") + ";" +
                                rs.getString("product") + ";" +
                                rs.getInt("qty") + ";" +
                                rs.getDouble("cost") + ";" +
                                rs.getDouble("amt") + ";" +
                                rs.getDouble("tax") + ";" +
                                rs.getDouble("total");

                list.add(msg);
            }

        }


        return list;
    }

    public static List<String> getUnsynced(String db) throws Exception {

        List<String> list = new ArrayList<>();

        String sql = "SELECT * FROM sales WHERE synced = FALSE";

        try (
                Connection con = DBConnection.getConnection(db);
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {

                String msg =
                        rs.getDate("sale_date") + ";" +
                                rs.getString("region") + ";" +
                                rs.getString("product") + ";" +
                                rs.getInt("qty") + ";" +
                                rs.getDouble("cost") + ";" +
                                rs.getDouble("amt") + ";" +
                                rs.getDouble("tax") + ";" +
                                rs.getDouble("total");

                list.add(msg);
            }

        }


        return list;
    }
}