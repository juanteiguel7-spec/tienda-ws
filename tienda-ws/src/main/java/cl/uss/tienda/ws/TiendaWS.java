package cl.uss.tienda.ws;

import cl.uss.tienda.dao.ProductoDAO;
import cl.uss.tienda.dao.VentaDAO;
import cl.uss.tienda.model.Producto;
import cl.uss.tienda.servicios.ExcepcionTienda;

import java.util.List;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

/** Servicio web SOAP de la tienda (Solemne 3, Partes 1 y 2). */
@WebService(serviceName = "TiendaService")
public class TiendaWS {

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final VentaDAO ventaDAO = new VentaDAO();

    @WebMethod(operationName = "listarProductos")
    public List<Producto> listarProductos() throws ExcepcionTienda {
        return productoDAO.listar();
    }

    @WebMethod(operationName = "buscarProducto")
    public Producto buscarProducto(@WebParam(name = "id") int id) throws ExcepcionTienda {
        Producto producto = productoDAO.buscarPorId(id);
        if (producto == null) {
            throw new ExcepcionTienda("No existe un producto con id " + id, null);
        }
        return producto;
    }

    @WebMethod(operationName = "listarPorCategoria")
    public List<Producto> listarPorCategoria(@WebParam(name = "idCategoria") int idCategoria)
            throws ExcepcionTienda {
        List<Producto> productos = productoDAO.listarPorCategoria(idCategoria);
        if (productos.isEmpty()) {
            throw new ExcepcionTienda("No hay productos en la categoria " + idCategoria, null);
        }
        return productos;
    }

    @WebMethod(operationName = "registrarVenta")
    public int registrarVenta(@WebParam(name = "idProducto") int idProducto,
                              @WebParam(name = "cantidad") int cantidad) throws ExcepcionTienda {
        if (cantidad <= 0) {
            throw new ExcepcionTienda("La cantidad debe ser mayor que cero", null);
        }
        return ventaDAO.registrar(idProducto, cantidad);
    }
}
