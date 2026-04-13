package conexion;

// Clase encargada de establecer la conexion con la base de datos
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/stellardate";
    private static final String USER = "root";
    private static final String PASSWORD = "romero2103";

    // Metodo que retorna una conexion a MySQL
    public static java.sql.Connection conectar() {
        java.sql.Connection conexion = null;

        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer conexion
            conexion = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Conexion exitosa");
        } catch (Exception e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }

        return conexion;
    }
}