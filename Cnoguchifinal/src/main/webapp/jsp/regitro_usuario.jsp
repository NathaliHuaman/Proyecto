<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List,Entidades.Usuarios,Modelos.Usuariosmodel" %>
<%@ include file="../views/header.jsp" %>

<h1>Gestión de Usuarios</h1>

<%
    // Si viene un usuario desde el servlet para editar
    Usuarios usuarioEditar = (Usuarios) request.getAttribute("usuarioEditar");
%>

<!-- Formulario para registrar o editar -->
<form action="${pageContext.request.contextPath}/registro_usario_servelt" method="get">
    <input type="hidden" name="id" value="${usuarioEditar.idUsuario}">
    <label for="frNombre">Nombre *</label><br>
    <input type="text" id="frNombre" name="frNombre" placeholder="Ej. Juan"
           value="<%= (usuarioEditar != null) ? usuarioEditar.getNombre() : "" %>" required><br><br>

    <label for="frClave">Clave *</label><br>
    <input type="password" id="frClave" name="frClave" placeholder="********"
           value="<%= (usuarioEditar != null) ? usuarioEditar.getClave() : "" %>" required><br><br>

    <label for="frmcargo">Cargo *</label><br>
    <select id="frmcargo" name="frmcargo" required>
        <option value="">-- Seleccione --</option>
        <option value="Administrador" <%= (usuarioEditar != null && "Administrador".equals(usuarioEditar.getRol())) ? "selected" : "" %>>Administrador</option>
        <option value="Operario" <%= (usuarioEditar != null && "Operario".equals(usuarioEditar.getRol())) ? "selected" : "" %>>Operario</option>
    </select><br><br>

    <button type="submit" name="accion" value="<%= (usuarioEditar != null) ? "actualizar" : "guardar" %>">
        <%= (usuarioEditar != null) ? "Actualizar" : "Guardar" %>
    </button>
    <button type="reset">Limpiar</button>

</form>

<hr>

<h2>Listado de Usuarios</h2>
<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Clave</th>
        <th>Cargo</th>
        <th>Acciones</th>
    </tr>

<%
    Usuariosmodel objmod = new Usuariosmodel(); 
    List<Usuarios> lista = (List<Usuarios>) request.getAttribute("listausuarios");
    if (lista == null) {
        lista = objmod.listUsuario(); 
    }

    for (Usuarios u : lista) {
%>
    <tr>
        <td><%= u.getIdUsuario() %></td>
        <td><%= u.getNombre() %></td>
        <td><%= u.getClave() %></td>
        <td><%= u.getRol() %></td>
        <td>
            <!-- Editar: vuelve a la misma página pero con los datos del usuario -->
            <form action="${pageContext.request.contextPath}/registro_usario_servelt" method="get" style="display:inline;">
                <input type="hidden" name="id" value="<%= 5 %>">
                <button type="submit" name="accion" value="editar">Editar</button>
            </form>

            <!-- Eliminar: confirmación simple -->
            <a href="${pageContext.request.contextPath}/registro_usario_servelt?accion=eliminar&id=<%= u.getIdUsuario() %>"
               onclick="return confirm('¿Seguro que deseas eliminar este usuario?');">
               Eliminar
            </a>
        </td>
    </tr>
<%
    }
%>
</table>

<%@ include file="../views/footer.jsp" %>
