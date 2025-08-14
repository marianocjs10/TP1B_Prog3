package Punto1;

import java.util.Scanner;

public class CalculoFactura {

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
                {"107","Carne Molida", "220" ,"Kg"} ,
                {"108","Shampoo", "42" , "U"} ,
                {"109","Queso Mantecoso", "178" , "Kg"} ,
                {"110","Jamon Cocido", "320" , "Kg"} ,
                {"111","Naranjas", "80" , "Kg"}
        };

        Factura factura1  = new Factura();
        System.out.println("Ingrese la fecha de la factura: ");
        factura1.setFecha(sc.nextLine());
        System.out.println("Ingrese el número de la factura: ");
        factura1.setNroFactura(Long.parseLong(sc.nextLine()));
        System.out.println("Ingrese la razón social del cliente: ");
        factura1.setRazonSocial(sc.nextLine());
        System.out.println("Ingrese el cuit del cliente: ");
        factura1.setCuitCliente(Long.parseLong(sc.nextLine()));
        factura1.setTipoPago(validarTipoDePago());
        int cant = solicitarCantidadDeArticulos();
        factura1.asignarTamanioDeMatriz(cant);
        System.out.println("--- Artículos a Facturar ---");
        for(int i=0; i<cant;i++) {
            String[] articuloEncontrado = buscarArticulo(articulos);
            int indice = asignarArticulo(articuloEncontrado, factura1.getItemsFactura());
            asignarCantidadArticulos(indice, articuloEncontrado, factura1.getItemsFactura());
            calcularSubtotal(factura1.getItemsFactura(), articuloEncontrado);
        }
        calcularTotalItems(factura1);
        asignarRecargo(factura1);
        calcularMontoTotalFinal(factura1);
        mostrarInfo(factura1);
    }

    public static String validarTipoDePago(){
        while(true) {
            System.out.println("Seleccione el tipo de pago:\nC\nTC\nTD");
            String tipoDePago = sc.nextLine().trim().toUpperCase();
            if(tipoDePago.equals("C")||tipoDePago.equals("TC")||tipoDePago.equals("TD")) {
                return tipoDePago;
            }else{
                System.out.println("\u26A0 Ingrese un tipo de pago válido.");
            }
        }
    }
    public static int solicitarCantidadDeArticulos(){
        while(true){
            System.out.println("Ingrese la cantidad de artículos a facturar: ");
            int cantidad = Integer.parseInt(sc.nextLine());
            if(cantidad > 0){
                return cantidad;
            }else {
                System.out.println("\u26A0 La cantidad debe ser mayor a cero.");
            }
        }
    }
    public static String [] buscarArticulo(String [][] articulos){
        String [] encontrado = new String[4];
        while(true){
            System.out.println("Ingrese el código del artículo: ");
            String codigo = sc.nextLine();
            for(int i=0; i<articulos.length; i++){
                if(articulos[i][0].equals(codigo)){
                    encontrado [0]= articulos[i][0];
                    encontrado [1]= articulos[i][1];
                    encontrado [2]= articulos[i][2];
                    encontrado [3]= articulos[i][3];
                    return encontrado;
                }
            }
            System.out.println("\u26A0 El código ingresado es incorrecto.");
        }
    }
    public static int asignarArticulo(String [] articuloEncontrado, String [][] itemsFactura){
        for (int i=0;i< itemsFactura.length;i++){
            if(itemsFactura[i][0]==null){
                itemsFactura [i][0] = articuloEncontrado[0];
                itemsFactura [i][1] = articuloEncontrado[1];
                itemsFactura [i][2] = articuloEncontrado[2];
                return i;
            }
        }
        return -1;
    }
    public static void asignarCantidadArticulos(int indice, String [] articuloEncontrado, String [][] itemsFactura){
        String medida = articuloEncontrado[3];
        if(medida.equals("U")) {
            System.out.println("Ingrese la cantidad de artículos a facturar: ");
            itemsFactura[indice][3] =sc.nextLine();
        } else if (medida.equals("Kg")) {
            while(true) {
                System.out.println("Ingrese los Kilogramos del artículo a facturar con decimales (0.00): ");
                String cantidad = sc.nextLine();
                if (cantidad.contains(".")) {
                    itemsFactura[indice][3] = cantidad;
                    break;
                } else {
                    System.out.println("\u26A0 Ingrese una cantidad con decimales (0.00)");
                }
            }
        }
    }
    public static void calcularSubtotal(String[][]itemsFactura, String []articuloEncontrado){
        for(int i=0; i< itemsFactura.length;i++){
            if(itemsFactura[i][0].equals(articuloEncontrado[0])){
                itemsFactura[i][4] = String.valueOf(Double.parseDouble(itemsFactura[i][2]) * Double.parseDouble(itemsFactura[i][3]));
                break;
            }
        }
    }
    public static void calcularTotalItems(Factura factura1){
        String [][] itemsFactura = factura1.getItemsFactura();
        double totalItems = 0;
        for(int i=0;i<itemsFactura.length;i++){
            totalItems+= Double.parseDouble(itemsFactura[i][4]);
        }
        factura1.setMontoTotalItems(totalItems);
    }
    public static void asignarRecargo(Factura factura1){
        double totalItems = factura1.getMontoTotalItems();
        String tipoPago = factura1.getTipoPago();
        if(tipoPago.equals("TD")){
            factura1.setRecargo(totalItems * 0.05);
        } else if (tipoPago.equals("TC")) {
            factura1.setRecargo(totalItems * 0.10);
        }
    }
    public static void calcularMontoTotalFinal(Factura factura1){
        double totalItems = factura1.getMontoTotalItems();
        double recargo = factura1.getRecargo();
        factura1.setMontoFinal(totalItems+recargo);
    }

    public static void mostrarInfo(Factura factura1){
        String [][] items = factura1.getItemsFactura();
        System.out.println(factura1);
        for(int i=0;i<items.length;i++){
                System.out.print("Código: "+items[i][0]+", ");
                System.out.print("Denominación: "+items[i][1]+", ");
                System.out.print("Precio: "+items[i][2]+", ");
                System.out.print("Cantidad: "+items[i][3]+", ");
                System.out.print("Subtotal: "+items[i][4]);
            System.out.println();
        }
        System.out.println("Total Items: "+factura1.getMontoTotalItems());
        System.out.println("Recargo: "+factura1.getRecargo());
        System.out.println("Total Final: "+factura1.getMontoFinal());
    }
}