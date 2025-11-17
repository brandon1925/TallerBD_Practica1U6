import java.sql.Connection;
import java.sql.PreparedStatement;

public class Delete {

    // ========== ELIMINAR CLIENTE ==========
    public boolean eliminarCliente(int id) {
        String sql = "DELETE FROM CLIENTES WHERE id_cliente=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Cliente eliminado correctamente.");
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }

    // ========== ELIMINAR PRODUCTO ==========
    public boolean eliminarProducto(int id) {
        String sql = "DELETE FROM PRODUCTOS WHERE id_producto=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Producto eliminado correctamente.");
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }

    // ========== ELIMINAR PEDIDO ==========
    public boolean eliminarPedido(int id) {
        String sql = "DELETE FROM PEDIDOS WHERE id_pedido=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Pedido eliminado correctamente.");
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar pedido: " + e.getMessage());
            return false;
        }
    }
}
