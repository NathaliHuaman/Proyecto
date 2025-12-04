<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de Comprobantes</title>
</head>
<body>

<h1>Gestión de Comprobantes</h1>

<%
    // Usamos el nombre totalmente cualificado para evitar problemas con imports
    Entidades.Comprobante compEditar = (Entidades.Comprobante) request.getAttribute("comprobanteEditar");
%>

<form action="${pageContext.request.contextPath}/ComprobanteServlet" method="get">

    <input type="hidden" name="id"
           value="<%= (compEditar != null) ? compEditar.getIdComprobante() : "" %>">

    <label for="frIdPago">ID Pago *</label><br>
    <input type="number" id="frIdPago" name="frIdPago"
           value="<%= (compEditar != null) ? compEditar.getIdPago() : "" %>" required><br><br>

    <label for="frFechaEmision">Fecha de Emisión *</label><br>
    <input type="date" id="frFechaEmision" name="frFechaEmision"
           value="<%= (compEditar != null && compEditar.getFechaEmision() != null)
                    ? compEditar.getFechaEmision().toString()
                    : "" %>"
           required><br><br>

    <button type="submit" name="accion"
            value="<%= (compEditar != null) ? "actualizar" : "guardar" %>">
        <%= (compEditar != null) ? "Actualizar" : "Guardar" %>
    </button>

    <button type="reset">Limpiar</button>

</form>

<hr>

<h2>Listado de Comprobantes</h2>

<table border="1" cellpadding="5" cellspacing="0">
    <thead>
        <tr>
            <th>ID</th>
            <th>ID Pago</th>
            <th>Fecha de Emisión</th>
            <th>Acciones</th>
        </tr>
    </thead>

    <tbody>
    <%
        java.util.List lista = (java.util.List) request.getAttribute("listaComprobantes");

        if (lista == null) {
            Modelos.ComprobanteModel objmod = new Modelos.ComprobanteModel();
            lista = objmod.listComprobante();
        }

        for (Object obj : lista) {
            Entidades.Comprobante c = (Entidades.Comprobante) obj;
    %>
        <tr>
            <td><%= c.getIdComprobante() %></td>
            <td><%= c.getIdPago() %></td>
            <td><%= c.getFechaEmision() %></td>
            <td>
                <form action="${pageContext.request.contextPath}/ComprobanteServlet"
                      method="get" style="display:inline;">
                    <input type="hidden" name="id" value="<%= c.getIdComprobante() %>">
                    <button type="submit" name="accion" value="editar">Editar</button>
                </form>

                <a href="${pageContext.request.contextPath}/ComprobanteServlet?accion=eliminar&id=<%I= c.getdComprobante() %>"
                   onclick="return confirm('¿Seguro que deseas borrar este comprobante?');">
                    Borrar
                </a>
            </td>
        </tr>
    <%
        }
    %>
    </tbody>
</table>