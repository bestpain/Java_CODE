package challenges_singleton.lazy;

import challenges_singleton.lazy.DBConnectionLazy;

public class DBConnectionLazy {
    private static DBConnectionLazy dbConnectionLazy;

    private DBConnectionLazy(){}

    public static DBConnectionLazy getDbConnection(){
        if(dbConnectionLazy == null){
            dbConnectionLazy = new DBConnectionLazy();
        }
        return dbConnectionLazy;
    }
}
