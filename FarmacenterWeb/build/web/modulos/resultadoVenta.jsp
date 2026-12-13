<%@page import="modelo.UsuarioBO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    UsuarioBO usuario = (UsuarioBO) session.getAttribute("usuarioLogueado");
    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/principal.jsp");
        return;
    }
    String mensaje = (String) request.getAttribute("resultadoMensaje");
    Boolean exito = (Boolean) request.getAttribute("resultadoExito");
    if (exito == null) exito = false;
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Resultado de Compra - FarmacenterWeb</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
    <style>
        body { background-color: #121212; color: #fff; display: flex; min-height: 100vh; align-items: center; }
        .card-dark { background-color: #1e1e1e; border-top: 4px solid #2e7d32; padding: 30px; }
    </style>
</head>
<body>
    <div class="container">
        <div class="row">
            <div class="col s12 m6 offset-m3">
                <div class="card card-dark center-align">
                    <i class="material-icons large <%= exito ? "green-text text-accent-3" : "red-text" %>">
                        <%= exito ? "check_circle" : "error" %>
                    </i>
                    <h5><%= exito ? "¡Compra Registrada!" : "Aviso de Operación" %></h5>
                    <p><%= mensaje != null ? mensaje : "Operación finalizada." %></p>
                    <br>
                    <a href="<%= request.getContextPath() %>/modulos/inventario.jsp" class="btn green darken-3 waves-effect waves-light">
                        Aceptar y Volver al Inventario
                    </a>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
