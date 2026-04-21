package notificaciones.canales;

import notificaciones.enums.EstadoNotificacion;
import notificaciones.enums.TipoNotificacion;
import notificaciones.modelo.Notificacion;

/**
 * Notificación concreta que simula el envío de una notificación push a un dispositivo móvil.
 */
public class NotificacionMovil extends Notificacion {

    private final String tokenDispositivo;
    private final String plataforma;
    private final String icono = "ic_universidad";
    private final String urlRedireccion;

    /**
     * Crea una notificación móvil con los datos necesarios para el envío.
     *
     * @param codigo          identificador único de la notificación
     * @param destinatario    destinatario (referencia general) de la notificación
     * @param tokenDispositivo token del dispositivo
     * @param plataforma      plataforma del dispositivo ("ANDROID" o "IOS")
     * @param mensaje         contenido del mensaje
     * @param tipo            tipo de notificación
     * @param urlRedireccion  URL a la que redirige la notificación
     * @throws IllegalArgumentException si {@code tokenDispositivo}, {@code plataforma} o {@code urlRedireccion} son nulos
     * @throws IllegalArgumentException si {@code plataforma} no es "ANDROID" ni "IOS"
     */
    public NotificacionMovil(
            String codigo,
            String destinatario,
            String tokenDispositivo,
            String plataforma,
            String mensaje,
            TipoNotificacion tipo,
            String urlRedireccion
    ) {
        super(codigo, destinatario, mensaje, tipo);
        if (tokenDispositivo == null || plataforma == null || urlRedireccion == null) {
            throw new IllegalArgumentException("tokenDispositivo, plataforma y urlRedireccion no pueden ser nulos");
        }
        if (!"ANDROID".equals(plataforma) && !"IOS".equals(plataforma)) {
            throw new IllegalArgumentException("plataforma debe ser ANDROID o IOS");
        }
        this.tokenDispositivo = tokenDispositivo;
        this.plataforma = plataforma;
        this.urlRedireccion = urlRedireccion;
    }

    /**
     * Simula el envío de una notificación push por consola y actualiza el estado a ENVIADA.
     */
    @Override
    public void enviar() {
        System.out.println("[MOVIL/" + plataforma + "] Push a token: " + tokenDispositivo + " | Ícono: " + icono + " | URL: " + urlRedireccion);
        setEstado(EstadoNotificacion.ENVIADA);
    }

    /**
     * Retorna el detalle específico de la notificación móvil.
     *
     * @return detalle con los datos del push
     */
    @Override
    public String getDetalle() {
        return "NotificacionMovil{" +
                "tokenDispositivo='" + tokenDispositivo + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", icono='" + icono + '\'' +
                ", urlRedireccion='" + urlRedireccion + '\'' +
                '}';
    }

    /**
     * Obtiene el token del dispositivo.
     *
     * @return token del dispositivo
     */
    public String getTokenDispositivo() {
        return tokenDispositivo;
    }

    /**
     * Obtiene la plataforma del dispositivo.
     *
     * @return plataforma ("ANDROID" o "IOS")
     */
    public String getPlataforma() {
        return plataforma;
    }

    /**
     * Obtiene el ícono configurado para la notificación.
     *
     * @return nombre del ícono
     */
    public String getIcono() {
        return icono;
    }

    /**
     * Obtiene la URL de redirección.
     *
     * @return URL de redirección
     */
    public String getUrlRedireccion() {
        return urlRedireccion;
    }
}

