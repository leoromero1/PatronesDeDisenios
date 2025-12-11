package org.sinlgeton;

/*
 * 1) tiene que tener un constructor vacio y privado
 * 2) debe tener un atributo privado estatico
 * 3) tiene que tene un metodo estatico que devuelva la instancia
 */
public class DataBaseConnector {
    private static DataBaseConnector dataBaseConnector;

    private DataBaseConnector() {
        System.out.println("Creando Objeto");
    }

    public static synchronized DataBaseConnector getInstance() {
        if (dataBaseConnector == null) {
            dataBaseConnector = new DataBaseConnector();
        }
        return dataBaseConnector;
    }

    public void connectDatabase() {
        System.out.println("connecting dataBaseConnector = " + dataBaseConnector);
    }

    public void disconnectDatabase() {
        System.out.println("Disconnecting dataBaseConnector = " + dataBaseConnector);
    }
}
