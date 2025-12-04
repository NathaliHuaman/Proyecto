package Servlets;

import java.io.IOException;
import java.sql.Date; // Importar java.sql.Date para la conversión
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Importar las entidades y modelos que creamos
import Entidades.Alumno;
import Entidades.Apoderado;
import Entidades.Matricula;
import Modelos.AlumnoModel;
import Modelos.ApoderadoModel;
import Modelos.MatriculaModel;

@WebServlet("/MatriculaServlet")
public class MatriculaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public MatriculaServlet() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Es buena práctica manejar la codificación de caracteres
        request.setCharacterEncoding("UTF-8");

        try {
            // --- PASO 1: REGISTRAR APODERADO ---
            Apoderado apo = new Apoderado();
            apo.setNombres(request.getParameter("nomApod"));
            apo.setTelefono(request.getParameter("telApod"));
            apo.setEmail(request.getParameter("emailApod"));
            apo.setDni(request.getParameter("dniApod"));
            
            ApoderadoModel apoModel = new ApoderadoModel();
            int idApoderadoNuevo = apoModel.registrarApoderado(apo); // Guardamos y obtenemos el ID

            // Validar si el apoderado se creó
            if (idApoderadoNuevo == -1) {
                request.setAttribute("msg", "❌ Error al registrar los datos del Apoderado");
                request.getRequestDispatcher("/jsp/Matricula.jsp").forward(request, response);
                return; // Detener la ejecución
            }

            // --- PASO 2: REGISTRAR ALUMNO ---
            Alumno alu = new Alumno();
            alu.setNombres(request.getParameter("nomAlumno"));
            alu.setApellidos(request.getParameter("apeAlumno"));
            alu.setDni(request.getParameter("dniAlumno"));
            
            // Convertir la fecha de String a java.sql.Date
            String fechaNacStr = request.getParameter("fechaNac");
            if (fechaNacStr != null && !fechaNacStr.isEmpty()) {
                alu.setFechaNacimiento(Date.valueOf(fechaNacStr));
            }
            
            alu.setIdApoderado(idApoderadoNuevo); // ¡Enlazamos al apoderado recién creado!
            
            AlumnoModel aluModel = new AlumnoModel();
            int idAlumnoNuevo = aluModel.registrarAlumno(alu); // Guardamos y obtenemos el ID

            // Validar si el alumno se creó
            if (idAlumnoNuevo == -1) {
                request.setAttribute("msg", "❌ Error al registrar los datos del Alumno");
                request.getRequestDispatcher("/jsp/Matricula.jsp").forward(request, response);
                return; // Detener
            }

            // --- PASO 3: REGISTRAR MATRÍCULA ---
            // (Esta parte es similar a la que tenías, pero usando los IDs correctos)
            Matricula m = new Matricula();
            
            m.setIdAlumno(idAlumnoNuevo);         // Usamos el ID del alumno nuevo
            m.setIdApoderado(idApoderadoNuevo); // Usamos el ID del apoderado nuevo (¡No el '1' fijo!)

            // Validar pagoTotal
            String pagoStr = request.getParameter("pagoTotal");
            double pagoTotal = 0.0;
            if (pagoStr != null && !pagoStr.trim().isEmpty()) {
                // Limpiar el "S/ " por si acaso
                pagoStr = pagoStr.replace("S/", "").trim();
                try {
                    pagoTotal = Double.parseDouble(pagoStr);
                } catch (NumberFormatException e) {
                    pagoTotal = 0.0; // Valor por defecto si hay error
                }
            }
            m.setPagoTotal(pagoTotal);

            // Otros campos de matrícula
            m.setTipoPago(request.getParameter("tipoPago"));
            m.setDireccion(request.getParameter("direccion"));
            m.setObservacion(request.getParameter("observ"));
            m.setTipoDescuento(request.getParameter("tipoDesc"));
            m.setTipoExcepcion(request.getParameter("tipoExc"));

            // Llamar al modelo de Matrícula
         // ... (código anterior donde guardas Alumno y Apoderado) ...

            // 1. Guardamos la Matrícula
            MatriculaModel model = new MatriculaModel();
            int idMatriculaReal = model.registrarMatricula(m); 

            // 2. SI SE GUARDÓ BIEN (ID > 0), GENERAR DEUDAS
            if (idMatriculaReal > 0) {
                String mensaje = "✅ Matrícula N° " + idMatriculaReal + " registrada.";
                
                try {
                    // LLAMAMOS AL MODELO DE MENSUALIDADES
                    Modelos.MensualidadModel mensModel = new Modelos.MensualidadModel();
                    
                    // ¡AQUÍ ESTÁ LA MAGIA! Usamos el ID REAL
                    mensModel.generarMensualidades(idMatriculaReal, m.getTipoDescuento());
                    
                    mensaje += " Se generaron las 10 cuotas de pago.";
                    
                } catch (Exception ex) {
                    ex.printStackTrace();
                    mensaje += " (Error generando cuotas)";
                }

                request.setAttribute("msg", mensaje);
                
            } else {
                request.setAttribute("msg", "❌ Error al registrar la matrícula.");
            }

            request.getRequestDispatcher("/jsp/Matricula.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "❌ Error fatal en el Servlet: " + e.getMessage());
            request.getRequestDispatcher("/jsp/Matricula.jsp").forward(request, response);
        }
    }

    /**
     * El método doGet debe mostrar la página JSP, no procesar datos.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/Matricula.jsp").forward(request, response);
    }
}