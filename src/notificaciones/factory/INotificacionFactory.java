package notificaciones.factory;

import java.util.Map;

import notificaciones.enums.TipoNotificacion;
import notificaciones.modelo.Notificacion;

/**
 * Define un contrato para la creación de notificaciones según su tipo y canal.
 */
public interface INotificacionFactory {

    /**
     * Crea una notificación a partir del tipo, el canal y un conjunto de datos.
     *
     * @param tipo  tipo de notificación
     * @param canal canal de envío (por ejemplo: "EMAIL", "SMS" o "MOVIL")
     * @param datos mapa con los datos requeridos para construir la notificación
     * @return instancia concreta de {@link Notificacion}
     */
    Notificacion crearNotificacion(TipoNotificacion tipo, String canal, Map<String, String> datos);
}

