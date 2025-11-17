package Operaciones.Insert;
import java.sql.Connection;
import java.sql.PreparedStatement;

import Conexion.ConexionBD;

public class insert {

    // ========== INSERTAR CLIENTE ==========
    public boolean insertarCliente(String nombre, String email, String telefono) {
        String sql = "INSERT INTO CLIENTES (nombre, email, telefono) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, email);
            ps.setString(3, telefono);

            ps.executeUpdate();
            System.out.println("Cliente insertado correctamente.");
            return true;

        } catch (Exception e) {
            System.out.println("Error al insertar cliente: " + e.getMessage());
            return false;
        }
    }

    // ========== INSERTAR PRODUCTO ==========
    public boolean insertarProducto(String nombre, String descripcion, double costo, int existencias) {
        String sql = "INSERT INTO PRODUCTOS (nombre, descripcion, costo, existencias) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setDouble(3, costo);
            ps.setInt(4, existencias);

            ps.executeUpdate();
            System.out.println("Producto insertado correctamente.");
            return true;

        } catch (Exception e) {
            System.out.println("Error al insertar producto: " + e.getMessage());
            return false;
        }
    }

    // ========== INSERTAR PEDIDO ==========
    // Los TRIGGERS hacen el cálculo de existencias, costoTotal y puntos
    public boolean insertarPedido(int idCliente, int idProducto, int unidades) {
        String sql = "INSERT INTO PEDIDOS (id_cliente, id_producto, unidades) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            ps.setInt(2, idProducto);
            ps.setInt(3, unidades);

            ps.executeUpdate();
            System.out.println("Pedido registrado correctamente.");
            return true;

        } catch (Exception e) {
            System.out.println("Error al insertar pedido: " + e.getMessage());
            return false;
        }
    }
}
