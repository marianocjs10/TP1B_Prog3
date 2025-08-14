package Punto1;

public class Factura {
    private String fecha;
    private long nroFactura;
    private String razonSocial;
    private long cuitCliente;
    private String tipoPago;
    private double montoTotalItems;
    private double recargo;
    private double montoFinal;
    private String [][] itemsFactura;

    public Factura() {
    }

    public Factura(String fecha, long nroFactura, String razonSocial, long cuitCliente, String tipoPago) {
        this.fecha = fecha;
        this.nroFactura = nroFactura;
        this.razonSocial = razonSocial;
        this.cuitCliente = cuitCliente;
        this.tipoPago = tipoPago;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public long getNroFactura() {
        return nroFactura;
    }

    public void setNroFactura(long nroFactura) {
        this.nroFactura = nroFactura;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public long getCuitCliente() {
        return cuitCliente;
    }

    public void setCuitCliente(long cuitCliente) {
        this.cuitCliente = cuitCliente;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public double getMontoTotalItems() {
        return montoTotalItems;
    }

    public void setMontoTotalItems(double montoTotalItems) {
        this.montoTotalItems = montoTotalItems;
    }

    public double getRecargo() {
        return recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }

    public double getMontoFinal() {
        return montoFinal;
    }

    public void setMontoFinal(double montoFinal) {
        this.montoFinal = montoFinal;
    }

    public String[][] getItemsFactura() {
        return itemsFactura;
    }

    public void setItemsFactura(String[][] itemsFactura) {
        this.itemsFactura = itemsFactura;
    }

    public void asignarTamanioDeMatriz(int cantidadArticulos){
        this.itemsFactura = new String[cantidadArticulos][5];
    }

    @Override
    public String toString() {
        return "Factura:\n" +
                "> Razon Social: " + razonSocial + '\n' +
                "> Cuit del Cliente: " + cuitCliente +'\n' +
                "> Fecha: " + fecha + '\n' +
                "> Número de Punto1.Factura: " + nroFactura +'\n' +
                "> Tipo de Pago: " + tipoPago;
    }
}
