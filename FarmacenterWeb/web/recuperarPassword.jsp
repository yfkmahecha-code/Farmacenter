<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Recuperar Contraseña - Farmacenter</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">
    <style>
        body { background-color: #121212; color: #fff; padding-top: 40px; }
        .card-dark { background-color: #1e1e1e; border-top: 4px solid #2e7d32; padding: 25px; }
        .input-field input { color: #fff !important; }
    </style>
</head>
<body>
    <div class="container">
        <div class="row">
            <div class="col s12 m6 offset-m3">
                <div class="card card-dark">
                    <h5 class="green-text text-lighten-1 center-align">Recuperar Contraseña</h5>
                    <% String error = (String) request.getAttribute("mensajeError");
                       if (error != null) { %>
                        <div class="card-panel red darken-4 white-text center-align"><%= error %></div>
                    <% } %>

                    <form action="<%= request.getContextPath() %>/AccesoServlet" method="POST">
                        <input type="hidden" name="accion" value="recuperar">
                        <div class="input-field">
                            <input id="txtEmail" name="txtEmail" type="email" required>
                            <label for="txtEmail">Correo Electrónico Registrado</label>
                        </div>
                        <div class="input-field">
                            <input id="txtNuevaPassword" name="txtNuevaPassword" type="password" required>
                            <label for="txtNuevaPassword">Nueva Contraseña</label>
                        </div>
                        <div class="center-align" style="margin-top: 20px;">
                            <button type="submit" class="btn green darken-3">Actualizar Contraseña</button>
                            <a href="<%= request.getContextPath() %>/principal.jsp" class="btn grey darken-3">Cancelar</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/js/materialize.min.js"></script>
</body>
</html>
