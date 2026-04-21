import java.util.HashMap;
import java.util.List;
import java.util.Map;

import notificaciones.enums.EstadoNotificacion;
import notificaciones.enums.TipoNotificacion;
import notificaciones.factory.NotificacionFactory;
import notificaciones.servicio.SistemaNotificaciones;
import notificaciones.modelo.Notificacion;

public class Main {

    public static void main(String[] args) {
        // 1) Crear una instancia de la fábrica de notificaciones.
        NotificacionFactory factory = new NotificacionFactory();

        // 2) Crear el sistema central de notificaciones usando la fábrica.
        SistemaNotificaciones sistema = new SistemaNotificaciones(factory);

        // 3) Enviar una notificación por cada canal, preparando un Map<String, String> con los datos requeridos.

        // 3.a) Email: Publicación de calificaciones
        Map<String, String> datosEmailCalificaciones = new HashMap<>();
        datosEmailCalificaciones.put("destinatario", "Juan Pérez");
        datosEmailCalificaciones.put("emailDestinatario", "juan@universidad.edu");
        datosEmailCalificaciones.put("asunto", "Tus calificaciones del semestre");
        datosEmailCalificaciones.put("esHTML", "false");
        datosEmailCalificaciones.put("mensaje", "Hola Juan, ya están disponibles tus calificaciones del semestre.");
        sistema.enviarNotificacion(TipoNotificacion.CALIFICACIONES, "EMAIL", datosEmailCalificaciones);

        // 3.b) SMS: Recordatorio de pago de matrícula
        Map<String, String> datosSmsMatricula = new HashMap<>();
        datosSmsMatricula.put("destinatario", "María Gómez");
        datosSmsMatricula.put("numeroCelular", "3001234567");
        datosSmsMatricula.put("mensaje", "Recordatorio: tu pago de matrícula está pendiente. Por favor realiza el pago a la brevedad.");
        sistema.enviarNotificacion(TipoNotificacion.MATRICULA, "SMS", datosSmsMatricula);

        // 3.c) Notificación móvil: Cancelación de clase
        Map<String, String> datosMovilCancelacion = new HashMap<>();
        datosMovilCancelacion.put("destinatario", "Carlos López");
        datosMovilCancelacion.put("tokenDispositivo", "tok_abc123xyz");
        datosMovilCancelacion.put("plataforma", "ANDROID");
        datosMovilCancelacion.put("urlRedireccion", "app://universidad/clases");
        datosMovilCancelacion.put("mensaje", "Aviso: tu clase programada para hoy ha sido cancelada.");
        sistema.enviarNotificacion(TipoNotificacion.CANCELACION_CLASE, "MOVIL", datosMovilCancelacion);

        // 3.d) Email: Confirmación de inscripción a evento
        Map<String, String> datosEmailEvento = new HashMap<>();
        datosEmailEvento.put("destinatario", "Ana Torres");
        datosEmailEvento.put("emailDestinatario", "ana@est.universidad.edu");
        datosEmailEvento.put("asunto", "Inscripción confirmada: Feria de Ciencias");
        datosEmailEvento.put("esHTML", "true");
        datosEmailEvento.put("mensaje", "<p>Hola Ana, tu inscripción a la <strong>Feria de Ciencias</strong> ha sido confirmada.</p>");
        sistema.enviarNotificacion(TipoNotificacion.INSCRIPCION_EVENTO, "EMAIL", datosEmailEvento);

        // 4) Mostrar el historial completo.
        System.out.println("\n=== HISTORIAL COMPLETO ===");
        sistema.mostrarHistorial();

        // 5) Filtrar y mostrar las notificaciones con estado ENVIADA.
        System.out.println("\n=== FILTRADAS: ESTADO ENVIADA ===");
        List<Notificacion> enviadas = sistema.filtrarPorEstado(EstadoNotificacion.ENVIADA);
        for (Notificacion notificacion : enviadas) {
            System.out.println(notificacion);
        }

        // 6) Filtrar y mostrar las notificaciones de tipo CALIFICACIONES.
        System.out.println("\n=== FILTRADAS: TIPO CALIFICACIONES ===");
        List<Notificacion> calificaciones = sistema.filtrarPorTipo(TipoNotificacion.CALIFICACIONES);
        for (Notificacion notificacion : calificaciones) {
            System.out.println(notificacion);
        }
    }
}
