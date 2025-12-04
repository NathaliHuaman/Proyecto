package Servlets;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Entidades.Alumno;
import Modelos.AlumnoModel;

/**
 * Servlet implementation class AlumnoServlet
 */
@WebServlet("/AlumnoServlet")
public class AlumnoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AlumnoModel model = new AlumnoModel();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
String accion = request.getParameter("accion");
        
        if (accion == null) {
        AlumnoModel model = new AlumnoModel();
        List<Alumno> lista = model.listarAlumno();
        
        
        request.setAttribute("listaDeAlumnos", lista);
        
        request.getRequestDispatcher("/jsp/ListadoAlumno.jsp").forward(request, response);
        
        } else if (accion.equals("cargar")) {
            // --- ACCIÓN: CARGAR DATOS PARA EDITAR ---
            int id = Integer.parseInt(request.getParameter("id"));
            Alumno alu = model.obtenerAlumnoPorId(id);
            
            request.setAttribute("alumnoParaEditar", alu);
            request.getRequestDispatcher("/jsp/editarAlumno.jsp").forward(request, response);
        }
	
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
String accion = request.getParameter("accion");
        
        if (accion.equals("actualizar")) {
            // --- ACCIÓN: ACTUALIZAR LOS DATOS ---
            
            // 1. Recogemos TODOS los datos del formulario
            Alumno alu = new Alumno();
            alu.setIdAlumno(Integer.parseInt(request.getParameter("idAlumno"))); // ¡El ID oculto!
            alu.setNombres(request.getParameter("nombres"));
            alu.setApellidos(request.getParameter("apellidos"));
            alu.setDni(request.getParameter("dni"));
            alu.setFechaNacimiento(Date.valueOf(request.getParameter("fechaNacimiento")));
            alu.setIdApoderado(Integer.parseInt(request.getParameter("idApoderado")));
            
            // 2. Llamamos al modelo para guardar
            model.actualizarAlumno(alu);
            
            // 3. Redirigimos de vuelta al listado (al doGet)
            response.sendRedirect(request.getContextPath() + "/AlumnoServlet");
        }
	
	}

}
