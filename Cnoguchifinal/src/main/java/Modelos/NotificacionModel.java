package Modelos;

import java.sql.*;
import java.util.*;

import Conexion.SqlServerConexion;
import Entidades.Notificacion;
import Interfaz.NotificacionInterface;

public class NotificacionModel implements NotificacionInterface {

    @Override
    public List<Notificacion> listarNotificaciones() {
        List<Notificacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM Notificacion";

        try (Connection con = SqlServerConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Notificacion n = new Notificacion();
                n.setIdNotificacion(rs.getInt("idNotificacion"));
                n.setMensaje(rs.getString("mensaje"));
                n.setFechaEnvio(rs.getDate("fechaEnvio"));
                n.setMedio(rs.getString("medio"));
                n.setIdAlumno(rs.getInt("idAlumno"));
                n.setIdUsuario(rs.getInt("idUsuario"));

                lista.add(n);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public int registrarNotificacion(Notificacion n) {
        int r = 0;
        String sql = "INSERT INTO Notificacion(mensaje, fechaEnvio, medio, idAlumno, idUsuario) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = SqlServerConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, n.getMensaje());
            ps.setDate(2, new java.sql.Date(n.getFechaEnvio().getTime()));
            ps.setString(3, n.getMedio());
            ps.setInt(4, n.getIdAlumno());
            ps.setInt(5, n.getIdUsuario());

            r = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return r;
    }

    @Override
    public int actualizarNotificacion(Notificacion n) {
        int r = 0;
        String sql = "UPDATE Notificacion SET mensaje=?, fechaEnvio=?, medio=?, idAlumno=?, idUsuario=? WHERE idNotificacion=?";

        try (Connection con = SqlServerConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, n.getMensaje());
            ps.setDate(2, new java.sql.Date(n.getFechaEnvio().getTime()));
            ps.setString(3, n.getMedio());
            ps.setInt(4, n.getIdAlumno());
            ps.setInt(5, n.getIdUsuario());
            ps.setInt(6, n.getIdNotificacion());

            r = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return r;
    }

    @Override
    public int eliminarNotificacion(int idNotificacion) {
        int r = 0;
        String sql = "DELETE FROM Notificacion WHERE idNotificacion=?";

        try (Connection con = SqlServerConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idNotificacion);
            r = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return r;
    }

    @Override
    public Notificacion obtenerPorId(int idNotificacion) {
        Notificacion n = null;
        String sql = "SELECT * FROM Notificacion WHERE idNotificacion=?";

        try (Connection con = SqlServerConexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idNotificacion);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                n = new Notificacion();
                n.setIdNotificacion(rs.getInt("idNotificacion"));
                n.setMensaje(rs.getString("mensaje"));
                n.setFechaEnvio(rs.getDate("fechaEnvio"));
                n.setMedio(rs.getString("medio"));
                n.setIdAlumno(rs.getInt("idAlumno"));
                n.setIdUsuario(rs.getInt("idUsuario"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return n;
    }
}
