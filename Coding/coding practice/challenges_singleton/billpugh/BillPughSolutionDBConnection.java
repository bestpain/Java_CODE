package challenges_singleton.billpugh;

public class BillPughSolutionDBConnection {

    private static class DBConnectionHelper{
        private final static BillPughSolutionDBConnection billPughSolutionDBConnection = new BillPughSolutionDBConnection();
    }

    public static BillPughSolutionDBConnection getInstance(){
        return DBConnectionHelper.billPughSolutionDBConnection;
    }
}
