<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="utf-8">
  <title>Academia Deportiva Cantolao</title>
  <meta name="viewport" content="width=device-width, initial-scale=1">

  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <!-- Bootstrap y Font Awesome -->
<link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">


  <style>
    body {
      background-color: #d3cfc9;
    }

    .sidebar {
      background-color: #f3c300;
      min-height: 100vh;
    }

    .sidebar a {
      display: block;
      padding: 10px 15px;
      color: #000;
      text-decoration: none;
      border-radius: 6px;
    }

    .sidebar a:hover,
    .sidebar a.active {
      background-color: rgba(0, 0, 0, 0.1);
    }

    .brand img {
      width: 40px;
      height: 40px;
    }

    legend {
      font-weight: 700;
      margin-bottom: 8px;
      font-size: 16px;
    }
  </style>
</head>
<body>

<!-- Navbar superior con hamburguesa -->
<nav class="navbar navbar-expand-lg navbar-light bg-warning">
  <div class="container-fluid">

    <a class="navbar-brand d-flex align-items-center brand" href="${pageContext.request.contextPath}/inicio.jsp">
      <img src="${pageContext.request.contextPath}/imagen/logoC.png" alt="logo">
      <span class="fw-bold ms-2">Academia Deportiva Cantolao</span>
    </a>

    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#sidebarMenu">
      <span class="navbar-toggler-icon"></span>
    </button>
  </div>
</nav>

<div class="container-fluid">
  <div class="row">
    <!-- Sidebar -->
    <nav id="sidebarMenu" class="col-lg-2 col-md-3 collapse d-lg-block sidebar p-3">
      <h6 class="fw-bold mb-3">MENÚ</h6>
      <a href="${pageContext.request.contextPath}/jsp/Inicio.jsp">Inicio</a>
      <a href="${pageContext.request.contextPath}/AlumnoServlet">Listado Alumno</a>
      <a href="${pageContext.request.contextPath}/MatriculaServlet">Pago Matrícula</a>
      <a href="${pageContext.request.contextPath}/MensualidadServlet">Pago Mensual</a>
      <a href="${pageContext.request.contextPath}/jsp/regitro_usuario.jsp">Usuarios</a>
      <a href="${pageContext.request.contextPath}/jsp/RegistroUsuarios.jsp">Registro Usuarios</a>
      <a href="${pageContext.request.contextPath}/jsp/Informe.jsp">Informe</a>
    </nav>

    <!-- Contenido principal -->
    <main class="col-lg-10 col-md-9 px-4 py-3">
