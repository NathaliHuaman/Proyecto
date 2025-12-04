package Servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import Entidades.Usuarios;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("usuario") != null) {
            response.sendRedirect(request.getContextPath() + "/jsp/Matricula.jsp");
            return;
        }
        request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String clave = request.getParameter("clave");
        String rolSeleccionado = request.getParameter("rol"); // combo del login

        Modelos.LoginModel model = new Modelos.LoginModel();
        Usuarios usuario = model.validar(nombre, clave); // busca por usuario+clave

        if (usuario != null) {
            // Para ver qué llega realmente
            System.out.println("ROL BD: " + usuario.getRol());
            System.out.println("ROL SELECT: " + rolSeleccionado);

            // Comparamos el rol de BD con lo que eligió en el combo
            if (usuario.getRol() != null &&
                usuario.getRol().trim().equalsIgnoreCase(rolSeleccionado.trim())) {

                HttpSession session = request.getSession(true);
                session.setAttribute("usuario", usuario);
                response.sendRedirect(request.getContextPath() + "/jsp/main.jsp");

            } else {
                // Usuario existe, pero eligió cargo incorrecto
                request.setAttribute("mensajeError",
                        "El cargo seleccionado no coincide con tu usuario.");
                request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
            }

        } else {
            // Usuario o clave incorrectos
            request.setAttribute("mensajeError", "Usuario o contraseña incorrectos.");
            request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
        }
    }
}  