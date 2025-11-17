import java.sql.Connection;

public class Prueba {
    public static void main(String[] args) {
        Connection con = ConexionBD.getConnection();
        if (con != null) {
            System.out.println("Todo bien: ya puedes consultar, insertar y hacer todo lo demás.");
        }
    }
}
