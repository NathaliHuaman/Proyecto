package Modelos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Conexion.SqlServerConexion;
import Entidades.Usuarios;
import Interfaz.Usuariointerfas;

public class Usuariosmodel implements Usuariointerfas {

    @Override
    public int createUsuarios(Usuarios usuario) {
        int value = 0;
        Connection cn = null;
        PreparedStatement psm = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "INSERT INTO Usuario (nombre, clave, rol) VALUES (?, ?, ?)";
            psm = cn.prepareStatement(sql);
            psm.setString(1, usuario.getNombre());
            psm.setString(2, usuario.getClave());
            psm.setString(3, usuario.getRol());

            value = psm.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (psm != null) psm.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return value;
    }

    @Override
    public List<Usuarios> listUsuario() {

        List<Usuarios> lista = new ArrayList<>();
        Connection cn = null;
        PreparedStatement psm = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "SELECT * FROM Usuario";
            psm = cn.prepareStatement(sql);
            rs = psm.executeQuery();

            while (rs.next()) {
                Usuarios usuario = new Usuarios();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setClave(rs.getString("clave"));
                usuario.setRol(rs.getString("rol"));

                lista.add(usuario);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (psm != null) psm.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return lista;
    }

    @Override
    public int actualizarUsuarios(Usuarios usuario) {
    	int value = 0;
	    Connection cn = null;
	    PreparedStatement psm = null;
	    System.out.println(usuario.getNombre());
	    try {
	        cn = SqlServerConexion.getConexion();
	        String sql = "UPDATE Usuario SET nombre = ?, clave = ?, rol = ? WHERE idUsuario = ?";
	        psm = cn.prepareStatement(sql);

	        // Asignar los valores al PreparedStatement
            psm.setString(1, usuario.getNombre());
            psm.setString(2, usuario.getClave());
            psm.setString(3, usuario.getRol());
            psm.setInt(4, usuario.getIdUsuario());

	        value = psm.executeUpdate(); // Devuelve 1 si se actualizó correctamente

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (psm != null) psm.close();
	            if (cn != null) cn.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    return value;

    }

    @Override
    public int eliminarUsuarios(int id) {
    	 int value = 0;
 	    Connection cn = null;
 	    PreparedStatement psm = null;

 	    try {
 	        cn = SqlServerConexion.getConexion();
 	        String sql = "DELETE FROM Usuario WHERE idUsuario = ?";
 	        psm = cn.prepareStatement(sql);
 	        psm.setInt(1, id);

 	        value = psm.executeUpdate(); 
 	    } catch (Exception e) {
 	        e.printStackTrace();
 	    } finally {
 	        try {
 	            if (psm != null) psm.close();
 	            if (cn != null) cn.close();
 	        } catch (Exception e) {
 	            e.printStackTrace();
 	        }
 	    }

 	    return value;
 	}

	@Override
	public Usuarios obtnerporid(int id) {
		// TODO Auto-generated method stub
		Usuarios usuario = null;
	    Connection cn = null;
	    PreparedStatement psm = null;
	    ResultSet rs = null;

	    try {
	        cn = SqlServerConexion.getConexion();
	        String sql = "SELECT * FROM Usuario WHERE idUsuario = ?";
	        psm = cn.prepareStatement(sql);
	        psm.setInt(1, id);
	        rs = psm.executeQuery();

	        if (rs.next()) {
	        	System.out.println("----------------------------------0000000------------------");
	        	 usuario = new Usuarios();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setClave(rs.getString("clave"));
                usuario.setRol(rs.getString("rol"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (psm != null) psm.close();
	            if (cn != null) cn.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    return usuario;
	}

}