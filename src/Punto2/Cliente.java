package Punto2;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int numero;
    private String razonSocial;
    private long cuit;
    private List<Factura> facturas = new ArrayList<>();

    public Cliente() {
    }

    public Cliente(int numero, String razonSocial, long cuit) {
        this.numero = numero;
        this.razonSocial = razonSocial;
        this.cuit = cuit;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public long getCuit() {
        return cuit;
    }

    public void setCuit(long cuit) {
        this.cuit = cuit;
    }

    public void addFactura(Factura factura){
        this.facturas.add(factura);
        factura.setCliente(this);
    }

    @Override
    public String toString() {
        return "(Cliente): " +
                "\n¬ numero= " + numero +
                "\n¬ razonSocial= " + razonSocial +
                "\n¬ cuit= " + cuit;
    }
}
