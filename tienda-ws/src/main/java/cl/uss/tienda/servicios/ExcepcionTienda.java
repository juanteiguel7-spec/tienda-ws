package cl.uss.tienda.servicios;

/**
 * Error de negocio de la tienda.
 * Cuando el servicio web la lanza, JAX-WS la envia al cliente como un SOAP Fault.
 */
public class ExcepcionTienda extends Exception {

    public ExcepcionTienda(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
