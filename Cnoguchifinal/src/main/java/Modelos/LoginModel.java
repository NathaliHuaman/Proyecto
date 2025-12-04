package Modelos;

import java.sql.*;
import Conexion.SqlServerConexion;
import Entidades.Usuarios;
import Interfaz.LoginInterface;

public class LoginModel implements LoginInterface {
    @Override
    public Usuarios validar(String nombre, String clave) {
        Usuarios u = null;
        String sql = "SELECT idUsuario, nombre, clave, rol FROM Usuario WHERE nombre=? AND clave=?";
        try (Connection cn = SqlServerConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, clave);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u = new Usuarios();
                    u.setIdUsuario(rs.getInt("idUsuario"));
                    u.setNombre(rs.getString("nombre"));
                    u.setClave(rs.getString("clave"));
                    u.setRol(rs.getString("rol"));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return u;
    }

    @Override
    public Usuarios obtenerPorNombre(String nombre) {
        // opcional…
        return null;
    }
}