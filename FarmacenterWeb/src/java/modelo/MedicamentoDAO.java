package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicamentoDAO {

    public List<MedicamentoBO> listarMedicamentos() {
        List<MedicamentoBO> lista = new ArrayList<>();
        String sql = "SELECT m.id_medicamento, m.nombre, m.descripcion, m.precio, m.stock, " +
                     "m.id_categoria, c.nombre_categoria, l.codigo_lote, l.fecha_vencimiento " +
                     "FROM medicamento m " +
                     "INNER JOIN categoria c ON m.id_categoria = c.id_categoria " +
                     "LEFT JOIN lote l ON m.id_medicamento = l.id_medicamento " +
                     "ORDER BY m.id_medicamento ASC";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                MedicamentoBO med = new MedicamentoBO();
                med.setIdMedicamento(rs.getInt("id_medicamento"));
                med.setNombre(rs.getString("nombre"));
                med.setDescripcion(rs.getString("descripcion"));
                med.setPrecio(rs.getDouble("precio"));
                med.setStock(rs.getInt("stock"));
                med.setIdCategoria(rs.getInt("id_categoria"));
                med.setNombreCategoria(rs.getString("nombre_categoria"));
                med.setCodigoLote(rs.getString("codigo_lote"));
                med.setFechaVencimiento(rs.getString("fecha_vencimiento"));
                lista.add(med);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en listarMedicamentos: " + e.getMessage(), e);
        }
        return lista;
    }

    public MedicamentoBO buscarPorId(int idMedicamento) {
        String sql = "SELECT m.id_medicamento, m.nombre, m.descripcion, m.precio, m.stock, " +
                     "m.id_categoria, c.nombre_categoria, l.codigo_lote, l.fecha_vencimiento " +
                     "FROM medicamento m " +
                     "INNER JOIN categoria c ON m.id_categoria = c.id_categoria " +
                     "LEFT JOIN lote l ON m.id_medicamento = l.id_medicamento " +
                     "WHERE m.id_medicamento = ?";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idMedicamento);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    MedicamentoBO med = new MedicamentoBO();
                    med.setIdMedicamento(rs.getInt("id_medicamento"));
                    med.setNombre(rs.getString("nombre"));
                    med.setDescripcion(rs.getString("descripcion"));
                    med.setPrecio(rs.getDouble("precio"));
                    med.setStock(rs.getInt("stock"));
                    med.setIdCategoria(rs.getInt("id_categoria"));
                    med.setNombreCategoria(rs.getString("nombre_categoria"));
                    med.setCodigoLote(rs.getString("codigo_lote"));
                    med.setFechaVencimiento(rs.getString("fecha_vencimiento"));
                    return med;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en buscarPorId: " + e.getMessage(), e);
        }
        return null;
    }

    public List<MedicamentoBO> listarProximosAVencer() {
        List<MedicamentoBO> lista = new ArrayList<>();
        String sql = "SELECT m.id_medicamento, m.nombre, m.descripcion, m.precio, m.stock, " +
                     "m.id_categoria, c.nombre_categoria, l.codigo_lote, l.fecha_vencimiento " +
                     "FROM medicamento m " +
                     "INNER JOIN categoria c ON m.id_categoria = c.id_categoria " +
                     "INNER JOIN lote l ON m.id_medicamento = l.id_medicamento " +
                     "WHERE l.fecha_vencimiento <= DATE_ADD(CURDATE(), INTERVAL 30 DAY) " +
                     "ORDER BY l.fecha_vencimiento ASC";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                MedicamentoBO med = new MedicamentoBO();
                med.setIdMedicamento(rs.getInt("id_medicamento"));
                med.setNombre(rs.getString("nombre"));
                med.setDescripcion(rs.getString("descripcion"));
                med.setPrecio(rs.getDouble("precio"));
                med.setStock(rs.getInt("stock"));
                med.setIdCategoria(rs.getInt("id_categoria"));
                med.setNombreCategoria(rs.getString("nombre_categoria"));
                med.setCodigoLote(rs.getString("codigo_lote"));
                med.setFechaVencimiento(rs.getString("fecha_vencimiento"));
                lista.add(med);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en listarProximosAVencer: " + e.getMessage(), e);
        }
        return lista;
    }

    public int calcularTotalUnidadesInventario() {
        String sql = "SELECT COALESCE(SUM(stock), 0) AS total_unidades FROM medicamento";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("total_unidades");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en calcularTotalUnidadesInventario: " + e.getMessage(), e);
        }
        return 0;
    }

    public boolean existeMedicamento(String nombre) {
        String sql = "SELECT id_medicamento FROM medicamento WHERE LOWER(TRIM(nombre)) = LOWER(?)";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre.trim());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en existeMedicamento: " + e.getMessage(), e);
        }
    }

    public boolean registrarMedicamento(MedicamentoBO m) {
        String sql = "INSERT INTO medicamento (nombre, descripcion, precio, stock, id_categoria) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombre().trim());
            ps.setString(2, m.getDescripcion().trim());
            ps.setDouble(3, m.getPrecio());
            ps.setInt(4, m.getStock());
            ps.setInt(5, m.getIdCategoria());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error SQL en registrarMedicamento: " + e.getMessage(), e);
        }
    }

    public boolean registrarVentaCompleta(int idUsuario, int idCliente, int idMedicamento, int cantidad) {
        Connection con = null;
        try {
            con = Conexion.obtenerConexion();
            con.setAutoCommit(false);

            double precioUnitario = 0;
            int stockActual = 0;
            String sqlCheck = "SELECT precio, stock FROM medicamento WHERE id_medicamento = ? FOR UPDATE";
            try (PreparedStatement psCheck = con.prepareStatement(sqlCheck)) {
                psCheck.setInt(1, idMedicamento);
                try (ResultSet rs = psCheck.executeQuery()) {
                    if (rs.next()) {
                        precioUnitario = rs.getDouble("precio");
                        stockActual = rs.getInt("stock");
                    } else {
                        con.rollback();
                        return false;
                    }
                }
            }

            if (cantidad <= 0 || stockActual <= 0 || stockActual < cantidad) {
                con.rollback();
                return false;
            }

            double total = precioUnitario * cantidad;

            int idVentaGenerada = 0;
            String sqlVenta = "INSERT INTO venta (total, id_usuario, id_cliente) VALUES (?, ?, ?)";
            try (PreparedStatement psVenta = con.prepareStatement(sqlVenta, PreparedStatement.RETURN_GENERATED_KEYS)) {
                psVenta.setDouble(1, total);
                psVenta.setInt(2, idUsuario);
                psVenta.setInt(3, idCliente);
                psVenta.executeUpdate();
                try (ResultSet rsKeys = psVenta.getGeneratedKeys()) {
                    if (rsKeys.next()) {
                        idVentaGenerada = rsKeys.getInt(1);
                    }
                }
            }

            String sqlDetalle = "INSERT INTO venta_medicamento (id_venta, id_medicamento, cantidad, subtotal) VALUES (?, ?, ?, ?)";
            try (PreparedStatement psDetalle = con.prepareStatement(sqlDetalle)) {
                psDetalle.setInt(1, idVentaGenerada);
                psDetalle.setInt(2, idMedicamento);
                psDetalle.setInt(3, cantidad);
                psDetalle.setDouble(4, total);
                psDetalle.executeUpdate();
            }

            String sqlStock = "UPDATE medicamento SET stock = stock - ? WHERE id_medicamento = ?";
            try (PreparedStatement psStock = con.prepareStatement(sqlStock)) {
                psStock.setInt(1, cantidad);
                psStock.setInt(2, idMedicamento);
                psStock.executeUpdate();
            }

            con.commit();
            return true;
        } catch (SQLException e) {
            if (con != null) {
                try { con.rollback(); } catch (SQLException ex) {}
            }
            throw new RuntimeException("Error SQL en registrarVentaCompleta: " + e.getMessage(), e);
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {}
            }
        }
    }
}
