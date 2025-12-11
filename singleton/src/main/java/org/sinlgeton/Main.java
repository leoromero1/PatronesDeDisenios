package org.sinlgeton;

public class Main {
    public static void main(String[] args) {

        DataBaseConnector db = DataBaseConnector.getInstance();

        System.out.println("database" + db);

        DataBaseConnector db2 = DataBaseConnector.getInstance();
        System.out.println("database" + db2);

        System.out.println("\n");
        db.connectDatabase();
        db2.disconnectDatabase();


    }
}