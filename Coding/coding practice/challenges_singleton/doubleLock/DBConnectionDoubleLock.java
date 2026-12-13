package challenges_singleton.doubleLock;

public class DBConnectionDoubleLock  {
    private static volatile DBConnectionDoubleLock dbConnectionDoubleLock;
    private DBConnectionDoubleLock(){}

    public static DBConnectionDoubleLock getDbConnectionDoubleLock(){
        if(dbConnectionDoubleLock == null){
            synchronized (DBConnectionDoubleLock.class){
                if(dbConnectionDoubleLock == null){
                    dbConnectionDoubleLock = new DBConnectionDoubleLock();
                }
            }
        }
        return dbConnectionDoubleLock;
    }
}
