package cl.uss.tienda.model;

/**
 * Un producto tal como lo entrega el servicio web.
 * JAXB y Gson lo convierten en XML y JSON a partir de sus getters.
 */
public class Producto {

    private int id;
    private String nombre;
    private int precio;
    private int stock;
    private String categoria;

    public Producto() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getPrecio() { return precio; }
    public void setPrecio(int precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}
