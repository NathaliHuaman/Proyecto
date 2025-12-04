package Servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Entidades.Mensualidad;
import Modelos.MensualidadModel;

/**
 * Servlet implementation class MensualidadServlet
 */
@WebServlet("/MensualidadServlet")
public class MensualidadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private MensualidadModel model = new MensualidadModel();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String accion = request.getParameter("accion");

        if (accion == null) {
            // CASO 1: Si entra sin acción, mostramos la página vacía
            request.getRequestDispatcher("/jsp/Mensualidad.jsp").forward(request, response);
            
        } else if (accion.equals("buscar")) {
            // CASO 2: BUSCAR DEUDAS POR DNI
            String dni = request.getParameter("dniBusqueda");
            
            // Llamamos al modelo
            List<Mensualidad> lista = model.listarMensualidadesPorDni(dni);
            
            // Enviamos la lista y el DNI (para que no se borre de la caja de texto)
            request.setAttribute("listaPagos", lista);
            request.setAttribute("dniBuscado", dni);
            
            request.getRequestDispatcher("/jsp/Mensualidad.jsp").forward(request, response);
        
        } else if (accion.equals("pagar")) {
            // CASO 3: REGISTRAR UN PAGO
            int idMensualidad = Integer.parseInt(request.getParameter("idMensualidad"));
            String dni = request.getParameter("dniRef"); // Necesitamos el DNI para recargar la lista
            
            // Ejecutamos el pago
            model.pagarMensualidad(idMensualidad);
            
            // Redirigimos otra vez a la "búsqueda" para ver que ya cambió a verde
            response.sendRedirect(request.getContextPath() + "/MensualidadServlet?accion=buscar&dniBusqueda=" + dni);
        }
        else if (accion.equals("anular")) {
            // CASO 4: ANULAR PAGO (Corregir error)
            int idMensualidad = Integer.parseInt(request.getParameter("idMensualidad"));
            String dni = request.getParameter("dniRef"); // DNI para volver a la lista
            
            // Llamamos al nuevo método del modelo
            model.anularMensualidad(idMensualidad);
            
            // Recargamos la página de búsqueda
            response.sendRedirect(request.getContextPath() + "/MensualidadServlet?accion=buscar&dniBusqueda=" + dni);
        }
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
