package cl.uss.tienda.api;

import cl.uss.tienda.dao.ProductoDAO;
import cl.uss.tienda.model.Producto;
import cl.uss.tienda.servicios.ExcepcionTienda;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.util.Map;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Los mismos productos del servicio SOAP, en JSON.
 *   /api/productos       -> todos
 *   /api/productos?id=1  -> uno
 */
@WebServlet("/api/productos")
public class ProductosJsonServlet extends HttpServlet {

    private final ProductoDAO dao = new ProductoDAO();
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        String id = req.getParameter("id");
        try {
            if (id == null) {
                responder(resp, 200, dao.listar());
                return;
            }
            Producto producto = dao.buscarPorId(Integer.parseInt(id));
            if (producto == null) {
                responder(resp, 404, Map.of("error", "No existe un producto con id " + id));
            } else {
                responder(resp, 200, producto);
            }
        } catch (NumberFormatException e) {
            responder(resp, 400, Map.of("error", "El id debe ser un numero"));
        } catch (ExcepcionTienda e) {
            responder(resp, 500, Map.of("error", e.getMessage()));
        }
    }

    private void responder(HttpServletResponse resp, int estado, Object datos) throws IOException {
        resp.setStatus(estado);
        resp.getWriter().write(gson.toJson(datos));
    }
}
