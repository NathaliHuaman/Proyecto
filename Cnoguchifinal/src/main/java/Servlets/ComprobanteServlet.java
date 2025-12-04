package Servlets;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Modelos.ComprobanteModel;
import Entidades.Comprobante;

@WebServlet("/ComprobanteServlet")
public class ComprobanteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ComprobanteServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        ComprobanteModel objmod = new ComprobanteModel(); // IGUAL QUE USUARIOS

        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {

        // ===========================================================
        // GUARDAR
        // ===========================================================
        case "guardar":
            try {
                String idPagoTxt = request.getParameter("frIdPago");
                String fechaTxt = request.getParameter("frFechaEmision");

                if (idPagoTxt != null && fechaTxt != null && !fechaTxt.isEmpty()) {
                    int idPago = Integer.parseInt(idPagoTxt);
                    Date fecha = Date.valueOf(fechaTxt);

                    Comprobante c = new Comprobante();
                    c.setIdPago(idPago);
                    c.setFechaEmision(fecha);

                    objmod.createComprobante(c);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
            break;

        // ===========================================================
        // ELIMINAR
        // ===========================================================
        case "eliminar":
            try {
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                objmod.eliminarComprobante(idEliminar);

            } catch (Exception e) {
                e.printStackTrace();
            }
            break;

        // ===========================================================
        // EDITAR
        // ===========================================================
        case "editar":
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                Comprobante compEditar = objmod.obtnerporid(id);

                request.setAttribute("comprobanteEditar", compEditar);
                request.setAttribute("listaComprobantes", objmod.listComprobante());

            } catch (Exception e) {
                e.printStackTrace();
            }
            break;

        // ===========================================================
        // ACTUALIZAR
        // ===========================================================
        case "actualizar":
            try {
                int idComp = Integer.parseInt(request.getParameter("id"));
                int idPago = Integer.parseInt(request.getParameter("frIdPago"));
                Date fecha = Date.valueOf(request.getParameter("frFechaEmision"));

                Comprobante c = new Comprobante();
                c.setIdComprobante(idComp);
                c.setIdPago(idPago);
                c.setFechaEmision(fecha);

                objmod.actualizarComprobante(c);

            } catch (Exception e) {
                e.printStackTrace();
            }
            break;
        }

        // ===========================================================
        // LISTAR (SIEMPRE AL FINAL)
        // ===========================================================
        List<Comprobante> lista = objmod.listComprobante();
        request.setAttribute("listaComprobantes", lista);

        request.getRequestDispatcher("/jsp/Comprobante.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}

