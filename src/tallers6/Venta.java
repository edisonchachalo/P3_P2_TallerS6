package tallers6;

public class Venta implements Comparable<Venta> {
    private Producto producto;
    private String mes;
    private double ventaMensual;

    public Venta(Producto producto, String mes, double ventaMensual) {
        this.producto = producto;
        this.mes = mes;
        this.ventaMensual = ventaMensual;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public double getVentaMensual() {
        return ventaMensual;
    }

    public void setVentaMensual(double ventaMensual) {
        this.ventaMensual = ventaMensual;
    }

    @Override
    public String toString() {
        return producto.toString() +
                "\nMes: " + mes +
                "\nVenta Mensual: $" + ventaMensual;
    }

    @Override
    public int compareTo(Venta o) {
        return Integer.compare(this.producto.getIdProducto(), o.getProducto().getIdProducto());
    }
}
