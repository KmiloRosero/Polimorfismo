package notificaciones.enums;

/**
 * Representa el estado de una notificación en el flujo de envío.
 */
public enum EstadoNotificacion {
    PENDIENTE("Pendiente"),
    ENVIADA("Enviada"),
    FALLIDA("Fallida"),
    CANCELADA("Cancelada");

    private final String etiqueta;

    EstadoNotificacion(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    /**
     * Obtiene la etiqueta del estado de la notificación.
     *
     * @return etiqueta legible del estado
     */
    public String getEtiqueta() {
        return etiqueta;
    }
}

