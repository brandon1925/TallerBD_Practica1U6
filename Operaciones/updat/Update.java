import java.sql.Connection;
import java.sql.PreparedStatement;

public class Update {

    // ========== ACTUALIZAR CLIENTE ==========
    public boolean actualizarCliente(int id, String nombre, String email, String telefono) {
        String sql = "UPDATE CLIENTES SET nombre=?, email=?, telefono=? WHERE id_cliente=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, email);
            ps.setString(3, telefono);
            ps.setInt(4, id);

            ps.executeUpdate();
            System.out.println("Cliente actualizado correctamente.");
            return true;

        } catch (Exception e) {
            System.out.println("Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }

    // ========== ACTUALIZAR PRODUCTO ==========
    public boolean actualizarProducto(int id, String nombre, String descripcion, double costo, int existencias) {
        String sql = "UPDATE PRODUCTOS SET nombre=?, descripcion=?, costo=?, existencias=? WHERE id_producto=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setDouble(3, costo);
            ps.setInt(4, existencias);
            ps.setInt(5, id);

            ps.executeUpdate();
            System.out.println("Producto actualizado correctamente.");
            return true;

        } catch (Exception e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }
}
