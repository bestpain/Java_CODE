package challenges_singleton.eager;

public class DBConnection {
    private final static DBConnection dbConnection = new DBConnection();

    private DBConnection(){};

    public static DBConnection getDbConnection() {
        return dbConnection;
    }
}
