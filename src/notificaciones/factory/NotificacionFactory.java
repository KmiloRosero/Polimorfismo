package notificaciones.factory;

import java.util.Map;
import java.util.UUID;

import notificaciones.canales.NotificacionEmail;
import notificaciones.canales.NotificacionMovil;
import notificaciones.canales.NotificacionSMS;
import notificaciones.enums.TipoNotificacion;
import notificaciones.modelo.Notificacion;

/**
 * Implementación de fábrica para construir notificaciones por canal.
 */
public class NotificacionFactory implements INotificacionFactory {

    /**
     * Crea una notificación según el canal indicado.
     *
     * @param tipo  tipo de notificación
     * @param canal canal de envío ("EMAIL", "SMS" o "MOVIL")
     * @param datos mapa con los datos necesarios para crear la notificación
     * @return notificación concreta
     * @throws IllegalArgumentException si el canal no existe o faltan datos
     */
    @Override
    public Notificacion crearNotificacion(TipoNotificacion tipo, String canal, Map<String, String> datos) {
        if (tipo == null || canal == null || datos == null) {
            throw new IllegalArgumentException("tipo, canal y datos no pueden ser nulos");
        }

        String canalNormalizado = canal.trim().toUpperCase();

        switch (canalNormalizado) {
            case "EMAIL":
                return crearEmail(tipo, datos);
            case "SMS":
                return crearSMS(tipo, datos);
            case "MOVIL":
                return crearMovil(tipo, datos);
            default:
                throw new IllegalArgumentException("Canal no soportado: " + canal);
        }
    }

    /**
     * Crea una notificación de tipo email leyendo los datos del mapa.
     *
     * @param tipo  tipo de notificación
     * @param datos mapa con: destinatario, mensaje, emailDestinatario, asunto, esHTML
     * @return notificación email
     */
    private Notificacion crearEmail(TipoNotificacion tipo, Map<String, String> datos) {
        String codigo = generarCodigo();
        String destinatario = requerirDato(datos, "destinatario");
        String mensaje = requerirDato(datos, "mensaje");
        String emailDestinatario = requerirDato(datos, "emailDestinatario");
        String asunto = requerirDato(datos, "asunto");
        boolean esHTML = Boolean.parseBoolean(requerirDato(datos, "esHTML"));

        return new NotificacionEmail(codigo, destinatario, emailDestinatario, asunto, mensaje, tipo, esHTML);
    }

    /**
     * Crea una notificación de tipo SMS leyendo los datos del mapa.
     *
     * @param tipo  tipo de notificación
     * @param datos mapa con: destinatario, mensaje, numeroCelular
     * @return notificación SMS
     */
    private Notificacion crearSMS(TipoNotificacion tipo, Map<String, String> datos) {
        String codigo = generarCodigo();
        String destinatario = requerirDato(datos, "destinatario");
        String mensaje = requerirDato(datos, "mensaje");
        String numeroCelular = requerirDato(datos, "numeroCelular");

        return new NotificacionSMS(codigo, destinatario, numeroCelular, mensaje, tipo);
    }

    /**
     * Crea una notificación móvil leyendo los datos del mapa.
     *
     * @param tipo  tipo de notificación
     * @param datos mapa con: destinatario, mensaje, tokenDispositivo, plataforma, urlRedireccion
     * @return notificación móvil
     */
    private Notificacion crearMovil(TipoNotificacion tipo, Map<String, String> datos) {
        String codigo = generarCodigo();
        String destinatario = requerirDato(datos, "destinatario");
        String mensaje = requerirDato(datos, "mensaje");
        String tokenDispositivo = requerirDato(datos, "tokenDispositivo");
        String plataforma = requerirDato(datos, "plataforma");
        String urlRedireccion = requerirDato(datos, "urlRedireccion");

        return new NotificacionMovil(codigo, destinatario, tokenDispositivo, plataforma, mensaje, tipo, urlRedireccion);
    }

    /**
     * Genera un código único para la notificación.
     *
     * @return código con prefijo "NOTIF-" y un UUID
     */
    private String generarCodigo() {
        return "NOTIF-" + UUID.randomUUID();
    }

    /**
     * Obtiene un dato requerido desde el mapa.
     *
     * @param datos mapa de datos
     * @param clave clave requerida
     * @return valor asociado a la clave
     * @throws IllegalArgumentException si el valor es nulo
     */
    private String requerirDato(Map<String, String> datos, String clave) {
        String valor = datos.get(clave);
        if (valor == null) {
            throw new IllegalArgumentException("Falta el dato requerido: " + clave);
        }
        return valor;
    }
}
