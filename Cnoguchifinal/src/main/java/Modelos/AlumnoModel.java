package Modelos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Conexion.SqlServerConexion;
import Entidades.Alumno;
import Entidades.Matricula;

public class AlumnoModel {

    /**
     * Registra un nuevo alumno y devuelve el ID generado.
     * @param alu El objeto Alumno con los datos a guardar.
     * @return el ID del alumno registrado, o -1 si hubo un error.
     */
    public int registrarAlumno(Alumno alu) {
        int idGenerado = -1;
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            // 1. Define la SQL. Tu tabla Alumno debe tener estos campos.
            String sql = "INSERT INTO Alumno (nombres, apellidos, fechaNacimiento, dni, idApoderado) VALUES (?, ?, ?, ?, ?)";
            
            // 2. Prepara la sentencia pidiendo las claves generadas
            ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            ps.setString(1, alu.getNombres());
            ps.setString(2, alu.getApellidos());
            ps.setDate(3, alu.getFechaNacimiento()); // Tipo java.sql.Date
            ps.setString(4, alu.getDni());
            ps.setInt(5, alu.getIdApoderado());

            ps.executeUpdate();
            
            // 3. Recuperar el ID
            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idGenerado = rs.getInt(1);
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
    public List<Alumno> listarAlumno(){
    	
    	List<Alumno> lista = new ArrayList<>();
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            
            // 1. SQL simple, solo de la tabla Alumno (como pediste)
            String sql = "SELECT * FROM Alumno";
                         
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();

            // 2. Recorremos los resultados
            while (rs.next()) {
                // Necesitas el constructor vacío en Alumno.java
                Alumno alu = new Alumno(); 
                
                // 3. Llenamos el objeto Alumno
                alu.setIdAlumno(rs.getInt("idAlumno"));
                alu.setNombres(rs.getString("nombres"));
                alu.setApellidos(rs.getString("apellidos"));
                alu.setFechaNacimiento(rs.getDate("fechaNacimiento"));
                alu.setDni(rs.getString("dni"));
                alu.setIdApoderado(rs.getInt("idApoderado")); // <-- Será solo el número ID
                
                lista.add(alu);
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
        return lista;
    }
    public Alumno obtenerAlumnoPorId(int id) {
        Alumno alu = null;
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "SELECT * FROM Alumno WHERE idAlumno = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                alu = new Alumno();
                alu.setIdAlumno(rs.getInt("idAlumno"));
                alu.setNombres(rs.getString("nombres"));
                alu.setApellidos(rs.getString("apellidos"));
                alu.setFechaNacimiento(rs.getDate("fechaNacimiento"));
                alu.setDni(rs.getString("dni"));
                alu.setIdApoderado(rs.getInt("idApoderado"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // ... (cierre de conexión) ...
        }
        return alu;
    }

    // --- MÉTODO NUEVO 2: ACTUALIZAR ---
    public int actualizarAlumno(Alumno alu) {
        int value = 0;
        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "UPDATE Alumno SET nombres = ?, apellidos = ?, fechaNacimiento = ?, dni = ?, idApoderado = ? " +
                         "WHERE idAlumno = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, alu.getNombres());
            ps.setString(2, alu.getApellidos());
            ps.setDate(3, alu.getFechaNacimiento());
            ps.setString(4, alu.getDni());
            ps.setInt(5, alu.getIdApoderado());
            ps.setInt(6, alu.getIdAlumno()); // El ID va al final, en el WHERE

            value = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // ... (cierre de conexión) ...
        }
        return value;
    }

    	
    }
    
