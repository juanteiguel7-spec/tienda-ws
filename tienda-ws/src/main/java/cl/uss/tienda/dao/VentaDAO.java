package cl.uss.tienda.dao;

import cl.uss.tienda.servicios.ExcepcionTienda;
import cl.uss.tienda.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Acceso a datos de las ventas.
 * registrar() es una TRANSACCION: o se guarda todo, o no se guarda nada.
 */
public class VentaDAO {

    /**
     * Registra una venta y descuenta el stock. Devuelve el id de la venta.
     *   1) inserta la fila en venta
     *   2) descuenta el stock, solo si alcanza
     * Si el paso 2 falla, rollback deshace tambien el paso 1.
     */
    public int registrar(int idProducto, int cantidad) throws ExcepcionTienda {
        String sqlVenta = "INSERT INTO venta (id_producto, cantidad) VALUES (?, ?)";
        String sqlStock = "UPDATE producto SET stock = stock - ? WHERE id = ? AND stock >= ?";

        Connection con = null;
        try {
            con = ConexionBD.getInstancia().getConexion();
            con.setAutoCommit(false);                 // empieza la transaccion

            // 1) La venta, y su id autogenerado
            int idVenta;
            try (PreparedStatement ps = con.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, idProducto);
                ps.setInt(2, cantidad);
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    idVenta = rs.getInt(1);
                }
            }

            // 2) Descontar el stock, solo si alcanza
            try (PreparedStatement ps = con.prepareStatement(sqlStock)) {
                ps.setInt(1, cantidad);
                ps.setInt(2, idProducto);
                ps.setInt(3, cantidad);
                if (ps.executeUpdate() == 0) {
                    throw new ExcepcionTienda(
                        "Stock insuficiente para el producto " + idProducto, null);
                }
            }

            con.commit();                             // todo salio bien: se confirma
            return idVenta;

        } catch (ExcepcionTienda ex) {
            deshacer(con);
            throw ex;
        } catch (SQLException ex) {
            deshacer(con);
            throw new ExcepcionTienda("No se pudo registrar la venta: " + ex.getMessage(), ex);
        } finally {
            cerrar(con);
        }
    }

    private void deshacer(Connection con) {
        if (con != null) {
            try {
                con.rollback();                       // algo fallo: se deshace todo
            } catch (SQLException ignorada) {
                // la conexion se cierra igual en finally
            }
        }
    }

    private void cerrar(Connection con) {
        if (con != null) {
            try {
                con.setAutoCommit(true);
                con.close();
            } catch (SQLException ignorada) {
                // nada mas que hacer
            }
        }
    }
}
