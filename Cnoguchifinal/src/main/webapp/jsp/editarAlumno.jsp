<%@ page import="Entidades.Alumno" %>

<%-- Incluimos el Header --%>
<%@ include file="../views/header.jsp" %>

<%
    // 1. Recogemos el Alumno que el Servlet nos mandó
    Alumno alu = (Alumno) request.getAttribute("alumnoParaEditar");
    
    // 2. Si por algún motivo es nulo, creamos uno vacío para evitar errores
    if (alu == null) {
        alu = new Alumno();
        // Podrías mostrar un mensaje de error aquí
    }
%>

<div class="container py-4">
    <div class="card shadow-sm">
        <div class="card-header bg-warning">
            <i class="fa fa-pencil"></i> Editar Alumno
        </div>
        <div class="card-body">
            
            <%-- Este formulario envía por POST al mismo servlet --%>
            <form action="${pageContext.request.contextPath}/AlumnoServlet" method="POST">
                
                <%-- Este parámetro oculto le dice al servlet qué hacer --%>
                <input type="hidden" name="accion" value="actualizar">
                
                <%-- Este campo OCULTO es el MÁS IMPORTANTE. Guarda el ID --%>
                <input type="hidden" name="idAlumno" value="<%= alu.getIdAlumno() %>">
                
                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="nombres">Nombres</label>
                        <%-- El 'value' rellena el campo con el dato actual --%>
                        <input type="text" class="form-control" name="nombres" 
                               value="<%= alu.getNombres() %>" required>
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="apellidos">Apellidos</label>
                        <input type="text" class="form-control" name="apellidos" 
                               value="<%= alu.getApellidos() %>" required>
                    </div>
                </div>
                
                <div class="row">
                    <div class="col-md-4 mb-3">
                        <label for="dni">DNI</label>
                        <input type="text" class="form-control" name="dni" 
                               value="<%= alu.getDni() %>" required>
                    </div>
                    <div class="col-md-4 mb-3">
                        <label for="fechaNacimiento">Fecha Nacimiento</label>
                        <input type="date" class="form-control" name="fechaNacimiento" 
                               value="<%= alu.getFechaNacimiento() %>" required>
                    </div>
                    <div class="col-md-4 mb-3">
                        <label for="idApoderado">ID Apoderado</label>
                        <input type="number" class="form-control" name="idApoderado" 
                               value="<%= alu.getIdApoderado() %>" required>
                    </div>
                </div>
                
                <div class="text-end mt-3">
                    <button type="submit" class="btn btn-warning">
                        <i class="fa fa-save"></i> Guardar Cambios
                    </button>
                    <a href="${pageContext.request.contextPath}/AlumnoServlet" class="btn btn-secondary">
                        Cancelar
                    </a>
                </div>
            </form>
        </div>
    </div>
</div>

<%-- Incluimos el Footer --%>
<%@ include file="../views/footer.jsp" %>