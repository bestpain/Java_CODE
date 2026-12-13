package challenges_singleton;

import challenges_singleton.billpugh.BillPughSolutionDBConnection;
import challenges_singleton.eager.DBConnection;
import challenges_singleton.lazy.DBConnectionLazy;

public class Main {
    public static void main(String[] args) {
        DBConnection dbConnection = DBConnection.getDbConnection();
        System.out.println(dbConnection);

        DBConnectionLazy dbConnectionLazy = DBConnectionLazy.getDbConnection();
        System.out.println(dbConnectionLazy );

        BillPughSolutionDBConnection billPughSolutionDBConnection = BillPughSolutionDBConnection.getInstance();
        System.out.println(billPughSolutionDBConnection);
    }
}
