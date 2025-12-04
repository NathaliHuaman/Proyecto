package Modelos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Conexion.SqlServerConexion;
import Entidades.Mensualidad;
import Interfaz.MensualidadInterface;

public class MensualidadModel implements MensualidadInterface {

    // Meses del ciclo escolar
    private static final String[] MESES_CICLO = {
    		"Enero","Febrero","Marzo", "Abril", "Mayo", "Junio", "Julio", 
        "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    };

    // MÉTODO CRUCIAL: ESTE CREA LAS DEUDAS AUTOMÁTICAMENTE
    @Override
    public void generarMensualidades(int idMatricula, String tipoDescuento) {
        Connection cn = null;
        PreparedStatement ps = null;

        // --- LÓGICA DE PRECIOS ---
        double precioBase = 150.00;
        double montoFinal = precioBase;

        if (tipoDescuento != null) {
            switch (tipoDescuento) {
                case "Media Beca":
                    montoFinal = precioBase * 0.50; // 50% de descuento (Paga 75)
                    break;
                case "Beca Completa":
                    montoFinal = 0.00; // No paga nada
                    break;
                case "Familiar":
                    montoFinal = precioBase * 0.80; // 20% de descuento (Paga 120)
                    break;
                default: // "Ninguno" u otros
                    montoFinal = precioBase; // Paga 150
                    break;
            }
        }

        try {
            cn = SqlServerConexion.getConexion();
            // Insertamos con estado 'Pendiente'
            String sql = "INSERT INTO Mensualidad (idMatricula, mes, monto, estado) VALUES (?, ?, ?, 'Pendiente')";
            ps = cn.prepareStatement(sql);

            // Creamos una fila por cada mes
            for (String mes : MESES_CICLO) {
                ps.setInt(1, idMatricula);
                ps.setString(2, mes);
                ps.setDouble(3, montoFinal);
                ps.executeUpdate();
            }
            System.out.println("✅ Se generaron mensualidades para Matrícula ID: " + idMatricula);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); if (cn != null) cn.close(); } catch (Exception e) {}
        }
    }

    // --- LISTAR POR DNI (PARA EL BUSCADOR) ---
    @Override
    public List<Mensualidad> listarMensualidadesPorDni(String dni) {
        List<Mensualidad> lista = new ArrayList<>();
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            // UNIMOS LAS TABLAS: Mensualidad -> Matricula -> Alumno
            String sql = "SELECT m.idMensualidad, m.idMatricula, m.mes, m.monto, m.estado, m.fechaPago " +
                         "FROM Mensualidad m " +
                         "JOIN Matricula mat ON m.idMatricula = mat.idMatricula " +
                         "JOIN Alumno a ON mat.idAlumno = a.idAlumno " +
                         "WHERE a.dni = ?";
            
            ps = cn.prepareStatement(sql);
            ps.setString(1, dni);
            rs = ps.executeQuery();

            while (rs.next()) {
                Mensualidad men = new Mensualidad();
                men.setIdMensualidad(rs.getInt("idMensualidad"));
                men.setIdMatricula(rs.getInt("idMatricula"));
                men.setMes(rs.getString("mes"));
                men.setMonto(rs.getDouble("monto"));
                men.setEstado(rs.getString("estado"));
                men.setFechaPago(rs.getDate("fechaPago"));
                lista.add(men);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (cn != null) cn.close(); } catch (Exception e) {}
        }
        return lista;
    }

    // --- PAGAR ---
    @Override
    public int pagarMensualidad(int idMensualidad) {
        int result = 0;
        Connection cn = null;
        PreparedStatement ps = null;
        try {
            cn = SqlServerConexion.getConexion();
            String sql = "UPDATE Mensualidad SET estado = 'Pagado', fechaPago = GETDATE() WHERE idMensualidad = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, idMensualidad);
            result = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
             try { if (ps != null) ps.close(); if (cn != null) cn.close(); } catch (Exception e) {}
        }
        return result;
    }

	@Override
	public int editarMontoMensualidad(int idMensualidad, double nuevoMonto) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int eliminarMensualidad(int idMensualidad) {
		// TODO Auto-generated method stub
		return 0;
	}
	public int anularMensualidad(int idMensualidad) {
        int result = 0;
        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = SqlServerConexion.getConexion();
            // Volvemos el estado a 'Pendiente' y borramos la fecha (NULL)
            String sql = "UPDATE Mensualidad SET estado = 'Pendiente', fechaPago = NULL WHERE idMensualidad = ?";
            
            ps = cn.prepareStatement(sql);
            ps.setInt(1, idMensualidad);
            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
             try { if (ps != null) ps.close(); if (cn != null) cn.close(); } catch (Exception e) {}
        }
        return result;
    }
}