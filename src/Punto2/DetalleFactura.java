package Punto2;

public class DetalleFactura {
    private int cantidad;
    private double subtotal;
    private Factura factura;
    private Articulo articulo;

    public DetalleFactura() {
    }

    public DetalleFactura(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public String toString() {
        return "(DetalleFactura): " +
                "\n- AR " + articulo +
                "\n- cantidad= " + cantidad +
                "\n- subtotal= " + subtotal;
    }
}
