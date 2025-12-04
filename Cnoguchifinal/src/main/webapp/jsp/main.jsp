<%@ page language="java" 
    contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"
    import="Entidades.Usuarios" %>

<%
    // Verificar que haya sesión activa
    Usuarios usuario = (Usuarios) session.getAttribute("usuario");
    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }

    String nombre = usuario.getNombre();   // getters de tu clase Usuarios
    String rol    = usuario.getRol();      // "Administrador" u "Operario"
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Menú principal</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f2f2;
            text-align: center;
        }
        .contenedor {
            margin: 50px auto;
            padding: 20px;
            width: 400px;
            background-color: #ffffff;
            border: 1px solid #ccc;
        }
        h1 {
            font-size: 22px;
            margin-bottom: 5px;
        }
        h2 {
            font-size: 16px;
            font-weight: normal;
            margin-top: 0;
            color: #555;
        }
        .boton-menu {
            width: 100%;
            padding: 10px;
            margin: 6px 0;
            border: 1px solid #666;
            background-color: #e6e6e6;
            cursor: pointer;
        }
        .boton-menu:hover {
            background-color: #d4d4d4;
        }
        .logout {
            margin-top: 15px;
            font-size: 12px;
        }
    </style>
</head>
<body>

<div class="contenedor">
    <h1>Menú principal</h1>
    <h2>Bienvenido(a): <%= nombre %> (<%= rol %>)</h2>

    <hr>

    <%-- MENÚ PARA ADMINISTRADOR: solo gestión de usuarios --%>
    <%
        if ("Administrador".equalsIgnoreCase(rol)) {
    %>
        <!-- Registrar usuario -->
        <form action="<%= request.getContextPath() %>/jsp/regitro_usuario.jsp" method="get">
            <button type="submit" class="boton-menu">Registrar usuario</button>
        </form>

        <!-- Matrícula -->
        <form action="<%= request.getContextPath() %>/jsp/Matricula.jsp" method="get">
            <button type="submit" class="boton-menu">Matrícula</button>
        </form>

        <!-- Mensualidad -->
        <form action="<%= request.getContextPath() %>/jsp/Mensualidad.jsp" method="get">
            <button type="submit" class="boton-menu">Mensualidad</button>
        </form>

        <!-- Pagos -->
        <form action="<%= request.getContextPath() %>/jsp/ListadoPago.jsp" method="get">
            <button type="submit" class="boton-menu">Pagos</button>
        </form>

        <!-- Notificaciones -->
        <form action="<%= request.getContextPath() %>/jsp/Notificacion.jsp" method="get">
            <button type="submit" class="boton-menu">Notificaciones</button>
        </form>

    <%
        } else if ("Operario".equalsIgnoreCase(rol)) {
    %>
        <!-- Matrícula -->
        <form action="<%= request.getContextPath() %>/jsp/Matricula.jsp" method="get">
            <button type="submit" class="boton-menu">Matrícula</button>
        </form>

        <!-- Mensualidad -->
        <form action="<%= request.getContextPath() %>/jsp/Mensualidad.jsp" method="get">
            <button type="submit" class="boton-menu">Mensualidad</button>
        </form>

        <!-- Pagos -->
        <form action="<%= request.getContextPath() %>/jsp/ListadoPago.jsp" method="get">
            <button type="submit" class="boton-menu">Pagos</button>
        </form>

        <!-- Notificaciones -->
        <form action="<%= request.getContextPath() %>/jsp/Notificaciones.jsp" method="get">
            <button type="submit" class="boton-menu">Notificaciones</button>
        </form>
    <%
        }
    %>

    <div class="logout">
        <form action="<%= request.getContextPath() %>/logout" method="post">
            <button type="submit">Cerrar sesión</button>
        </form>
    </div>
</div>

</body>
</html>
