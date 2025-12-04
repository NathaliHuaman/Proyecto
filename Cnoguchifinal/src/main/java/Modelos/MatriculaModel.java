package Modelos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Conexion.SqlServerConexion;
import Entidades.Matricula;
import Interfaz.MatriculaInterface;

public class MatriculaModel implements MatriculaInterface {

	@Override
    public int registrarMatricula(Matricula matricula) {
        int idGenerado = -1; 
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "INSERT INTO Matricula (idAlumno, idApoderado, pagoTotal, tipoPago, direccion, observacion, tipoDescuento, tipoExcepcion) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            
            // --- IMPORTANTE: ESTO PIDE EL ID REAL A LA BASE DE DATOS ---
            ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            ps.setInt(1, matricula.getIdAlumno());
            ps.setInt(2, matricula.getIdApoderado());
            ps.setDouble(3, matricula.getPagoTotal());
            ps.setString(4, matricula.getTipoPago());
            ps.setString(5, matricula.getDireccion());
            ps.setString(6, matricula.getObservacion());
            ps.setString(7, matricula.getTipoDescuento());
            ps.setString(8, matricula.getTipoExcepcion());

            ps.executeUpdate();
            
            // --- AQUÍ CAPTURAMOS ESE ID (ej: 5, 6, 7...) ---
            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idGenerado = rs.getInt(1); 
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (cn != null) cn.close(); } catch (Exception e) {}
        }
        return idGenerado; // Devolvemos el ID correcto
    }
    @Override
    public List<Matricula> listarMatriculas() {
        List<Matricula> lista = new ArrayList<>();
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "SELECT * FROM Matricula";
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Matricula m = new Matricula();
                m.setIdMatricula(rs.getInt("idMatricula"));
                m.setIdAlumno(rs.getInt("idAlumno"));
                m.setIdApoderado(rs.getInt("idApoderado"));
                m.setPagoTotal(rs.getDouble("pagoTotal"));
                m.setTipoPago(rs.getString("tipoPago"));
                m.setDireccion(rs.getString("direccion"));
                m.setObservacion(rs.getString("observacion"));
                m.setTipoDescuento(rs.getString("tipoDescuento"));
                m.setTipoExcepcion(rs.getString("tipoExcepcion"));
                lista.add(m);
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

    @Override
    public int eliminarMatricula(int id) {
        int value = 0;
        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "DELETE FROM Matricula WHERE idMatricula = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            value = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return value;
    }

    @Override
    public Matricula obtenerPorId(int id) {
        Matricula m = null;
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "SELECT * FROM Matricula WHERE idMatricula = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                m = new Matricula();
                m.setIdMatricula(rs.getInt("idMatricula"));
                m.setIdAlumno(rs.getInt("idAlumno"));
                m.setIdApoderado(rs.getInt("idApoderado"));
                m.setPagoTotal(rs.getDouble("pagoTotal"));
                m.setTipoPago(rs.getString("tipoPago"));
                m.setDireccion(rs.getString("direccion"));
                m.setObservacion(rs.getString("observacion"));
                m.setTipoDescuento(rs.getString("tipoDescuento"));
                m.setTipoExcepcion(rs.getString("tipoExcepcion"));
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
        return m;
    }
}
