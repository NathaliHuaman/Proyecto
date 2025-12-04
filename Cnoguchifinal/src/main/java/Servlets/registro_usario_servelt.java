package Servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Modelos.Usuariosmodel;
import Interfaz.Usuariointerfas;
import Entidades.Usuarios;

/**
 * Servlet implementation class registro_usario_servelt
 */
@WebServlet("/registro_usario_servelt")
public class registro_usario_servelt extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public registro_usario_servelt() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		String accion= request.getParameter("accion");
		Usuariosmodel objmod = new Usuariosmodel(); 
		if (accion == null) {
		    accion = "listar"; 
		}
		else
		{
		switch(accion)
		 {
		 case "guardar":
			 String a = request.getParameter("frNombre");
				String b = request.getParameter("frClave");
				String c = request.getParameter("frmcargo");
				Usuarios objpro = new Usuarios();
				objpro.setNombre(a);
				objpro.setClave(b);
				objpro.setRol(c);
				int resp = objmod.createUsuarios(objpro); 
		break;	 
		 case "eliminar":
			 int idEliminar = Integer.parseInt(request.getParameter("id"));
			 int resp2 = objmod.eliminarUsuarios(idEliminar);
			 
			 
			 
		break;
		case "editar" :
			System.out.println("-----------------------------------------1111111-----------");
			int id = Integer.parseInt(request.getParameter("id")); 
			Usuarios objalueditar = objmod.obtnerporid(id);
			System.out.println("------------------------------------------------22222----");
			System.out.println(id);
			request.setAttribute("listausuarios", objmod.listUsuario());
			request.setAttribute("usuarioEditar", objalueditar);
			/*request.getRequestDispatcher("/jsp/regitro_usuario.jsp").forward(request, response);*/

		break;
		case "actualizar" :
			try {
				String a2 = request.getParameter("frNombre");
				String b2 = request.getParameter("frClave");
				String c2 = request.getParameter("frmcargo");
				int d2 = Integer.parseInt(request.getParameter("id"));
				Usuarios u = new Usuarios();
				u.setIdUsuario(d2);
				u.setNombre(a2);
				u.setClave(b2);
				u.setRol(c2);
				int result = objmod.actualizarUsuarios(u); 
				if (result > 0) {
				System.out.println("el usuario a sido actualizado correctamente");
				} else {
				System.out.println("No se actualizó ningún usuario (ID no encontrado)");
				}
				// response.sendRedirect("ProductoServlet3?accion=listar");
				} catch (Exception e) {
				e.printStackTrace();
				response.getWriter().println("Error al actualizar: " + e.getMessage());
				}

			break;	
		 }
		}
		List<Usuarios> lista = objmod.listUsuario();
        request.setAttribute("listausuarios", lista);
        request.getRequestDispatcher("/jsp/regitro_usuario.jsp").forward(request,response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
