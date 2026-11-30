package cl.uss.tienda.dao;

import cl.uss.tienda.model.Producto;
import cl.uss.tienda.servicios.ExcepcionTienda;
import cl.uss.tienda.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Acceso a datos de los productos (JDBC). */
public class ProductoDAO {

    private static final String SELECT_BASE =
        "SELECT p.id, p.nombre, p.precio, p.stock, c.nombre AS categoria " +
        "FROM producto p " +
        "JOIN categoria c ON p.id_categoria = c.id ";

    /** Todos los productos. */
    public List<Producto> listar() throws ExcepcionTienda {
        return consultar(SELECT_BASE + "ORDER BY p.id", null);
    }

    /** Los productos de una categoria (lista vacia si no hay). */
    public List<Producto> listarPorCategoria(int idCategoria) throws ExcepcionTienda {
        return consultar(SELECT_BASE + "WHERE p.id_categoria = ? ORDER BY p.nombre", idCategoria);
    }

    /** Un producto por su id, o null si no existe. */
    public Producto buscarPorId(int id) throws ExcepcionTienda {
        List<Producto> encontrados = consultar(SELECT_BASE + "WHERE p.id = ?", id);
        return encontrados.isEmpty() ? null : encontrados.get(0);
    }

    /** Ejecuta un SELECT con un parametro entero opcional. */
    private List<Producto> consultar(String sql, Integer parametro) throws ExcepcionTienda {
        List<Producto> productos = new ArrayList<>();
        try (Connection con = ConexionBD.getInstancia().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (parametro != null) {
                ps.setInt(1, parametro);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    productos.add(mapear(rs));
                }
            }
        } catch (SQLException ex) {
            throw new ExcepcionTienda("Error al consultar productos: " + ex.getMessage(), ex);
        }
        return productos;
    }

    private Producto mapear(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setId(rs.getInt("id"));
        p.setNombre(rs.getString("nombre"));
        p.setPrecio(rs.getInt("precio"));
        p.setStock(rs.getInt("stock"));
        p.setCategoria(rs.getString("categoria"));
        return p;
    }
}
