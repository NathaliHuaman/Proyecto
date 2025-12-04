<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Entidades.Alumno, Entidades.Apoderado" %>

<html>
<head>
    <title>Notificación</title>

    <script>
        function enviarWhatsApp() {
            const numero = document.getElementById("telefono").value;

            if(numero.trim() === "") {
                alert("No hay número del apoderado.");
                return;
            }

            window.open("https://wa.me/51" + numero + "?text=Estimado(a)%20apoderado(a)%20se%20le%20recuerda%20cancelar%20su%20deuda");
        }
    </script>
</head>

<body>

<h2>Notificación</h2>

<!-- FORMULARIO QUE REGRESA AL MISMO JSP -->
<form action="<%= request.getContextPath() %>/NotificacionServlet" method="GET">

    <!-- Acción para el servlet -->
    <input type="hidden" name="accion" value="Buscar">

    ID Alumno:
    <input type="number" id="idAlumno" name="idAlumno"
           value="<%= request.getAttribute("alumno") != null 
                   ? ((Alumno)request.getAttribute("alumno")).getIdAlumno() 
                   : "" %>">

    <!-- BOTÓN QUE SOLO REFRESCA LA MISMA PÁGINA -->
    <button type="submit">Buscar</button>
    <br><br>

    Nombre Alumno:
    <input type="text" disabled
           value="<%= request.getAttribute("alumno") != null 
                   ? ((Alumno)request.getAttribute("alumno")).getNombres() + ' ' +
                     ((Alumno)request.getAttribute("alumno")).getApellidos()
                   : "" %>">
    <br><br>

    Nombre Apoderado:
    <input type="text" disabled
           value="<%= request.getAttribute("apoderado") != null 
                   ? ((Apoderado)request.getAttribute("apoderado")).getNombres()
                   : "" %>">
    <br><br>

    Teléfono Apoderado:
    <input type="text" id="telefono" disabled
           value="<%= request.getAttribute("apoderado") != null 
                   ? ((Apoderado)request.getAttribute("apoderado")).getTelefono()
                   : "" %>">
    <br><br>

</form>

<!-- ESTE BOTÓN SÍ ABRE WHATSAPP EN OTRA PESTAÑA -->
<button type="button" onclick="enviarWhatsApp()">Enviar Notificación</button>

</body>
</html>
