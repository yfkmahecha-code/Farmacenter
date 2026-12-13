package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import modelo.CarritoItemBO;
import modelo.MedicamentoBO;
import modelo.MedicamentoDAO;
import modelo.UsuarioBO;

@WebServlet(name = "MedicamentoController", urlPatterns = {"/MedicamentoController"})
public class MedicamentoController extends HttpServlet {

    @SuppressWarnings("unchecked")
    private List<CarritoItemBO> obtenerCarrito(HttpSession session) {
        List<CarritoItemBO> carrito = (List<CarritoItemBO>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute("carrito", carrito);
        }
        return carrito;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect(request.getContextPath() + "/principal.jsp");
            return;
        }

        UsuarioBO usuario = (UsuarioBO) session.getAttribute("usuarioLogueado");
        String accion = request.getParameter("accion");
        MedicamentoDAO medDAO = new MedicamentoDAO();

        if ("registrarMedicamento".equals(accion)) {
            String nombre = request.getParameter("txtNombre");
            String descripcion = request.getParameter("txtDescripcion");
            double precio = Double.parseDouble(request.getParameter("txtPrecio"));
            int stock = Integer.parseInt(request.getParameter("txtStock"));
            int idCategoria = Integer.parseInt(request.getParameter("selCategoria"));

            if (medDAO.existeMedicamento(nombre)) {
                request.setAttribute("mensajeError", "El medicamento '" + nombre + "' ya existe en el inventario.");
                request.getRequestDispatcher("/modulos/registroMedicamento.jsp").forward(request, response);
                return;
            }

            MedicamentoBO med = new MedicamentoBO();
            med.setNombre(nombre);
            med.setDescripcion(descripcion);
            med.setPrecio(precio);
            med.setStock(stock);
            med.setIdCategoria(idCategoria);

            if (medDAO.registrarMedicamento(med)) {
                AccesoServlet.refrescarDatosSesion(session);
                request.setAttribute("mensajeExito", "Medicamento registrado satisfactoriamente en el inventario.");
                request.getRequestDispatcher("/modulos/inventario.jsp").forward(request, response);
            } else {
                request.setAttribute("mensajeError", "Error al guardar el medicamento.");
                request.getRequestDispatcher("/modulos/registroMedicamento.jsp").forward(request, response);
            }

        } else if ("agregarCarrito".equals(accion)) {
            int idMedicamento = Integer.parseInt(request.getParameter("idMedicamento"));
            int cantidad = Integer.parseInt(request.getParameter("txtCantidad"));
            MedicamentoBO med = medDAO.buscarPorId(idMedicamento);

            if (med == null || med.getStock() <= 0) {
                AccesoServlet.refrescarDatosSesion(session);
                request.setAttribute("mensajeError", "El medicamento seleccionado está agotado y no puede agregarse al carrito.");
                request.getRequestDispatcher("/modulos/inventario.jsp").forward(request, response);
                return;
            }

            List<CarritoItemBO> carrito = obtenerCarrito(session);
            int cantidadActualEnCarrito = 0;
            CarritoItemBO itemExistente = null;
            for (CarritoItemBO item : carrito) {
                if (item.getMedicamento().getIdMedicamento() == idMedicamento) {
                    itemExistente = item;
                    cantidadActualEnCarrito = item.getCantidad();
                    break;
                }
            }

            if (cantidad <= 0 || (cantidadActualEnCarrito + cantidad) > med.getStock()) {
                AccesoServlet.refrescarDatosSesion(session);
                request.setAttribute("mensajeError", "Cantidad no disponible en stock para '" + med.getNombre() + "'. Disponible: " + med.getStock() + " und.");
                request.getRequestDispatcher("/modulos/inventario.jsp").forward(request, response);
                return;
            }

            if (itemExistente != null) {
                itemExistente.setCantidad(itemExistente.getCantidad() + cantidad);
                itemExistente.setMedicamento(med);
            } else {
                carrito.add(new CarritoItemBO(med, cantidad));
            }

            AccesoServlet.refrescarDatosSesion(session);
            request.setAttribute("mensajeExito", "Se agregó '" + med.getNombre() + "' (" + cantidad + " und.) al carrito.");
            request.getRequestDispatcher("/modulos/inventario.jsp").forward(request, response);

        } else if ("procesarVenta".equals(accion)) {
            int idCliente = 1;
            try {
                idCliente = Integer.parseInt(request.getParameter("selCliente"));
            } catch (Exception ignored) {}

            List<CarritoItemBO> carrito = obtenerCarrito(session);
            boolean todoOk = !carrito.isEmpty();

            for (CarritoItemBO item : carrito) {
                boolean ok = medDAO.registrarVentaCompleta(
                        usuario.getIdUsuario(),
                        idCliente,
                        item.getMedicamento().getIdMedicamento(),
                        item.getCantidad()
                );
                if (!ok) {
                    todoOk = false;
                    break;
                }
            }

            if (todoOk) {
                carrito.clear();
            }

            AccesoServlet.refrescarDatosSesion(session);

            if (todoOk) {
                request.setAttribute("resultadoMensaje", "La compra del carrito se procesó satisfactoriamente y el inventario fue actualizado.");
                request.setAttribute("resultadoExito", true);
            } else {
                request.setAttribute("resultadoMensaje", "No se pudo procesar la compra. Verifique que el carrito tenga productos con stock disponible.");
                request.setAttribute("resultadoExito", false);
            }
            request.getRequestDispatcher("/modulos/resultadoVenta.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect(request.getContextPath() + "/principal.jsp");
            return;
        }
        String accion = request.getParameter("accion");
        if ("eliminarItem".equals(accion)) {
            int idMedicamento = Integer.parseInt(request.getParameter("idMedicamento"));
            List<CarritoItemBO> carrito = obtenerCarrito(session);
            carrito.removeIf(item -> item.getMedicamento().getIdMedicamento() == idMedicamento);
        } else if ("limpiarCarrito".equals(accion)) {
            obtenerCarrito(session).clear();
        }
        AccesoServlet.refrescarDatosSesion(session);
        response.sendRedirect(request.getContextPath() + "/modulos/inventario.jsp");
    }
}
