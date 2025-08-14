package Punto2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        String [][] articulos = {
                {"100","Azucar", "20", "U"} ,
                {"101","Leche" , "30" , "U"} ,
                {"102","Aceite", "50" , "U"} ,
                {"103","Sal", "45" , "U"} ,
                {"104","Fideos", "15" , "U"} ,
                {"105","Arroz", "28" , "U"} ,
                {"106","Galletas", "26" , "U"} ,
                {"107","Carne Molida", "220" , "Kg"} ,
                {"108","Shampoo", "42" , "U"} ,
                {"109","Queso Mantecoso", "178" , "Kg"} ,
                {"110","Jamon Cocido", "320" , "Kg"} ,
                {"111","Naranjas", "80" , "Kg"}
        };

        Factura factura = new Factura();
        Cliente cliente = new Cliente();
        ingresarDatosFactura(factura);
        ingresarDatosCliente(cliente);
        int cantidadArticulos = ingresarCantidadDeArticulos();
        System.out.println("--- Artículos a Facturar ---");
        for (int i=0;i<cantidadArticulos;i++) {
            factura.addDetalleFactura(ingresarArticulos(cantidadArticulos, articulos));
        }
        calcularTotalItems(factura);
        calcularRecargo(factura);
        calcularMontoFinal(factura);
        cliente.addFactura(factura);
        mostrarFactura(factura);
    }

    public static void ingresarDatosFactura(Factura factura){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el dia: ");
        int dia = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el mes (número): ");
        int mes = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el año: ");
        int anio = Integer.parseInt(sc.nextLine());
        factura.setFecha(LocalDate.of(anio, mes, dia));
        System.out.println("Ingrese la letra de la factura: ");
        factura.setLetra(sc.nextLine());
        System.out.println("Ingrese el número de la factura: ");
        factura.setNumero(Integer.parseInt(sc.nextLine()));
        factura.validarTipoPago();
    }

    public static void ingresarDatosCliente(Cliente cliente){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el número de cliente: ");
        cliente.setNumero(Integer.parseInt(sc.nextLine()));
        System.out.println("Ingrese la Razón Social del cliente: ");
        cliente.setRazonSocial(sc.nextLine());
        System.out.println("Ingrese el Cuit del cliente: ");
        cliente.setCuit(Long.parseLong(sc.nextLine()));
    }

    public static int ingresarCantidadDeArticulos(){
        while (true){
            System.out.println("Indique la cantidad de Artículos que desea facturar: ");
            int cantidad=Integer.parseInt(sc.nextLine());
            if(cantidad>0){
                return cantidad;
            }else {
                System.out.println("\u26A0 La cantidad debe ser mayor a cero.");
            }
        }
    }

    public static DetalleFactura ingresarArticulos(int cantidadArticulos, String [][] articulos){
            String [] articuloEncontrado = buscarArticulo(articulos);
            Articulo articulo = new Articulo(Integer.parseInt(articuloEncontrado[0]),articuloEncontrado[1],Double.parseDouble(articuloEncontrado[2]),articuloEncontrado[3]);
            DetalleFactura detalle = new DetalleFactura();
            System.out.println("Ingrese la cantidad de este articulo: ");
            detalle.setCantidad(Integer.parseInt(sc.nextLine()));
            articulo.addDetalleFactura(detalle);
            detalle.setSubtotal(detalle.getCantidad() * detalle.getArticulo().getPrecio());
        return detalle;
    }
    private static String [] buscarArticulo(String [][] articulos){
        while (true) {
            System.out.println("Ingrese el código del artículo: ");
            String codigo = sc.nextLine();
            for (int i = 0; i < articulos.length; i++) {
                if (articulos[i][0].equals(codigo)) {
                    String[] articuloEncontrado = articulos[i];
                    return articuloEncontrado;
                }
            }
            System.out.println("\u26A0 Código no encontrado: ");
        }
    }

    public static void calcularTotalItems(Factura factura){
        factura.calcularMontoTotalItems();
    }

    public static void calcularRecargo(Factura factura){
        factura.ingresarRecargo();
    }

    public static void calcularMontoFinal(Factura factura){
        factura.calcularMontoTotalFinal();
    }

    public static void mostrarFactura(Factura factura){
        System.out.println(factura);
    }

}
