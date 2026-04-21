package notificaciones.modelo;

import java.time.LocalDateTime;

import notificaciones.enums.EstadoNotificacion;
import notificaciones.enums.TipoNotificacion;

/**
 * Clase base para representar una notificación universitaria.
 * <p>
 * Contiene los datos comunes del mensaje y define el contrato que deben
 * implementar las notificaciones concretas para su envío y detalle.
 */
public abstract class Notificacion {

    protected String codigo;
    protected String destinatario;
    protected String mensaje;
    protected LocalDateTime fechaEnvio;
    protected EstadoNotificacion estado;
    protected TipoNotificacion tipo;

    /**
     * Construye una notificación con la información básica.
     *
     * @param codigo       identificador único de la notificación
     * @param destinatario destinatario de la notificación
     * @param mensaje      contenido del mensaje
     * @param tipo         tipo de notificación
     * @throws IllegalArgumentException si {@code codigo}, {@code destinatario}, {@code mensaje} o {@code tipo} son nulos
     */
    protected Notificacion(String codigo, String destinatario, String mensaje, TipoNotificacion tipo) {
        if (codigo == null || destinatario == null || mensaje == null || tipo == null) {
            throw new IllegalArgumentException("codigo, destinatario, mensaje y tipo no pueden ser nulos");
        }
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.mensaje = mensaje;
        this.tipo = tipo;
        this.fechaEnvio = LocalDateTime.now();
        this.estado = EstadoNotificacion.PENDIENTE;
    }

    /**
     * Obtiene el código de la notificación.
     *
     * @return código
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Obtiene el destinatario de la notificación.
     *
     * @return destinatario
     */
    public String getDestinatario() {
        return destinatario;
    }

    /**
     * Obtiene el mensaje de la notificación.
     *
     * @return mensaje
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     * Obtiene la fecha de envío asignada a la notificación.
     *
     * @return fecha de envío
     */
    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    /**
     * Obtiene el estado actual de la notificación.
     *
     * @return estado
     */
    public EstadoNotificacion getEstado() {
        return estado;
    }

    /**
     * Obtiene el tipo de la notificación.
     *
     * @return tipo
     */
    public TipoNotificacion getTipo() {
        return tipo;
    }

    /**
     * Actualiza el estado de la notificación.
     *
     * @param estado nuevo estado
     * @throws IllegalArgumentException si {@code estado} es nulo
     */
    public void setEstado(EstadoNotificacion estado) {
        if (estado == null) {
            throw new IllegalArgumentException("estado no puede ser nulo");
        }
        this.estado = estado;
    }

    /**
     * Retorna una representación en texto con los datos principales.
     *
     * @return texto con código, tipo, destinatario, estado y fecha
     */
    @Override
    public String toString() {
        return "Notificacion{" +
                "codigo='" + codigo + '\'' +
                ", tipo=" + tipo +
                ", destinatario='" + destinatario + '\'' +
                ", estado=" + estado +
                ", fechaEnvio=" + fechaEnvio +
                '}';
    }

    /**
     * Ejecuta la lógica de envío de la notificación.
     */
    public abstract void enviar();

    /**
     * Provee un detalle específico de la notificación concreta.
     *
     * @return detalle de la notificación
     */
    public abstract String getDetalle();
}

