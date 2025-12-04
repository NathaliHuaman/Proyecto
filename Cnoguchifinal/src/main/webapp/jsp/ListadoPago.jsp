<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="Entidades.Pago" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Gestión de Pagos</title>
</head>
<body>

<h1>Gestión de Pagos</h1>

<%																	//se ejecuta antesde mostrar pag 
    Pago pagoEditar = (Pago) request.getAttribute("pagoEditar");	//busca un obj pagoeditar, si hay lo guarda en pagoeditar
    boolean editMode = (pagoEditar != null);						//si no será null
%>																	

<form action="${pageContext.request.contextPath}/pago_servlet" method="post">
  <input type="hidden" name="accion" value="<%= editMode ? "actualizar" : "guardar" %>">
  <input type="hidden" name="idPago" value="<%= editMode ? pagoEditar.getIdPago() : "" %>">

  <label>Monto:</label><br>
  <input type="number" step="0.01" name="monto" required
         value="<%= editMode ? pagoEditar.getMonto() : "" %>"><br><br> 

  <label>Medio de Pago:</label><br>
  <select name="medioPago">
    <option value="Efectivo"      <%= editMode && "Efectivo".equals(pagoEditar.getMedioPago()) ? "selected" : "" %>>Efectivo</option>
    <option value="Tarjeta"       <%= editMode && "Tarjeta".equals(pagoEditar.getMedioPago())  ? "selected" : "" %>>Tarjeta</option>
    <option value="Transferencia" <%= editMode && "Transferencia".equals(pagoEditar.getMedioPago()) ? "selected" : "" %>>Transferencia</option>
  </select><br><br>

  <label>N° Comprobante:</label><br>
  <input type="text" name="nroComprobante"
         value="<%= editMode ? pagoEditar.getNroComprobante() : "" %>"><br><br>

  <label>ID Alumno:</label><br>
  <input type="number" name="idAlumno" required
         value="<%= editMode ? pagoEditar.getIdAlumno() : "" %>"><br><br>

  <button type="submit"><%= editMode ? "Actualizar" : "Guardar" %></button>
  <button type="reset">Limpiar</button>
</form>

<hr>

<h3>Buscar por ID de Alumno</h3>
<form action="${pageContext.request.contextPath}/pago_servlet" method="get" style="margin-bottom:10px;">
  <input type="hidden" name="accion" value="buscar">																
  <label for="idAlumno">ID Alumno:</label>
  <input type="number" id="idAlumno" name="idAlumno"																
         value="<%= (request.getAttribute("filtroAlumno")!=null)? request.getAttribute("filtroAlumno") : "" %>">
  <button type="submit">Buscar</button>
  <a href="${pageContext.request.contextPath}/pago_servlet?accion=listar">Ver todo</a>
</form>


<h2>Listado</h2>
<table border="1" cellpadding="5" cellspacing="0">
  <tr>
    <th>ID</th>
    <th>Monto</th>
    <th>Medio</th>
    <th>N° Comprobante</th>
    <th>ID Alumno</th>
    <th>Acciones</th>
  </tr>

<%
  List<Pago> lista = (List<Pago>) request.getAttribute("lista");
  if (lista == null) lista = java.util.Collections.emptyList();

  if (lista.isEmpty()) {
%>
  <tr><td colspan="7" style="color:red;">No hay resultados.</td></tr>
<%
  } else {
    for (Pago p : lista) {
%>
  <tr>
    <td><%= p.getIdPago() %></td>
    <td><%= p.getMonto() %></td>
    <td><%= p.getMedioPago() %></td>
    <td><%= p.getNroComprobante() %></td>
    <td><%= p.getIdAlumno() %></td>
    <td>
      <a href="${pageContext.request.contextPath}/pago_servlet?accion=editar&id=<%= p.getIdPago() %>">Editar</a>
      &nbsp;|&nbsp;
      <a href="${pageContext.request.contextPath}/pago_servlet?accion=eliminar&id=<%= p.getIdPago() %>"
         onclick="return confirm('¿Eliminar este pago?');">Eliminar</a>
    </td>
  </tr>
<%
    }
  }
%>
</table>

</body>
</html>