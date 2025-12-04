package Modelos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Conexion.SqlServerConexion;
import Entidades.Comprobante;
import Interfaz.ComprobanteInterfaz;

public class ComprobanteModel implements ComprobanteInterfaz {

    @Override
    public int createComprobante(Comprobante c) {
        int res = 0;

        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "INSERT INTO Comprobante (idPago, fechaEmision) VALUES (?, ?)";

            ps = cn.prepareStatement(sql);
            ps.setInt(1, c.getIdPago());
            ps.setDate(2, c.getFechaEmision());

            res = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (cn != null) cn.close(); } catch (Exception e) {}
        }

        return res;
    }

    @Override
    public List<Comprobante> listComprobante() {
        List<Comprobante> lista = new ArrayList<>();

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();

            String sql = "SELECT idComprobante, idPago, fechaEmision FROM Comprobante ORDER BY idComprobante DESC"; 

            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Comprobante c = new Comprobante();
                c.setIdComprobante(rs.getInt("idComprobante"));
                c.setIdPago(rs.getInt("idPago"));
                c.setFechaEmision(rs.getDate("fechaEmision"));

                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (cn != null) cn.close(); } catch (Exception e) {}
        }

        return lista;
    }

    @Override
    public int actualizarComprobante(Comprobante c) {
        int res = 0;
        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = SqlServerConexion.getConexion();

            String sql = "UPDATE Comprobante SET idPago=?, fechaEmision=? WHERE idComprobante=?";

            ps = cn.prepareStatement(sql);
            ps.setInt(1, c.getIdPago());
            ps.setDate(2, c.getFechaEmision());
            ps.setInt(3, c.getIdComprobante());

            res = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (cn != null) cn.close(); } catch (Exception e) {}
        }

        return res;
    }

    @Override
    public int eliminarComprobante(int id) {
        int res = 0;

        Connection cn = null;
        PreparedStatement ps = null;

        try {
            cn = SqlServerConexion.getConexion();
            String sql = "DELETE FROM Comprobante WHERE idComprobante=?";

            ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            res = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (cn != null) cn.close(); } catch (Exception e) {}
        }

        return res;
    }

    @Override
    public Comprobante obtnerporid(int id) {
        Comprobante c = null;

        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            cn = SqlServerConexion.getConexion();

            String sql = "SELECT idComprobante, idPago, fechaEmision FROM Comprobante WHERE idComprobante=?";

            ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                c = new Comprobante();
                c.setIdComprobante(rs.getInt("idComprobante"));
                c.setIdPago(rs.getInt("idPago"));
                c.setFechaEmision(rs.getDate("fechaEmision"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (cn != null) cn.close(); } catch (Exception e) {}
        }

        return c;
    }
}