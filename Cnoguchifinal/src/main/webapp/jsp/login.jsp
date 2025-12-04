<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="Entidades.Usuarios" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login</title>
</head>
<body>

<h1>Login</h1>

<%
    // Verificar si ya existe una sesión activa
    HttpSession ses = request.getSession(false);
    Usuarios ulog = (ses != null) ? (Usuarios) ses.getAttribute("usuario") : null;

    if (ulog != null) {
%>
    <p>Sesión activa: <strong><%= ulog.getNombre() %></strong> (Rol: <%= ulog.getRol() %>)</p>
    <form action="<%= request.getContextPath() %>/logout" method="post">
        <button type="submit">Cerrar sesión</button>
    </form>
<%
    } else {
%>
    <!-- Formulario de login -->
		<form action="<%= request.getContextPath() %>/login" method="post">
    	<label for="nombre">Usuario</label><br>
    	<input type="text" id="nombre" name="nombre" required autocomplete="username" autofocus><br><br>

    	<label for="clave">Contraseña</label><br>
    	<input type="password" id="clave" name="clave" required autocomplete="current-password"><br><br>

    	<!-- NUEVO: combo de cargo/rol -->
    	<label for="rol">Cargo</label><br>
    	<select id="rol" name="rol" required>
        <option value="">-- Seleccione --</option>
        <!-- IMPORTANTE: estos values deben coincidir con la BD -->
        <option value="Administrador">Administrador</option>
        <option value="Operario">Operario</option>
    	</select><br><br>

    	<button type="submit">Ingresar</button>
    	<button type="reset">Limpiar</button>
</form>
<%
    }
%>

</body>
</html>
