package notificaciones.canales;

import notificaciones.enums.EstadoNotificacion;
import notificaciones.enums.TipoNotificacion;
import notificaciones.modelo.Notificacion;

/**
 * Notificación concreta que simula el envío de un mensaje por correo electrónico.
 */
public class NotificacionEmail extends Notificacion {

    private final String emailDestinatario;
    private final String asunto;
    private final boolean esHTML;
    private final String servidorSMTP = "smtp.universidad.edu";

    /**
     * Crea una notificación por email con la información necesaria para el envío.
     *
     * @param codigo            identificador único de la notificación
     * @param destinatario      destinatario (referencia general) de la notificación
     * @param emailDestinatario correo del destinatario
     * @param asunto            asunto del email
     * @param mensaje           contenido del mensaje
     * @param tipo              tipo de notificación
     * @param esHTML            indica si el contenido se interpreta como HTML
     * @throws IllegalArgumentException si {@code emailDestinatario} o {@code asunto} son nulos
     */
    public NotificacionEmail(
            String codigo,
            String destinatario,
            String emailDestinatario,
            String asunto,
            String mensaje,
            TipoNotificacion tipo,
            boolean esHTML
    ) {
        super(codigo, destinatario, mensaje, tipo);
        if (emailDestinatario == null || asunto == null) {
            throw new IllegalArgumentException("emailDestinatario y asunto no pueden ser nulos");
        }
        this.emailDestinatario = emailDestinatario;
        this.asunto = asunto;
        this.esHTML = esHTML;
    }

    /**
     * Simula el envío del email por consola y actualiza el estado a ENVIADA.
     */
    @Override
    public void enviar() {
        System.out.println("[EMAIL] Enviando a " + emailDestinatario + " | Asunto: " + asunto + " | Servidor: " + servidorSMTP);
        setEstado(EstadoNotificacion.ENVIADA);
    }

    /**
     * Retorna el detalle específico de la notificación por email.
     *
     * @return detalle con los datos del email
     */
    @Override
    public String getDetalle() {
        return "NotificacionEmail{" +
                "emailDestinatario='" + emailDestinatario + '\'' +
                ", asunto='" + asunto + '\'' +
                ", esHTML=" + esHTML +
                ", servidorSMTP='" + servidorSMTP + '\'' +
                '}';
    }

    /**
     * Obtiene el correo del destinatario.
     *
     * @return email del destinatario
     */
    public String getEmailDestinatario() {
        return emailDestinatario;
    }

    /**
     * Obtiene el asunto del email.
     *
     * @return asunto
     */
    public String getAsunto() {
        return asunto;
    }

    /**
     * Indica si el contenido del email se interpreta como HTML.
     *
     * @return {@code true} si es HTML; {@code false} en caso contrario
     */
    public boolean isEsHTML() {
        return esHTML;
    }

    /**
     * Obtiene el servidor SMTP usado para el envío.
     *
     * @return servidor SMTP
     */
    public String getServidorSMTP() {
        return servidorSMTP;
    }
}

