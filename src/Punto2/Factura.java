package Punto2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Factura {
    private String letra;
    private int numero;
    private double recargo;
    private String tipoPago;
    private double totalItems;
    private double totalFinal;
    private LocalDate fecha;
    private Cliente cliente;
    private List<DetalleFactura> detallesFactura = new ArrayList<>();

    public Factura() {
    }

    public Factura(String letra, int numero, LocalDate fecha, Cliente cliente) {
        this.letra = letra;
        this.numero = numero;
        this.fecha = fecha;
        this.cliente = cliente;
    }

    public double getRecargo() {
        return recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }

    public double getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(double totalItems) {
        this.totalItems = totalItems;
    }

    public double getTotalFinal() {
        return totalFinal;
    }

    public void setTotalFinal(double totalFinal) {
        this.totalFinal = totalFinal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public void addDetalleFactura(DetalleFactura detalle){
        this.detallesFactura.add(detalle);
        detalle.setFactura(this);
    }

    public void validarTipoPago(){
        Scanner sc = new Scanner(System.in);
        boolean validacion = false;
        while(!validacion) {
            System.out.println("Elija el Tipo de Pago: \nC (CONTADO)\nTD (TARJETA DE DEBITO)\nTC (TARJETA DE CREDITO)");
            String tipo = sc.nextLine().trim().toUpperCase();
            if (tipo.equals("C") || tipo.equals("TD") || tipo.equals("TC")) {
                this.setTipoPago(tipo);
                validacion=true;
            } else {
                System.out.println("\u26A0 Opción no válida.");
            }
        }
    }

    public void calcularMontoTotalItems(){
        double totalItems=0;
        for(DetalleFactura detalle : detallesFactura){
            totalItems+=detalle.getSubtotal();
        }
        this.setTotalItems(totalItems);
    }

    public void ingresarRecargo(){
        if(this.tipoPago.equals("TD")){
            this.recargo = this.totalItems * 0.05;
        } else if (this.tipoPago.equals("TC")) {
            this.recargo = this.totalItems * 0.10;
        }
    }

    public void calcularMontoTotalFinal(){
        this.totalFinal = this.recargo + this.totalItems;
    }

    @Override
    public String toString() {
        return "Factura: " +
                "\n_ fecha= " + fecha +
                "\n_ letra= " + letra +
                "\n_ numero= " + numero +
                "\n-----------------------------"+
                "\n_ CL " + cliente +
                "\n-----------------------------"+
                "\n_ DF " + detallesFactura +
                "\n-----------------------------"+
                "\n_ tipoPago= " + tipoPago +
                "\n_ totalItems= " + totalItems +
                "\n_ recargo= " + recargo +
                "\n_ totalFinal= " + totalFinal;
    }
}
