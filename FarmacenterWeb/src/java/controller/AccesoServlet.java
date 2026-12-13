package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import modelo.CarritoItemBO;
import modelo.MedicamentoDAO;
import modelo.UsuarioBO;
import modelo.UsuarioDAO;

@WebServlet(name = "AccesoServlet", urlPatterns = {"/AccesoServlet"})
public class AccesoServlet extends HttpServlet {

    public static void refrescarDatosSesion(HttpSession session) {
        MedicamentoDAO medDAO = new MedicamentoDAO();
        session.setAttribute("listaMedicamentos", medDAO.listarMedicamentos());
        session.setAttribute("proximosAVencer", medDAO.listarProximosAVencer());
        session.setAttribute("totalUnidadesInventario", medDAO.calcularTotalUnidadesInventario());
        if (session.getAttribute("carrito") == null) {
            session.setAttribute("carrito", new ArrayList<CarritoItemBO>());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        if (accion == null) accion = "login";

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        switch (accion) {
            case "login": {
                String email = request.getParameter("txtUsuario");
                String password = request.getParameter("txtPassword");

                UsuarioBO usuario = usuarioDAO.validarAcceso(email, password);
                if (usuario != null) {
                    HttpSession session = request.getSession();
                    session.setAttribute("usuarioLogueado", usuario);
                    refrescarDatosSesion(session);

                    response.sendRedirect(request.getContextPath() + "/modulos/inventario.jsp");
                } else {
                    request.setAttribute("mensajeError", "Datos incorrectos. Verifique su correo y contraseña.");
                    request.getRequestDispatcher("/principal.jsp").forward(request, response);
                }
                break;
            }

            case "registrar": {
                String nombre = request.getParameter("txtNombre");
                String apellido = request.getParameter("txtApellido");
                String email = request.getParameter("txtEmail");
                String password = request.getParameter("txtPassword");
                int idRol = Integer.parseInt(request.getParameter("selRol"));

                if (usuarioDAO.existeEmail(email)) {
                    request.setAttribute("mensajeError", "El correo " + email + " ya está registrado.");
                    request.getRequestDispatcher("/registroUsuario.jsp").forward(request, response);
                } else {
                    UsuarioBO nuevo = new UsuarioBO();
                    nuevo.setNombre(nombre);
                    nuevo.setApellido(apellido);
                    nuevo.setEmail(email);
                    nuevo.setPassword(password);
                    nuevo.setIdRol(idRol);

                    if (usuarioDAO.registrarUsuario(nuevo)) {
                        request.setAttribute("mensajeExito", "Usuario registrado correctamente. Ya puede iniciar sesión.");
                        request.getRequestDispatcher("/principal.jsp").forward(request, response);
                    } else {
                        request.setAttribute("mensajeError", "No se pudo registrar el usuario.");
                        request.getRequestDispatcher("/registroUsuario.jsp").forward(request, response);
                    }
                }
                break;
            }

            case "recuperar": {
                String email = request.getParameter("txtEmail");
                String nuevaPass = request.getParameter("txtNuevaPassword");

                if (!usuarioDAO.existeEmail(email)) {
                    request.setAttribute("mensajeError", "No existe ninguna cuenta asociada a ese correo.");
                    request.getRequestDispatcher("/recuperarPassword.jsp").forward(request, response);
                } else if (usuarioDAO.actualizarPassword(email, nuevaPass)) {
                    request.setAttribute("mensajeExito", "Contraseña actualizada exitosamente.");
                    request.getRequestDispatcher("/principal.jsp").forward(request, response);
                } else {
                    request.setAttribute("mensajeError", "Error al actualizar la contraseña.");
                    request.getRequestDispatcher("/recuperarPassword.jsp").forward(request, response);
                }
                break;
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if ("logout".equals(accion)) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
        }
        response.sendRedirect(request.getContextPath() + "/principal.jsp");
    }
}
