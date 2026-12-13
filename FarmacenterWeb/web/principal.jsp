<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FarmacenterWeb - Sistema de Inventario y Ventas</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
    <style>
        body {
            background-color: #121212;
            color: #ffffff;
            display: flex;
            min-height: 100vh;
            flex-direction: column;
            justify-content: center;
        }
        .login-card {
            background-color: #1e1e1e;
            border-top: 4px solid #2e7d32;
            border-radius: 8px;
            padding: 25px;
        }
        .input-field input { color: #ffffff !important; }
        .input-field label { color: #a5d6a7 !important; }
        .input-field input:focus {
            border-bottom: 1px solid #4caf50 !important;
            box-shadow: 0 1px 0 0 #4caf50 !important;
        }
        .btn-farmacenter { background-color: #2e7d32; width: 100%; }
        .btn-farmacenter:hover { background-color: #388e3c; }
    </style>
</head>
<body>
    <div class="container">
        <div class="row">
            <div class="col s12 m8 offset-m2 l6 offset-l3">
                <div class="card login-card z-depth-4">
                    <div class="center-align">
                        <i class="material-icons large green-text text-accent-4">local_pharmacy</i>
                        <h4 class="green-text text-lighten-1" style="margin-top: 5px;">Sistema Farmacenter</h4>
                        <p class="grey-text text-lighten-1">Gestión de Inventario y Ventas de Farmacia</p>
                    </div>

                    <% String error = (String) request.getAttribute("mensajeError");
                       if (error != null) { %>
                        <div class="card-panel red darken-4 white-text center-align" style="padding: 10px;">
                            <i class="material-icons tiny">error</i> <%= error %>
                        </div>
                    <% } %>

                    <% String exito = (String) request.getAttribute("mensajeExito");
                       if (exito != null) { %>
                        <div class="card-panel green darken-3 white-text center-align" style="padding: 10px;">
                            <i class="material-icons tiny">check_circle</i> <%= exito %>
                        </div>
                    <% } %>

                    <form action="<%= request.getContextPath() %>/AccesoServlet" method="POST" autocomplete="off">
                        <input type="hidden" name="accion" value="login">
                        <div class="input-field">
                            <i class="material-icons prefix green-text">email</i>
                            <input id="txtUsuario" name="txtUsuario" type="email" required placeholder="admin@farmacenter.com">
                            <label for="txtUsuario" class="active">Correo Electrónico (Usuario)</label>
                        </div>
                        <div class="input-field">
                            <i class="material-icons prefix green-text">lock</i>
                            <input id="txtPassword" name="txtPassword" type="password" required placeholder="Admin123*">
                            <label for="txtPassword" class="active">Contraseña</label>
                        </div>
                        <div class="center-align" style="margin-top: 20px;">
                            <button type="submit" class="btn waves-effect waves-light btn-farmacenter">
                                Ingresar <i class="material-icons right">send</i>
                            </button>
                        </div>
                    </form>

                    <div class="row" style="margin-top: 20px; margin-bottom: 0;">
                        <div class="col s6 left-align">
                            <a href="<%= request.getContextPath() %>/recuperarPassword.jsp" class="green-text text-accent-2">
                                ¿Recuperar contraseña?
                            </a>
                        </div>
                        <div class="col s6 right-align">
                            <a href="<%= request.getContextPath() %>/registroUsuario.jsp" class="green-text text-accent-2">
                                Registrarse
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/js/materialize.min.js"></script>
</body>
</html>
