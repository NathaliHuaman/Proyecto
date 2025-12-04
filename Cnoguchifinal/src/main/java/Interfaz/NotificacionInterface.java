package Interfaz;

import java.util.List;
import Entidades.Notificacion;

public interface NotificacionInterface {
    public List<Notificacion> listarNotificaciones();
    public int registrarNotificacion(Notificacion n);
    public int actualizarNotificacion(Notificacion n);
    public int eliminarNotificacion(int idNotificacion);
    public Notificacion obtenerPorId(int idNotificacion);
}
