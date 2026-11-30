package cl.uss.tienda.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexion a MySQL con patron Singleton (una sola instancia)
 * y un metodo fabrica (getConexion) que entrega cada conexion.
 *
 * Taller 2: los datos de conexion se leen de variables de entorno.
 *  - En Render se definen DB_URL, DB_USER y DB_PASS (nunca en GitHub).
 *  - En tu equipo no existen, asi que se usan los valores locales de siempre.
 */
public class ConexionBD {

    private static ConexionBD instancia;

    // ---- Valores locales (NetBeans + MySQL del laboratorio) ----
    private static final String URL_LOCAL =
        "jdbc:mysql://localhost:3306/tienda?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO_LOCAL = "root";
    private static final String CLAVE_LOCAL   = "1234";

    private final String url;
    private final String usuario;
    private final String clave;

    private ConexionBD() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("No se encontro el driver de MySQL", e);
        }
        url     = leer("DB_URL",  URL_LOCAL);
        usuario = leer("DB_USER", USUARIO_LOCAL);
        clave   = leer("DB_PASS", CLAVE_LOCAL);
    }

    // Devuelve la variable de entorno, o el valor local si no existe
    private static String leer(String variable, String valorLocal) {
        String valor = System.getenv(variable);
        return (valor == null || valor.isBlank()) ? valorLocal : valor;
    }

    public static synchronized ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public Connection getConexion() throws SQLException {
        return DriverManager.getConnection(url, usuario, clave);
    }
}
