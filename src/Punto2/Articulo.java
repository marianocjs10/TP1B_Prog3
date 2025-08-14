package Punto2;

import java.util.ArrayList;
import java.util.List;

public class Articulo {
    private int codigo;
    private String denominacion;
    private double precio;
    private String unidadMedida;
    private List<DetalleFactura> detallesFactura = new ArrayList<>();

    public Articulo() {
    }

    public Articulo(int codigo, String denominacion, double precio, String unidadMedida) {
        this.codigo = codigo;
        this.denominacion = denominacion;
        this.precio = precio;
        this.unidadMedida = unidadMedida;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public void setDenominacion(String denominacion) {
        this.denominacion = denominacion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public void addDetalleFactura(DetalleFactura detalle){
        this.detallesFactura.add(detalle);
        detalle.setArticulo(this);
    }

    @Override
    public String toString() {
        return "(Articulo): " +
                "\n> codigo= " + codigo +
                "\n> denominacion= " + denominacion +
                "\n> precio= " + precio;
    }
}
