package Modelos;

import java.sql.*;
import Conexion.SqlServerConexion;
import Entidades.Apoderado;

public class ApoderadoModel {

    /**
     * Registra un nuevo apoderado y devuelve el ID generado.
     * @param apo El objeto Apoderado con los datos a guardar.
     * @return el ID del apoderado registrado, o -1 si hubo un error.
     */
    public int registrarApoderado(Apoderado apo) {
        int idGenerado = -1;
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            // 1. Define la SQL. Tu tabla Apoderado debe tener estos campos.
            String sql = "INSERT INTO Apoderado (nombres, telefono, email, dni) VALUES (?, ?, ?, ?)";
            
            // 2. Prepara la sentencia pidiendo que devuelva las claves generadas
            ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            ps.setString(1, apo.getNombres());
            ps.setString(2, apo.getTelefono());
            ps.setString(3, apo.getEmail());
            ps.setString(4, apo.getDni());

            ps.executeUpdate();
            
            // 3. Recuperar el ID generado
            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idGenerado = rs.getInt(1); // Obtiene el primer ID (columna 1)
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return idGenerado;
    }
    public Apoderado obtenerPorIdAlumno(int idAlumno) {
        Apoderado apo = null;
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "SELECT A.* FROM Apoderado A "
                       + "INNER JOIN Alumno AL ON A.idApoderado = AL.idApoderado "
                       + "WHERE AL.idAlumno = ?";

            ps = cn.prepareStatement(sql);
            ps.setInt(1, idAlumno);
            rs = ps.executeQuery();

            if (rs.next()) {
                apo = new Apoderado();
                apo.setIdApoderado(rs.getInt("idApoderado"));
                apo.setNombres(rs.getString("nombres"));
                apo.setTelefono(rs.getString("telefono"));
                apo.setEmail(rs.getString("email"));
                apo.setDni(rs.getString("dni"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (cn != null) cn.close(); } catch (Exception e) {}
        }

        return apo;
    }
}