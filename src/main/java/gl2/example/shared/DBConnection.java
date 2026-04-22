package gl2.example.shared;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection(String db) throws Exception {

        String url = "jdbc:mysql://localhost:3306/" + db +
                "?useSSL=false&allowPublicKeyRetrieval=true";

        String user = "root";
        String password = "mynameismohanned";

        return DriverManager.getConnection(url, user, password);
    }
}