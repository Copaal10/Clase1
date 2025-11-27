package Lab_Java_Operadores_Logicos;   // nombre del paquete

import java.util.Scanner;              // importo Scanner para leer datos del usuario, es donde esta la clase es com la arpeta que organiuza el codigo

public class ValidadorPerfilUsuario {
    public static void main(String[] args) {
// linea 5 define la clase principal de el codigo, linea 6, este es el punto de entrada cuando ejecuta comienza aac
        // creo el objeto Scanner para leer desde consola
        Scanner sc = new Scanner(System.in);
// crear un objeto scanner llamado sc, este debe tener cierre para cerrar el ciclo le datos leidos dentro del codigo
        // -------------------------------
        // DECLARACIÓN DE VARIABLES
        // -------------------------------

        String nombreUsuario;       // declaracion de variable nombre del usuario (texto)
        int edad;                   // guarda la edad del usuario (número entero)
        double saldoCuenta;         // guarda el saldo en la cuenta (número con decimales)
        boolean esPremium;          // si el usuario es premium (true o false)

        // -------------------------------
        // ENTRADA DE DATOS
        // -------------------------------

        // pedir nombre, muestra el mensaje y lo guarda lo que el usuario escibe como nombre, scaneando la la variable sc
        System.out.println("Ingrese su nombre de usuario:");
        nombreUsuario = sc.nextLine();  // leo texto

        // pedir edad. pide la edad y la guarda como un  numero entero
        System.out.println("Ingrese su edad:");
        edad = sc.nextInt();            // leo número entero

        // pedir saldo, pide al salddo y lo guarda como numero decimal
        System.out.println("Ingrese su saldo en la cuenta:");
        saldoCuenta = sc.nextDouble();  // leo número con decimales

        // limpiar el buffer antes de leer booleano,  Limpia el buffer. Esto evita errores al leer después de usar nextInt() o nextDouble()
        sc.nextLine();  // evita errores al leer después de números

        // pedir si es premium, Pide si el usuario es premium y guarda true o false.
        System.out.println("¿Es usuario premium? (true/false):");
        esPremium = sc.nextBoolean();   // leo valor booleano

        // -------------------------------
        // LÓGICA DE VALIDACIÓN
        // -------------------------------

        // accesoExclusivo: edad >= 18 Y esPremium
        //El usuario tiene acceso exclusivo si es mayor de edad y es premium
        boolean accesoExclusivo = edad >= 18 && esPremium;

        // calificaPromocion: saldo > 1000 O edad < 25
        //Califica para promoción si tiene más de $1000 o es menor de 25 años
        boolean calificaPromocion = saldoCuenta > 1000 || edad < 25;

        // perfilIncompleto: saldo == 0 O nombre != "invitado"
        //  El perfil está incompleto si el saldo es 0 o el nombre no es "invitado"
        boolean perfilIncompleto = saldoCuenta == 0 || !nombreUsuario.equals("invitado");

        // perfilActivoTotal: NO perfilIncompleto Y (accesoExclusivo O calificaPromocion)
        // El perfil está activo si NO está incompleto y además tiene acceso exclusivo o promoción
        boolean perfilActivoTotal = !perfilIncompleto && (accesoExclusivo || calificaPromocion);

        // -------------------------------
        // SALIDA DE DATOS
        // -------------------------------

        System.out.println("\n----- VALIDACIÓN DE PERFIL -----");
        System.out.println("Nombre de usuario: " + nombreUsuario); // muestra el nombre que escbribio el usuario
        System.out.println("Edad: " + edad); // muestra la edad
        System.out.println("Saldo en cuenta: $" + saldoCuenta);  // muestra el saldo
        System.out.println("¿Es premium?: " + esPremium); // muestra si es premium
        System.out.println("Acceso exclusivo: " + accesoExclusivo); // muestra si tiene acceso exlusivo
        System.out.println("Califica para promoción: " + calificaPromocion); // muestra si clasifica para promocion
        System.out.println("Perfil incompleto: " + perfilIncompleto); // muestraa si el perfil esta incompleto
        System.out.println("Perfil activo total: " + perfilActivoTotal); // muestra si el perfil esta activo








        // cierro el scanner
        sc.close();
    }
}