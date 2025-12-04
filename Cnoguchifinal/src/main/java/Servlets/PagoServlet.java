package Servlets;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Modelos.PagoModel;
import Entidades.Pago;
import Interfaz.PagoInterface;

@WebServlet("/pago_servlet")
public class PagoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final PagoInterface model = new PagoModel();		//crea obj pagomodel

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accion = req.getParameter("accion");				//busca un parámetro acción
        if (accion == null) accion = "listar";					//sino solo lista automáticamente
       
        switch (accion) {										//switch para ver qué hacer con la acción
            case "buscar":   buscar(req, resp);   break;		
            case "editar":   editar(req, resp);   break;		
            case "eliminar": eliminar(req, resp); break;		
            case "listar":										//no rompe }, pasa a default
            default:         listar(req, resp);   break;		//llama al listar si no hay más acciones 
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Pago> lista = model.listar();						//pide los pagos de la bd
        req.setAttribute("lista", lista);						//guarda la lista con nombre lsita
        req.setAttribute("filtroAlumno", "");					//para el jsp, filtrar
        req.getRequestDispatcher("/jsp/ListadoPago.jsp").forward(req, resp); //toma la petición y manda a jsp
    }

    private void buscar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idAluStr = req.getParameter("idAlumno");									//lee idalum
        req.setAttribute("filtroAlumno", idAluStr != null ? idAluStr.trim() : "");		//si idalum null -> vacío

        List<Pago> lista;											//acá se guardan los result 
        try {
            int idAlu = Integer.parseInt(idAluStr.trim());			
            lista = model.listarPorAlumno(idAlu);					//si convierte bien, lista solo lo de ese id
        } catch (Exception e) {
            lista = java.util.Collections.emptyList();
        }
        req.setAttribute("lista", lista);										//va la lista ya filtrada
        req.getRequestDispatcher("/jsp/ListadoPago.jsp").forward(req, resp);	//y la manda al jsp
    }

    private void editar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));		//convierte el id como texto a int
            Pago p = model.obtenerPorId(id);						//pide el pago cin ese id
            req.setAttribute("pagoEditar", p);						//guarda con el nombre pagoeditar
        } catch (Exception e) { e.printStackTrace(); }
        listar(req, resp);											//y se carga el form en modo edición para cambiar los campos
    }

    private void eliminar(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));						//convierte el id como texto a int
            model.eliminar(id);														//pide borrar el registro de ese id
        } catch (Exception e) { e.printStackTrace(); }
        resp.sendRedirect(req.getContextPath() + "/pago_servlet?accion=listar");	//carga nuevamente la lista pero sin el pago borrado
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accion = req.getParameter("accion");
        if ("actualizar".equalsIgnoreCase(accion)) actualizar(req, resp);	//si es actualizar llama al método
        else guardar(req, resp);											//sino queda guardar predeterm.
    }

    private void guardar(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Pago p = toPagoFromRequest(req);												//crea el obj pago con infor del form
        model.registrar(p);																//la registra en bd
        resp.sendRedirect(req.getContextPath() + "/pago_servlet?accion=listar");		//carga la lista actualizada
    }

    private void actualizar(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Pago p = toPagoFromRequest(req);																			//crea obj pago
        try { p.setIdPago(Integer.parseInt(req.getParameter("idPago"))); } catch (Exception e) { p.setIdPago(0); }	//lee cuál id se está modificando
        model.actualizar(p);																						//actualiza
        resp.sendRedirect(req.getContextPath() + "/pago_servlet?accion=listar");									//carga la lista actualizada
    }

    private Pago toPagoFromRequest(HttpServletRequest req) {		 		
        Pago p = new Pago();										//crea el objpago

        //para la fehca del momento
        p.setFecha(java.sql.Timestamp.valueOf(java.time.LocalDateTime.now()));

        try { 
        p.setMonto(Double.parseDouble(req.getParameter("monto"))); 
        } catch (Exception e) { p.setMonto(0.0); }						//lee monto ->decimal y guarda en pago sino queda en 0
        p.setMedioPago(req.getParameter("medioPago"));					//guarda valor en mediopago													
        p.setNroComprobante(req.getParameter("nroComprobante"));		//same						
        try { 
        p.setIdAlumno(Integer.parseInt(req.getParameter("idAlumno"))); 
        } catch (Exception e) { p.setIdAlumno(0); }						//lee eel idalum y guarda sino pone 0	
        return p;														//regres pago con toda la info
    }
}
