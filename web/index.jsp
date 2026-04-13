<!DOCTYPE html>
<html>
<head>
    <title>Stellar Date</title>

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

        .card-custom {
            border-radius: 15px;
        }
    </style>
</head>
<body class="container mt-5">

    <!-- Logo principal -->
    <div class="text-center mb-3">
        <img src="logo.png" width="120" alt="Logo Stellar Date">
    </div>

    <h2 class="titulo text-center mb-4">STELLAR DATE</h2>

    <div class="card card-custom shadow p-4">
        <form action="CitaServlet" method="post">

            <div class="mb-3">
                <label>Nombre Cliente</label>
                <input type="text" name="nombreCliente" class="form-control" required>
            </div>

            <div class="mb-3">
                <label>Servicio</label>
                <input type="text" name="servicio" class="form-control" required>
            </div>

            <div class="mb-3">
                <label>Fecha</label>
                <input type="date" name="fecha" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-morado w-100">Guardar Cita</button>

        </form>
    </div>

    <br>

    <div class="text-center">
        <a href="CitaServlet" class="btn btn-success">Ver Citas Registradas</a>
    </div>

</body>
</html>