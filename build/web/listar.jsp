<%@ page import="java.util.ArrayList" %>
<%@ page import="modelo.Cita" %>

<!DOCTYPE html>
<html>
<head>
    <title>Citas Registradas</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f8f9fa;
        }

        .titulo {
            color: #6f42c1;
            font-weight: bold;
        }

        .btn-morado {
            background-color: #6f42c1;
            color: white;
        }

        .btn-morado:hover {
            background-color: #5a32a3;
            color: white;
        }
    </style>
</head>
<body class="container mt-5">

<%
    // Obtener lista de citas
    ArrayList<Cita> lista = (ArrayList<Cita>) request.getAttribute("listaCitas");
%>

    <!-- Logo principal -->
    <div class="text-center mb-3">
        <img src="logo.png" width="100" alt="Logo Stellar Date">
    </div>

    <h2 class="titulo text-center mb-4">Citas Registradas</h2>

    <p class="text-center">Total: <%= lista != null ? lista.size() : 0 %> citas</p>

<%
    if (lista == null || lista.isEmpty()) {
%>
    <div class="alert alert-warning text-center">
        No hay citas registradas.
    </div>
<%
    } else {
%>

    <div class="table-responsive">
        <table class="table table-bordered table-striped text-center">
            <thead style="background-color:#6f42c1; color:white;">
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Servicio</th>
                    <th>Fecha</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
<%
        for (Cita c : lista) {
%>
                <tr>
                    <td><%= c.getId() %></td>
                    <td><%= c.getNombreCliente() %></td>
                    <td><%= c.getServicio() %></td>
                    <td><%= c.getFecha() %></td>
                    <td>
                        <a href="CitaServlet?accion=editar&id=<%= c.getId() %>" class="btn btn-warning btn-sm">Editar</a>
                        <a href="CitaServlet?accion=eliminar&id=<%= c.getId() %>" class="btn btn-danger btn-sm">Eliminar</a>
                    </td>
                </tr>
<%
        }
%>
            </tbody>
        </table>
    </div>

<%
    }
%>

    <div class="text-center mt-3">
        <a href="index.jsp" class="btn btn-morado">Volver</a>
    </div>

</body>
</html>