package notificaciones.servicio;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import notificaciones.enums.EstadoNotificacion;
import notificaciones.enums.TipoNotificacion;
import notificaciones.factory.INotificacionFactory;
import notificaciones.modelo.Notificacion;

/**
 * Servicio central que orquesta la creación, envío y registro de notificaciones.
 */
public class SistemaNotificaciones {

    private final List<Notificacion> historial = new ArrayList<>();
    private final INotificacionFactory factory;

    /**
     * Crea el sistema de notificaciones.
     *
     * @param factory fábrica utilizada para construir notificaciones
     * @throws IllegalArgumentException si {@code factory} es nulo
     */
    public SistemaNotificaciones(INotificacionFactory factory) {
        if (factory == null) {
            throw new IllegalArgumentException("factory no puede ser nulo");
        }
        this.factory = factory;
    }

    /**
     * Crea, envía y registra una notificación en el historial.
     *
     * @param tipo  tipo de notificación
     * @param canal canal de envío (por ejemplo: "EMAIL", "SMS" o "MOVIL")
     * @param datos mapa con los datos necesarios para construir la notificación
     * @return notificación creada
     */
    public Notificacion enviarNotificacion(TipoNotificacion tipo, String canal, Map<String, String> datos) {
        Notificacion notificacion = factory.crearNotificacion(tipo, canal, datos);
        notificacion.enviar();
        historial.add(notificacion);
        return notificacion;
    }

    /**
     * Obtiene el historial de notificaciones registradas.
     *
     * @return lista con las notificaciones registradas
     */
    public List<Notificacion> getHistorial() {
        return new ArrayList<>(historial);
    }

    /**
     * Filtra el historial por tipo de notificación.
     *
     * @param tipo tipo a filtrar
     * @return lista de notificaciones del tipo indicado
     */
    public List<Notificacion> filtrarPorTipo(TipoNotificacion tipo) {
        List<Notificacion> resultado = new ArrayList<>();
        for (Notificacion notificacion : historial) {
            if (notificacion.getTipo() == tipo) {
                resultado.add(notificacion);
            }
        }
        return resultado;
    }

    /**
     * Filtra el historial por estado de notificación.
     *
     * @param estado estado a filtrar
     * @return lista de notificaciones con el estado indicado
     */
    public List<Notificacion> filtrarPorEstado(EstadoNotificacion estado) {
        List<Notificacion> resultado = new ArrayList<>();
        for (Notificacion notificacion : historial) {
            if (Objects.equals(notificacion.getEstado(), estado)) {
                resultado.add(notificacion);
            }
        }
        return resultado;
    }

    /**
     * Muestra en consola el historial de notificaciones.
     */
    public void mostrarHistorial() {
        if (historial.isEmpty()) {
            System.out.println("No hay notificaciones registradas.");
            return;
        }
        for (Notificacion notificacion : historial) {
            System.out.println(notificacion);
        }
    }
}

