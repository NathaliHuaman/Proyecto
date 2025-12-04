package Modelos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Conexion.SqlServerConexion;
import Entidades.Pago;
import Interfaz.PagoInterface;

public class PagoModel implements PagoInterface { //funciones prometidas de la interfaz

	//model es el cómo del qué de la interfaz
    @Override
    public int registrar(Pago p) {
        int newId = -1; //si sale mal el registro asigna -1 como id
        String sql = "INSERT INTO Pago (fecha, monto, medioPago, nroComprobante, idAlumno) VALUES (?, ?, ?, ?, ?)";
        try (Connection cn = SqlServerConexion.getConexion(); //conecta bd
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        													//devuelve id que se genere
        	
        	java.sql.Timestamp fecha = (p.getFecha() != null) ? p.getFecha() : java.sql.Timestamp.valueOf(java.time.LocalDateTime.now());
            ps.setTimestamp(1, fecha);
        	ps.setDouble(2, p.getMonto()); //lee el valor guardado en XYZ (getXYZ)y se setea en el ps para el segundo "?" 
            ps.setString(3, p.getMedioPago());//same
            ps.setString(4, p.getNroComprobante());//same
            ps.setInt(5, p.getIdAlumno());//same
            int rows = ps.executeUpdate();						//intenta insertar y
            if (rows > 0) {										//si se insertó la fila (row>0)
                try (ResultSet rs = ps.getGeneratedKeys()) {	//entonces pide id a bd
                    if (rs.next()) newId = rs.getInt(1);		//si hay algo p/leer enmtonces lo lee
                }
            }
        	} catch (Exception e) { e.printStackTrace(); }		//si hay error se queda en -1
        return newId;											//sino devuelve el  id qeu se creó
    }

    @Override
    public int actualizar(Pago p) {
        String sql = "UPDATE Pago SET fecha=?, monto=?, medioPago=?, nroComprobante=?, idAlumno=? WHERE idPago=?";
        try (Connection cn = SqlServerConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setTimestamp(1, p.getFecha());
            ps.setDouble(2, p.getMonto());
            ps.setString(3, p.getMedioPago());
            ps.setString(4, p.getNroComprobante());
            ps.setInt(5, p.getIdAlumno());
            ps.setInt(6, p.getIdPago());
            return ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return 0;											//cuandop no encontró un pagocon ese id
    }

    @Override
    public int eliminar(int idPago) {								//recibe el id a borrar
        String sql = "DELETE FROM Pago WHERE idPago=?";				//orden
        try (Connection cn = SqlServerConexion.getConexion();		//abre conex. bd
             PreparedStatement ps = cn.prepareStatement(sql)) {		
            ps.setInt(1, idPago);									//pone el id a borrar
            return ps.executeUpdate();								
        } catch (Exception e) { e.printStackTrace(); }				
        return 0;													//si no encontró ese id
    }

    @Override
    public Pago obtenerPorId(int idPago) {
        String sql = "SELECT idPago, fecha, monto, medioPago, nroComprobante, idAlumno FROM Pago WHERE idPago=?";
        try (Connection cn = SqlServerConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idPago);									//poen el id a buscar
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapPago(rs);					//y convierte la fila a ojbPago 
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;												//si no hay id -> null
    }

    @Override
    public List<Pago> listar() {
        List<Pago> lista = new ArrayList<>();						//new lista para meter los fatos de abajo
        String sql = "SELECT idPago, fecha, monto, medioPago, nroComprobante, idAlumno FROM Pago ORDER BY idPago DESC";
        try (Connection cn = SqlServerConexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {					//ejecuta y da lista con las filas encontradas
            while (rs.next()) lista.add(mapPago(rs));				//va filaxfila 
        } catch (Exception e) { e.printStackTrace(); }
        return lista;												//da la lista
    }

    @Override
    public List<Pago> listarPorAlumno(int idAlumno) {				
        List<Pago> lista = new ArrayList<>();						//new list
        String sql = "SELECT idPago, fecha, monto, medioPago, nroComprobante, idAlumno FROM Pago WHERE idAlumno=? ORDER BY idPago DESC";
        try (Connection cn = SqlServerConexion.getConexion();		//conex
             PreparedStatement ps = cn.prepareStatement(sql)) {		//prepara consulta
            ps.setInt(1, idAlumno);									//pone el id a buscar
            try (ResultSet rs = ps.executeQuery()) {				//ejecuta
                while (rs.next()) lista.add(mapPago(rs));			//si hya algo que leer lo agrega a la lista
            }
        } catch (Exception e) { e.printStackTrace(); }				//error si no hay nada
        return lista;												//da la lista hecha
    }

    private Pago mapPago(ResultSet rs) throws Exception {			//recibe fila rs y devuelve pago compelto
        Pago p = new Pago();										//crea pago para llenar los campos
        p.setIdPago(rs.getInt("idPago"));							//lee idPago de la fila rs y guarda con set
        p.setFecha(rs.getTimestamp("fecha"));						
        p.setMonto(rs.getDouble("monto"));							
        p.setMedioPago(rs.getString("medioPago"));					
        p.setNroComprobante(rs.getString("nroComprobante"));		
        p.setIdAlumno(rs.getInt("idAlumno"));						
        return p;													//devuelvev pago completo
    }
}