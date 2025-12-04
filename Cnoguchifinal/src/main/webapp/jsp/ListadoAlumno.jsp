<%@ page import="java.util.List,Entidades.Alumno" %>

<%-- Incluimos el Header (como querías) --%>
<%@ include file="../views/header.jsp" %>

<%
    // 1. Recogemos la lista que el SERVLET nos mandó.
    // NO llamamos al modelo desde aquí.
    List<Alumno> lista = (List<Alumno>) request.getAttribute("listaDeAlumnos");
%>

<div class="container py-4">
    <div class="card shadow-sm">
        <div class="card-header bg-primary text-white">
            <i class="fa fa-users"></i> Listado de Alumnos (Tabla Alumno)
        </div>
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-striped table-hover">
                    <thead class="thead-dark">
                        <tr>
                            <th>ID Alumno</th>
                            <th>Nombres</th>
                            <th>Apellidos</th>
                            <th>DNI</th>
                            <th>ID Apoderado</th> <%-- Solo mostramos el ID --%>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            // 2. Verificamos que la lista no esté vacía
                            if (lista != null) {
                                // 3. Recorremos la lista y dibujamos cada fila
                                for (Alumno alu : lista) {
                        %>
                        <tr>
                            <td><%= alu.getIdAlumno() %></td>
                            <td><%= alu.getNombres() %></td>
                            <td><%= alu.getApellidos() %></td>
                            <td><%= alu.getDni() %></td>
                            <td><%= alu.getIdApoderado() %></td> <%-- Es solo el número --%>
                            <td>
                               <%-- CÓDIGO CORREGIDO --%>
							<a href="${pageContext.request.contextPath}/AlumnoServlet?accion=cargar&id=<%= alu.getIdAlumno() %>" class="btn btn-sm btn-warning">Editar</a>
                            </td>
                        </tr>
                        <%
                                } // Cierra el 'for'
                            } // Cierra el 'if'
                        %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<%-- Incluimos el Footer --%>
<%@ include file="../views/footer.jsp" %>