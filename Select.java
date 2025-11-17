import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Select {

    // ========== CONSULTAR CLIENTES ==========
    public void consultarClientes() {
        String sql = "SELECT * FROM CLIENTES";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_cliente") + " | " +
                    rs.getString("nombre") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("telefono") + " | " +
                    rs.getInt("puntosTotales")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al consultar clientes: " + e.getMessage());
        }
    }


    // ========== CONSULTAR PRODUCTOS ==========
    public void consultarProductos() {
        String sql = "SELECT * FROM PRODUCTOS";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_producto") + " | " +
                    rs.getString("nombre") + " | " +
                    rs.getDouble("costo") + " | " +
                    rs.getInt("existencias")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al consultar productos: " + e.getMessage());
        }
    }


    // ========== CONSULTAR PEDIDOS ==========
    public void consultarPedidos() {
        String sql = "SELECT * FROM PEDIDOS";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_pedido") + " | " +
                    rs.getInt("id_cliente") + " | " +
                    rs.getInt("id_producto") + " | " +
                    rs.getInt("unidades") + " | " +
                    rs.getDouble("costoTotal") + " | " +
                    rs.getString("fecha_pedido")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al consultar pedidos: " + e.getMessage());
        }
    }
}

