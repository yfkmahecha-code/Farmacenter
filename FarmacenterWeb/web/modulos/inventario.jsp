<%@page import="java.util.List"%>
<%@page import="modelo.CarritoItemBO"%>
<%@page import="modelo.MedicamentoBO"%>
<%@page import="modelo.UsuarioBO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    UsuarioBO usuario = (UsuarioBO) session.getAttribute("usuarioLogueado");
    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/principal.jsp");
        return;
    }
    List<MedicamentoBO> lista = (List<MedicamentoBO>) session.getAttribute("listaMedicamentos");
    List<MedicamentoBO> porVencer = (List<MedicamentoBO>) session.getAttribute("proximosAVencer");
    Integer totalUnidadesObj = (Integer) session.getAttribute("totalUnidadesInventario");
    int totalUnidades = totalUnidadesObj != null ? totalUnidadesObj : 0;
    List<CarritoItemBO> carrito = (List<CarritoItemBO>) session.getAttribute("carrito");
    int totalItemsCarrito = 0;
    double totalCarritoPrecio = 0.0;
    if (carrito != null) {
        for (CarritoItemBO c : carrito) {
            totalItemsCarrito += c.getCantidad();
            totalCarritoPrecio += c.getSubtotal();
        }
    }
    int countPorVencer = porVencer != null ? porVencer.size() : 0;
    int countReferencias = lista != null ? lista.size() : 0;
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Inventario y Catálogo - FarmacenterWeb</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
    <style>
        body { background-color: #121212; color: #ffffff; }
        nav { background-color: #1b5e20; }
        .card-panel-dark { background-color: #1e1e1e; border-radius: 8px; padding: 20px; }
        .stat-box { background-color: #252525; border-left: 4px solid #4caf50; border-radius: 6px; padding: 14px 18px; margin-bottom: 15px; }
        .alerta-box { background-color: #2c2108; border-left: 4px solid #ffb300; border-radius: 6px; padding: 14px 18px; margin-bottom: 18px; display: none; }
        .carrito-box { background-color: #1b2620; border: 1px solid #2e7d32; border-radius: 8px; padding: 16px; margin-top: 22px; }
        table.striped > tbody > tr:nth-child(odd) { background-color: #252525; }
        table.striped > tbody > tr:nth-child(even) { background-color: #1c1c1c; }
        th { color: #81c784; }
        .bell-btn { position: relative; cursor: pointer; }
        .bell-badge {
            background-color: #ff9800;
            color: #121212;
            font-weight: bold;
            border-radius: 10px;
            padding: 2px 7px;
            font-size: 0.78rem;
            margin-left: 4px;
        }
    </style>
</head>
<body>
    <nav>
        <div class="nav-wrapper container">
            <a href="#" class="brand-logo"><i class="material-icons">local_pharmacy</i>FarmacenterWeb</a>
            <ul class="right">
                <li>
                    <a href="#seccion-inventario">
                        <i class="material-icons left">inventory_2</i>Inventario (<%= totalUnidades %> und.)
                    </a>
                </li>
                <li>
                    <a href="javascript:void(0)" onclick="toggleAlertasVencimiento()" class="bell-btn" title="Medicamentos próximos a vencer">
                        <i class="material-icons left amber-text text-lighten-2">notifications_active</i>
                        Alertas <span class="bell-badge"><%= countPorVencer %></span>
                    </a>
                </li>
                <li>
                    <a href="#seccion-carrito">
                        <i class="material-icons left">shopping_cart</i>Carrito (<%= totalItemsCarrito %>)
                    </a>
                </li>
                <li>
                    <a href="<%= request.getContextPath() %>/modulos/registroMedicamento.jsp">
                        <i class="material-icons left">add_box</i>Nuevo
                    </a>
                </li>
                <li>
                    <a href="<%= request.getContextPath() %>/AccesoServlet?accion=logout">
                        <i class="material-icons left">exit_to_app</i>Salir
                    </a>
                </li>
            </ul>
        </div>
    </nav>

    <div class="container" style="margin-top: 25px;">
        <div class="card-panel-dark z-depth-3">
            <h5>Bienvenido(a), <span class="green-text text-accent-3"><%= usuario.getNombre() %> <%= usuario.getApellido() %></span>
                <small class="grey-text">(<%= usuario.getNombreRol() %>)</small>
            </h5>

            <div id="seccion-inventario" class="row" style="margin-top: 12px; margin-bottom: 5px;">
                <div class="col s12 m6">
                    <div class="stat-box">
                        <span class="green-text text-accent-3"><strong>INVENTARIO TOTAL DISPONIBLE</strong></span>
                        <h5 style="margin: 6px 0 2px 0;"><%= totalUnidades %> unidades en total</h5>
                        <small class="grey-text">Distribuidas en <%= countReferencias %> medicamentos registrados (1 agotado).</small>
                    </div>
                </div>
                <div class="col s12 m6">
                    <div class="stat-box" style="border-left-color: #ffb300;">
                        <span class="amber-text text-lighten-2"><strong>CAMPANITA DE VENCIMIENTOS</strong></span>
                        <h5 style="margin: 6px 0 2px 0;"><%= countPorVencer %> medicamento próximo a vencer</h5>
                        <small class="grey-text">Haz clic en la campanita del menú para ver el detalle.</small>
                    </div>
                </div>
            </div>

            <div id="panel-vencimientos" class="alerta-box">
                <h6 class="amber-text text-lighten-2" style="margin-top: 0;">
                    <i class="material-icons tiny">warning</i> Aviso: Hay medicamentos próximos a vencer
                </h6>
                <% if (porVencer != null && !porVencer.isEmpty()) {
                    for (MedicamentoBO pv : porVencer) { %>
                        <p style="margin: 6px 0;">
                            Hay un medicamento próximo a vencer: <strong><%= pv.getNombre() %></strong>
                            (Lote: <code><%= pv.getCodigoLote() %></code>, vence el <strong><%= pv.getFechaVencimiento() %></strong>,
                            stock actual: <strong><%= pv.getStock() %> und.</strong>).
                        </p>
                <%  }
                } else { %>
                    <p style="margin: 6px 0;">No hay medicamentos próximos a vencer.</p>
                <% } %>
            </div>

            <% String error = (String) request.getAttribute("mensajeError");
               if (error != null) { %>
                <div class="card-panel red darken-4 white-text"><%= error %></div>
            <% } %>

            <% String exito = (String) request.getAttribute("mensajeExito");
               if (exito != null) { %>
                <div class="card-panel green darken-3 white-text"><%= exito %></div>
            <% } %>

            <p class="grey-text text-lighten-1">Catálogo de 20 medicamentos. Selecciona la cantidad y usa <strong>Agregar al carrito</strong>.</p>

            <table class="striped responsive-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Medicamento</th>
                        <th>Categoría</th>
                        <th>Precio Unitario</th>
                        <th>Stock Disponible</th>
                        <th>Carrito</th>
                    </tr>
                </thead>
                <tbody>
                    <% if (lista != null) {
                        for (MedicamentoBO m : lista) {
                            boolean agotado = m.getStock() <= 0; %>
                        <tr>
                            <td><%= m.getIdMedicamento() %></td>
                            <td>
                                <strong><%= m.getNombre() %></strong><br>
                                <small class="grey-text"><%= m.getDescripcion() %></small>
                            </td>
                            <td><span class="new badge green darken-2" data-badge-caption=""><%= m.getNombreCategoria() %></span></td>
                            <td>$ <%= String.format("%,.0f", m.getPrecio()) %></td>
                            <td>
                                <% if (!agotado) { %>
                                    <span class="green-text text-accent-3"><strong><%= m.getStock() %> und.</strong></span>
                                <% } else { %>
                                    <span class="red-text text-lighten-2"><strong>Agotado (0 und.)</strong></span>
                                <% } %>
                            </td>
                            <td>
                                <% if (!agotado) { %>
                                    <form action="<%= request.getContextPath() %>/MedicamentoController" method="POST" style="display:flex; gap:8px; align-items:center;">
                                        <input type="hidden" name="accion" value="agregarCarrito">
                                        <input type="hidden" name="idMedicamento" value="<%= m.getIdMedicamento() %>">
                                        <input type="number" name="txtCantidad" min="1" max="<%= m.getStock() %>" value="1"
                                               style="width: 58px; color: #fff; text-align:center; margin-bottom:0;">
                                        <button type="submit" class="btn-small green darken-3 waves-effect waves-light">
                                            Agregar al carrito
                                        </button>
                                    </form>
                                <% } else { %>
                                    <button type="button" class="btn-small grey darken-2 disabled" disabled>
                                        Agotado
                                    </button>
                                <% } %>
                            </td>
                        </tr>
                    <%  }
                    } %>
                </tbody>
            </table>

            <div id="seccion-carrito" class="carrito-box">
                <h6 class="green-text text-accent-3" style="margin-top: 0;">
                    <i class="material-icons tiny">shopping_cart</i> Carrito de Compras (<%= totalItemsCarrito %> und.)
                </h6>
                <% if (carrito != null && !carrito.isEmpty()) { %>
                    <table class="striped responsive-table">
                        <thead>
                            <tr>
                                <th>Medicamento</th>
                                <th>Cantidad</th>
                                <th>Subtotal</th>
                                <th>Quitar</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for (CarritoItemBO item : carrito) { %>
                                <tr>
                                    <td><%= item.getMedicamento().getNombre() %></td>
                                    <td><%= item.getCantidad() %> und.</td>
                                    <td>$ <%= String.format("%,.0f", item.getSubtotal()) %></td>
                                    <td>
                                        <a href="<%= request.getContextPath() %>/MedicamentoController?accion=eliminarItem&idMedicamento=<%= item.getMedicamento().getIdMedicamento() %>"
                                           class="btn-small red darken-3">Quitar</a>
                                    </td>
                                </tr>
                            <% } %>
                        </tbody>
                    </table>
                    <div style="margin-top: 14px; display:flex; justify-content:space-between; align-items:center; flex-wrap:wrap; gap:10px;">
                        <strong>Total a pagar: $ <%= String.format("%,.0f", totalCarritoPrecio) %></strong>
                        <form action="<%= request.getContextPath() %>/MedicamentoController" method="POST" style="margin:0;">
                            <input type="hidden" name="accion" value="procesarVenta">
                            <input type="hidden" name="selCliente" value="1">
                            <button type="submit" class="btn green darken-2 waves-effect waves-light">
                                Confirmar Compra del Carrito
                            </button>
                        </form>
                    </div>
                <% } else { %>
                    <p class="grey-text" style="margin-bottom: 0;">Tu carrito está vacío. Agrega medicamentos disponibles desde el catálogo.</p>
                <% } %>
            </div>
        </div>
    </div>

    <script src="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/js/materialize.min.js"></script>
    <script>
        function toggleAlertasVencimiento() {
            var panel = document.getElementById("panel-vencimientos");
            if (!panel) return;
            panel.style.display = (panel.style.display === "block") ? "none" : "block";
        }
    </script>
</body>
</html>
