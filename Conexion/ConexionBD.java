import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/PEDIDOS_CLIENTE";
    private static final String USER = "root";
    private static final String PASS = "";       

    public static Connection getConnection() {
        Connection con = null;
        try {
            // Cargar el driver manualmente (necesario en algunos IDE)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión exitosa a la base de datos.");
        } catch (Exception e) {
            System.out.println("Error al conectar a la BD: " + e.getMessage());
        }
        return con;
    }
}
