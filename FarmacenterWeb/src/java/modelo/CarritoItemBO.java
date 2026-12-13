package modelo;

public class CarritoItemBO {
    private MedicamentoBO medicamento;
    private int cantidad;

    public CarritoItemBO() {}

    public CarritoItemBO(MedicamentoBO medicamento, int cantidad) {
        this.medicamento = medicamento;
        this.cantidad = cantidad;
    }

    public MedicamentoBO getMedicamento() { return medicamento; }
    public void setMedicamento(MedicamentoBO medicamento) { this.medicamento = medicamento; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getSubtotal() {
        return medicamento != null ? medicamento.getPrecio() * cantidad : 0.0;
    }
}
