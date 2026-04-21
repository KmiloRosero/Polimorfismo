package notificaciones.enums;

/**
 * Representa los tipos de notificación disponibles en el sistema universitario.
 */
public enum TipoNotificacion {
    CALIFICACIONES("Notificación de calificaciones"),
    MATRICULA("Notificación de matrícula"),
    CANCELACION_CLASE("Notificación de cancelación de clase"),
    INSCRIPCION_EVENTO("Notificación de inscripción a evento");

    private final String descripcion;

    TipoNotificacion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la descripción del tipo de notificación.
     *
     * @return descripción legible del tipo
     */
    public String getDescripcion() {
        return descripcion;
    }
}

