<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ include file="../views/header.jsp" %>


<div class="card shadow-sm p-4">
  <h4 class="mb-4 fw-bold">Registro Completo de Matrícula</h4>

  <form action="${pageContext.request.contextPath}/MatriculaServlet" method="post">

    <!-- ID Alumno -->
    <div class="mb-3 d-flex align-items-end gap-2">
      <div>
        <label for="alumnoId" class="form-label">ID Alumno</label>
        <input type="text" class="form-control" id="alumnoId" name="alumnoId" placeholder="0001">
      </div>
      <button type="button" class="btn btn-outline-secondary" onclick="buscarAlumno()">Buscar</button>
      <button type="button" class="btn btn-outline-secondary" onclick="nuevoAlumno()">Nuevo</button>
    </div>

    <div class="row">
      <!-- Alumno -->
      <div class="col-md-6">
        <legend>Datos del Alumno</legend>
        <div class="mb-3">
          <label class="form-label">Nombres</label>
          <input type="text" class="form-control" name="nomAlumno">
        </div>
        <div class="mb-3">
          <label class="form-label">Apellidos</label>
          <input type="text" class="form-control" name="apeAlumno">
        </div>
        <div class="mb-3">
          <label class="form-label">Fecha de nacimiento</label>
          <input type="date" class="form-control" name="fechaNac">
        </div>
        <div class="mb-3">
          <label class="form-label">DNI</label>
          <input type="text" class="form-control" name="dniAlumno">
        </div>
      </div>

      <!-- Apoderado -->
      <div class="col-md-6">
        <legend>Datos del Apoderado</legend>
        <div class="mb-3">
          <label class="form-label">Nombres</label>
          <input type="text" class="form-control" name="nomApod">
        </div>
        <div class="mb-3">
          <label class="form-label">Teléfono</label>
          <input type="tel" class="form-control" name="telApod">
        </div>
        <div class="mb-3">
          <label class="form-label">Correo electrónico</label>
          <input type="email" class="form-control" name="emailApod">
        </div>
        <div class="mb-3">
          <label class="form-label">DNI</label>
          <input type="text" class="form-control" name="dniApod">
        </div>
      </div>
    </div>

    <div class="row mt-3">
      <div class="col-md-6">
        <legend>Pago de Matrícula</legend>
        <div class="mb-3">
          <label class="form-label">Pago total</label>
          <input type="text" class="form-control" name="pagoTotal" placeholder="S/ 50">
        </div>
        <div class="mb-3">
          <label class="form-label">Tipo de pago</label>
          <select class="form-select" name="tipoPago">
            <option>Efectivo</option>
            <option>Tarjeta</option>
            <option>Transferencia</option>
          </select>
        </div>
      </div>

      <div class="col-md-6">
        <legend>Otros</legend>
        <div class="mb-3">
          <label class="form-label">Dirección</label>
          <input type="text" class="form-control" name="direccion">
        </div>
        <div class="mb-3">
          <label class="form-label">Observaciones</label>
          <input type="text" class="form-control" name="observ">
        </div>
      </div>
    </div>

    <div class="row mt-3">
      <div class="col-md-6">
        <legend>Datos del Descuento Mensualidad</legend>
       <select class="form-select" name="tipoDesc">
  <option value="Ninguno">Ninguno</option>
  <option value="Media Beca">Media Beca</option>
  <option value="Beca Completa">Beca Completa</option>
  <option value="Familiar">Familiar</option>
</select>
       
      </div>
      <div class="col-md-6">
        <legend>Excepciones</legend>
        <input type="text" class="form-control" name="tipoExc" placeholder="Ej: Condición médica">
      </div>
    </div>

    <div class="text-end mt-3">
      <button type="reset" class="btn btn-secondary">Limpiar</button>
      <button type="submit" class="btn btn-warning fw-bold">Registrar Matrícula</button>
    </div>

  </form>
</div>

<script>
  function buscarAlumno() {
    const id = document.getElementById('alumnoId').value.trim();
    if (!id) {
      alert('Ingrese un ID de alumno');
      return;
    }
    if (id === '0015') {
      document.querySelector('[name=nomAlumno]').value = 'Jorge Mauricio Estavan';
      document.querySelector('[name=apeAlumno]').value = 'Huerta Castro';
      document.querySelector('[name=dniAlumno]').value = '12345678';
      document.querySelector('[name=pagoTotal]').value = 'S/ 50';
    } else {
      alert('Alumno no encontrado (simulado)');
    }
  }

  function nuevoAlumno() {
    document.querySelector('form').reset();
  }
</script>

<%@ include file="../views/footer.jsp"%>
