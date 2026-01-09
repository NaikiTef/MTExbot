package tmDataAccess;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class tmDataHelper {
    private static String DBPathConnection = "jdbc:sqlite:tmDataBase/tmEXOBOT.sqlite";
    private static Connection conn = null;

    //protected tmDataHelper() {}

    protected static synchronized Connection openConnection() throws Exception {
        try {
            if (conn == null) {
                conn = DriverManager.getConnection(DBPathConnection);
            }
        } catch (SQLException e) {
            throw e;
        }
        return conn;
    }

    protected static void closeConnection() throws Exception {
        try {
            if (conn != null) {
                conn.close();
                conn = null;
            }
        } catch (SQLException e) {
            throw e;
        }
    }
}