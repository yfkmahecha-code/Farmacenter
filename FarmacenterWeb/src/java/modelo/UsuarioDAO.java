package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UsuarioDAO {

    private void asegurarDatosIniciales(Connection con) throws SQLException {
        try (Statement st = con.createStatement()) {
            st.executeUpdate("INSERT IGNORE INTO rol (id_rol, nombre_rol) VALUES (1, 'Administrador'), (2, 'Farmacéutico')");
            st.executeUpdate("INSERT IGNORE INTO categoria (id_categoria, nombre_categoria) VALUES " +
                    "(1, 'Analgésicos'), (2, 'Antibióticos'), (3, 'Antigripales'), " +
                    "(4, 'Vitaminas y Suplementos'), (5, 'Gastrointestinales'), " +
                    "(6, 'Antialérgicos'), (7, 'Cardiovasculares y Metabólicos')");
            st.executeUpdate("INSERT IGNORE INTO cliente (id_cliente, documento, nombre, telefono) VALUES " +
                    "(1, '1020304050', 'Cliente General', '3001234567')");
            st.executeUpdate("INSERT IGNORE INTO usuario (nombre, apellido, email, password, id_rol) VALUES " +
                    "('Administrador', 'Farmacenter', 'admin@farmacenter.com', 'Admin123*', 1), " +
                    "('Yecid', 'Mahecha', 'yecid@farmacenter.com', 'Yecid123*', 1)");
            st.executeUpdate("INSERT IGNORE INTO medicamento (id_medicamento, nombre, descripcion, precio, stock, id_categoria) VALUES " +
                    "(1, 'Acetaminofén 500mg', 'Caja x 20 tabletas - Analgésico y antipirético', 4500.00, 120, 1), " +
                    "(2, 'Ibuprofeno 400mg', 'Caja x 30 cápsulas blandas - Antiinflamatorio', 8200.00, 85, 1), " +
                    "(3, 'Amoxicilina 500mg', 'Caja x 21 cápsulas - Antibiótico de amplio espectro', 14500.00, 50, 2), " +
                    "(4, 'Noxpirin Plus', 'Caja x 12 cápsulas - Alivio síntomas de gripa', 11000.00, 95, 3), " +
                    "(5, 'Vitamina C 1000mg + Zinc', 'Tubo x 10 tabletas efervescentes', 16800.00, 60, 4), " +
                    "(6, 'Loratadina 10mg', 'Caja x 10 tabletas - Antihistamínico oral', 6400.00, 75, 6), " +
                    "(7, 'Omeprazol 20mg', 'Caja x 14 cápsulas - Protector gástrico (Agotado)', 9500.00, 0, 5), " +
                    "(8, 'Losartán 50mg', 'Caja x 30 tabletas recubiertas - Control de presión', 15200.00, 65, 7), " +
                    "(9, 'Dolex Gripa', 'Caja x 24 tabletas - Congestión y malestar general', 12400.00, 110, 3), " +
                    "(10, 'Azitromicina 500mg', 'Caja x 3 tabletas - Antibiótico macrólido', 22500.00, 45, 2), " +
                    "(11, 'Cetirizina 10mg', 'Caja x 10 tabletas - Alivio de alergias', 7800.00, 80, 6), " +
                    "(12, 'Naproxeno 250mg', 'Caja x 20 tabletas - Analgésico y antiinflamatorio', 9100.00, 55, 1), " +
                    "(13, 'Metformina 850mg', 'Caja x 30 tabletas - Control metabólico', 11800.00, 40, 7), " +
                    "(14, 'Salbutamol 100mcg', 'Inhalador x 200 dosis - Broncodilatador', 24000.00, 70, 3), " +
                    "(15, 'Complejo B Forte', 'Caja x 30 tabletas recubiertas - Suplemento vitamínico', 13500.00, 90, 4), " +
                    "(16, 'Diclofenaco 50mg', 'Caja x 20 grageas - Antiinflamatorio no esteroideo', 7200.00, 35, 1), " +
                    "(17, 'Atorvastatina 20mg', 'Caja x 30 tabletas - Cuidado cardiovascular', 18900.00, 50, 7), " +
                    "(18, 'Bismuto Subsalicilato', 'Frasco x 150 mL - Malestar estomacal y diarrea', 15600.00, 45, 5), " +
                    "(19, 'Vitamina D3 2000 UI', 'Frasco x 60 cápsulas blandas - Suplemento nutricional', 26500.00, 60, 4), " +
                    "(20, 'Cefalexina 500mg', 'Caja x 10 cápsulas - Antibiótico cefalosporina', 13900.00, 30, 2)");
            st.executeUpdate("INSERT IGNORE INTO lote (codigo_lote, fecha_vencimiento, cantidad, id_medicamento) VALUES " +
                    "('LOT-AC500-01', '2027-08-15', 120, 1), ('LOT-IB400-02', '2027-05-20', 85, 2), " +
                    "('LOT-AM500-03', '2026-12-28', 50, 3), ('LOT-NX001-04', '2027-11-10', 95, 4), " +
                    "('LOT-VC100-05', '2028-02-28', 60, 5), ('LOT-LR010-06', '2027-09-12', 75, 6), " +
                    "('LOT-OM020-07', '2027-07-01', 0, 7), ('LOT-LS050-08', '2028-01-18', 65, 8), " +
                    "('LOT-DG024-09', '2027-06-22', 110, 9), ('LOT-AZ500-10', '2027-10-05', 45, 10), " +
                    "('LOT-CT010-11', '2027-08-30', 80, 11), ('LOT-NP250-12', '2027-04-14', 55, 12), " +
                    "('LOT-MT850-13', '2028-03-10', 40, 13), ('LOT-SB100-14', '2027-09-25', 70, 14), " +
                    "('LOT-CB030-15', '2028-04-02', 90, 15), ('LOT-DC050-16', '2027-05-11', 35, 16), " +
                    "('LOT-AT020-17', '2028-01-29', 50, 17), ('LOT-BS150-18', '2027-07-19', 45, 18), " +
                    "('LOT-VD200-19', '2028-05-15', 60, 19), ('LOT-CF500-20', '2027-03-20', 30, 20)");
        }
    }

    public UsuarioBO validarAcceso(String email, String password) {
        UsuarioBO usuario = null;
        String correoLimpio = email != null ? email.trim() : "";
        String claveLimpia = password != null ? password.trim() : "";

        String sql = "SELECT u.id_usuario, u.nombre, u.apellido, u.email, u.id_rol, r.nombre_rol " +
                     "FROM usuario u INNER JOIN rol r ON u.id_rol = r.id_rol " +
                     "WHERE LOWER(TRIM(u.email)) = LOWER(?) AND TRIM(u.password) = ?";
        try (Connection con = Conexion.obtenerConexion()) {
            asegurarDatosIniciales(con);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, correoLimpio);
                ps.setString(2, claveLimpia);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        usuario = new UsuarioBO();
                        usuario.setIdUsuario(rs.getInt("id_usuario"));
                        usuario.setNombre(rs.getString("nombre"));
                        usuario.setApellido(rs.getString("apellido"));
                        usuario.setEmail(rs.getString("email"));
                        usuario.setIdRol(rs.getInt("id_rol"));
                        usuario.setNombreRol(rs.getString("nombre_rol"));
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en validarAcceso: " + e.getMessage(), e);
        }
        return usuario;
    }

    public boolean existeEmail(String email) {
        String sql = "SELECT id_usuario FROM usuario WHERE LOWER(TRIM(email)) = LOWER(?)";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email != null ? email.trim() : "");
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en existeEmail: " + e.getMessage(), e);
        }
    }

    public boolean registrarUsuario(UsuarioBO u) {
        String sql = "INSERT INTO usuario (nombre, apellido, email, password, id_rol) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre().trim());
            ps.setString(2, u.getApellido().trim());
            ps.setString(3, u.getEmail().trim());
            ps.setString(4, u.getPassword().trim());
            ps.setInt(5, u.getIdRol() > 0 ? u.getIdRol() : 2);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en registrarUsuario: " + e.getMessage(), e);
        }
    }

    public boolean actualizarPassword(String email, String nuevaPassword) {
        String sql = "UPDATE usuario SET password = ? WHERE LOWER(TRIM(email)) = LOWER(?)";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nuevaPassword.trim());
            ps.setString(2, email.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en actualizarPassword: " + e.getMessage(), e);
        }
    }
}
