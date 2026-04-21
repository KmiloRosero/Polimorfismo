package notificaciones.canales;

import notificaciones.enums.EstadoNotificacion;
import notificaciones.enums.TipoNotificacion;
import notificaciones.modelo.Notificacion;

/**
 * Notificación concreta que simula el envío de un mensaje SMS.
 */
public class NotificacionSMS extends Notificacion {

    private final String numeroCelular;
    private final String codigoPais = "+57";
    private final String proveedorSMS = "TwilioUniv";
    private final int maxCaracteres = 160;

    /**
     * Crea una notificación por SMS.
     *
     * @param codigo        identificador único de la notificación
     * @param destinatario  destinatario (referencia general) de la notificación
     * @param numeroCelular número de celular del destinatario (sin código país)
     * @param mensaje       contenido del mensaje
     * @param tipo          tipo de notificación
     * @throws IllegalArgumentException si {@code numeroCelular} es nulo
     */
    public NotificacionSMS(
            String codigo,
            String destinatario,
            String numeroCelular,
            String mensaje,
            TipoNotificacion tipo
    ) {
        super(codigo, destinatario, mensaje, tipo);
        if (numeroCelular == null) {
            throw new IllegalArgumentException("numeroCelular no puede ser nulo");
        }
        this.numeroCelular = numeroCelular;
    }

    /**
     * Simula el envío del SMS por consola. Si el mensaje excede el límite, marca la notificación como FALLIDA.
     */
    @Override
    public void enviar() {
        if (!validarLongitudMensaje()) {
            System.out.println("[SMS] Advertencia: el mensaje excede " + maxCaracteres + " caracteres. No se enviará.");
            setEstado(EstadoNotificacion.FALLIDA);
            return;
        }
        System.out.println("[SMS] Enviando a " + codigoPais + numeroCelular + " | Proveedor: " + proveedorSMS);
        setEstado(EstadoNotificacion.ENVIADA);
    }

    /**
     * Retorna el detalle específico de la notificación por SMS.
     *
     * @return detalle con los datos del SMS
     */
    @Override
    public String getDetalle() {
        return "NotificacionSMS{" +
                "numeroCelular='" + numeroCelular + '\'' +
                ", codigoPais='" + codigoPais + '\'' +
                ", proveedorSMS='" + proveedorSMS + '\'' +
                ", maxCaracteres=" + maxCaracteres +
                '}';
    }

    /**
     * Valida que el mensaje no exceda el máximo de caracteres permitidos.
     *
     * @return {@code true} si {@code mensaje.length() <= maxCaracteres}; {@code false} en caso contrario
     */
    public boolean validarLongitudMensaje() {
        return mensaje.length() <= maxCaracteres;
    }
}

