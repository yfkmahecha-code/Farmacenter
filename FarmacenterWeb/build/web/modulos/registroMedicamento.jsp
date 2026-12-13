<%@page import="modelo.UsuarioBO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    UsuarioBO usuario = (UsuarioBO) session.getAttribute("usuarioLogueado");
    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/principal.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registrar Medicamento - FarmacenterWeb</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">
    <style>
        body { background-color: #121212; color: #fff; padding-top: 30px; }
        .card-dark { background-color: #1e1e1e; border-top: 4px solid #2e7d32; padding: 25px; }
        .input-field input { color: #fff !important; }
        .select-wrapper input.select-dropdown { color: #fff !important; }
    </style>
</head>
<body>
    <div class="container">
        <div class="row">
            <div class="col s12 m8 offset-m2">
                <div class="card card-dark">
                    <h5 class="green-text text-lighten-1 center-align">Registrar Nuevo Medicamento</h5>
                    <% String error = (String) request.getAttribute("mensajeError");
                       if (error != null) { %>
                        <div class="card-panel red darken-4 white-text center-align"><%= error %></div>
                    <% } %>

                    <form action="<%= request.getContextPath() %>/MedicamentoController" method="POST">
                        <input type="hidden" name="accion" value="registrarMedicamento">
                        <div class="input-field">
                            <input id="txtNombre" name="txtNombre" type="text" required>
                            <label for="txtNombre">Nombre del Medicamento (Ej. Loratadina 10mg)</label>
                        </div>
                        <div class="input-field">
                            <input id="txtDescripcion" name="txtDescripcion" type="text" required>
                            <label for="txtDescripcion">Presentación / Descripción</label>
                        </div>
                        <div class="input-field">
                            <input id="txtPrecio" name="txtPrecio" type="number" step="100" min="100" required>
                            <label for="txtPrecio">Precio Unitario (COP)</label>
                        </div>
                        <div class="input-field">
                            <input id="txtStock" name="txtStock" type="number" min="0" required>
                            <label for="txtStock">Cantidad Inicial en Stock</label>
                        </div>
                        <div class="input-field">
                            <select name="selCategoria">
                                <option value="1">Analgésicos</option>
                                <option value="2">Antibióticos</option>
                                <option value="3">Antigripales</option>
                                <option value="4">Vitaminas y Suplementos</option>
                                <option value="5">Gastrointestinales</option>
                                <option value="6">Antialérgicos</option>
                                <option value="7">Cardiovasculares y Metabólicos</option>
                            </select>
                            <label>Categoría</label>
                        </div>
                        <div class="center-align" style="margin-top: 20px;">
                            <button type="submit" class="btn green darken-3">Guardar Medicamento</button>
                            <a href="<%= request.getContextPath() %>/modulos/inventario.jsp" class="btn grey darken-3">Cancelar</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/js/materialize.min.js"></script>
    <script>document.addEventListener('DOMContentLoaded', function() { M.FormSelect.init(document.querySelectorAll('select')); });</script>
</body>
</html>
