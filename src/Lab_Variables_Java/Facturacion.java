package Lab_Variables_Java;   // el paquete donde está mi clase

import java.util.Scanner;     // importo Scanner para leer datos del usuario

public class Facturacion {
    public static void main(String[] args) {

        // creo el objeto Scanner para poder pedir datos por consola
        Scanner sc = new Scanner(System.in);

        // -------------------------------
        // DECLARACIÓN DE VARIABLES
        // -------------------------------
        String producto;          // nombre del producto (texto)
        double precio;            // precio del producto (número con decimales)
        int cantidad;             // cantidad de productos (número entero)
        final double impuesto = 0.21;   // constante del impuesto (21%)
        double dinero;            // dinero que trae el cliente

        // -------------------------------
        // ENTRADA DE DATOS
        // -------------------------------
        System.out.println("Ingrese el nombre del producto:");
        producto = sc.nextLine();   // leo texto

        System.out.println("Ingrese el precio del producto:");
        precio = sc.nextDouble();   // leo número con decimales

        System.out.println("Ingrese la cantidad:");
        cantidad = sc.nextInt();    // leo número entero

        System.out.println("Ingrese el dinero del cliente:");
        dinero = sc.nextDouble();   // leo número con decimales

        // -------------------------------
        // LÓGICA DE NEGOCIO
        // -------------------------------
        double subtotal = precio * cantidad;          // calculo subtotal
        double total = subtotal + (subtotal * impuesto); // calculo total con impuesto

        // casting: convierto el total a entero para quitar decimales
        int totalRedondeado = (int) total;

        // validación: comparo si el dinero del cliente alcanza
        boolean aprobado = dinero >= total;

        // -------------------------------
        // SALIDA DE DATOS (TICKET)
        // -------------------------------
        System.out.println("----- TICKET -----");
        System.out.println("Producto: " + producto);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Impuesto: " + (subtotal * impuesto));
        System.out.println("Total: " + total);
        System.out.println("Total redondeado: " + totalRedondeado);
        System.out.println("Dinero del cliente: " + dinero);
        System.out.println("Compra aprobada?: " + aprobado);

        // cierro el scanner
        sc.close();
    }
}