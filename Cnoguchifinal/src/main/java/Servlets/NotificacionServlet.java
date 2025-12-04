package Servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Modelos.AlumnoModel;
import Modelos.ApoderadoModel;
import Entidades.Alumno;
import Entidades.Apoderado;

@WebServlet("/NotificacionServlet")
public class NotificacionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        try {
            if ("Buscar".equals(accion)) {

                String idStr = request.getParameter("idAlumno");

                if (idStr == null || idStr.trim().isEmpty()) {
                    request.setAttribute("error", "Debe ingresar un ID.");
                } else {

                    int idAlumno = Integer.parseInt(idStr);

                    AlumnoModel alumnoModel = new AlumnoModel();
                    ApoderadoModel apoderadoModel = new ApoderadoModel();

                    Alumno alumno = alumnoModel.obtenerAlumnoPorId(idAlumno);
                    Apoderado apoderado = apoderadoModel.obtenerPorIdAlumno(idAlumno);

                    request.setAttribute("alumno", alumno);
                    request.setAttribute("apoderado", apoderado);
                }

                request.getRequestDispatcher("/jsp/Notificacion.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
