<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List,Entidades.Mensualidad" %>

<%-- Incluimos el Header --%>
<%@ include file="../views/header.jsp" %>

<%
    // Recuperamos los datos que nos mandó el Servlet
    List<Mensualidad> lista = (List<Mensualidad>) request.getAttribute("listaPagos");
    String dniPrevio = (String) request.getAttribute("dniBuscado");
    
    // Si es nulo (primera vez que entra), lo ponemos vacío
    if (dniPrevio == null) dniPrevio = "";
%>

<div class="container py-4">
    <div class="card shadow-sm">
        <div class="card-header bg-success text-white">
            <i class="fa fa-money"></i> Gestión de Mensualidades
        </div>
        <div class="card-body">
            
            <form action="${pageContext.request.contextPath}/MensualidadServlet" method="GET" class="mb-4">
                <input type="hidden" name="accion" value="buscar">
                
                <div class="row">
                    <div class="col-md-8">
                        <div class="input-group">
                            <input type="text" class="form-control" name="dniBusqueda" 
                                   placeholder="Ingrese DNI del alumno..." 
                                   value="<%= dniPrevio %>" required>
                            <div class="input-group-append">
                                <button class="btn btn-success" type="submit">
                                    <i class="fa fa-search"></i> Buscar Deudas
                                </button>
                            </div>
                        </div>
                    </div>
                </div>
            </form>

            <hr>

            <div class="table-responsive">
                <table class="table table-bordered table-hover text-center">
                    <thead class="thead-light">
                        <tr>
                            <th>Mes</th>
                            <th>Monto</th>
                            <th>Estado</th>
                            <th>Fecha Pago</th>
                            <th>Acción</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% 
                        // Verificamos si hay datos en la lista
                        if (lista != null && !lista.isEmpty()) { 
                             for (Mensualidad m : lista) { 
                                 // Lógica visual: Verde si pagó, Rojo si debe
                                 boolean esPagado = m.getEstado().equalsIgnoreCase("Pagado");
                                 String claseEstado = esPagado ? "text-success font-weight-bold" : "text-danger font-weight-bold";
                        %>
                        <tr>
                            <td><%= m.getMes() %></td>
                            <td>S/ <%= m.getMonto() %></td>
                            
                            <td class="<%= claseEstado %>">
                                <%= m.getEstado() %>
                            </td>
                            
                            <td><%= (m.getFechaPago() != null) ? m.getFechaPago() : "-" %></td>
                            
                            <td>
                                <% if (!esPagado) { %>
                                    <a href="${pageContext.request.contextPath}/MensualidadServlet?accion=pagar&idMensualidad=<%= m.getIdMensualidad() %>&dniRef=<%= dniPrevio %>" 
                                       class="btn btn-sm btn-primary">
                                       <i class="fa fa-money"></i> Cobrar
                                    </a>
                                <% } else { %>
                                    <span class="badge badge-success mr-2">
                                        <i class="fa fa-check-circle"></i> Cancelado
                                    </span>

                                    <a href="${pageContext.request.contextPath}/MensualidadServlet?accion=anular&idMensualidad=<%= m.getIdMensualidad() %>&dniRef=<%= dniPrevio %>" 
                                       class="btn btn-sm btn-outline-danger" 
                                       title="Anular este pago (corregir error)"
                                       onclick="return confirm('¿Seguro que deseas ANULAR este pago? Volverá a estado Pendiente.');">
                                       <i class="fa fa-times"></i>
                                    </a>
                                <% } %>
                            </td>
                        </tr>
                        <%   
                             } // Fin del for
                           } else if (lista != null) { 
                        %>
                           <tr>
                               <td colspan="5" class="text-danger">
                                   No se encontraron deudas para el DNI <%= dniPrevio %>. <br>
                                   Verifique que el alumno esté matriculado.
                               </td>
                           </tr>
                        <% } else { %>
                           <tr>
                               <td colspan="5" class="text-muted">Ingrese un DNI para ver las cuotas.</td>
                           </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
            
        </div>
    </div>
</div>

<%-- Incluimos el Footer --%>
<%@ include file="../views/footer.jsp" %>