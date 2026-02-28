package proyectometodos;

import java.util.Scanner;
import java.util.Random;

public class MenuPrincipal {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        Scanner sc = new Scanner(System.in);
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
            case 1:
                calculadora();
                break;
            case 2:
                validarContrasena();
                break;
            case 3:
                numeroPrimo();
                break;
            case 4:
                sumaNumerosPares();
                break;
            case 5:
                conversionTemperatura();
                break;
            case 6:
                contadorVocales();
                break;
            case 7:
                factorial();
                break;
            case 8:
                juegoAdivinanza();
                break;
            case 9:
                pasoPorReferencia();
                break;
            case 10:
                tablaMultiplicar(sc);
                break;
             case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }
	public static void mostrarMenu() {
        System.out.println("MENÚ PRINCIPAL");
        System.out.println("1. Calculadora básica");
        System.out.println("2. Validación de contraseña");
        System.out.println("3. Número primo");
        System.out.println("4. Suma de números pares");
        System.out.println("5. Conversión de temperatura");
        System.out.println("6. Contador de vocales");
        System.out.println("7. Factorial");
        System.out.println("8. Juego de adivinanza");
        System.out.println("9. Paso por referencia");
        System.out.println("10. Tabla de multiplicar");
        System.out.println("0. Salir");
        System.out.println("Escoge una de las opciones Usuario");
    }
    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
            }
        }
    }
    public static void calculadora() {

        double num1;
        double num2;

        try {
            System.out.print("Ingrese el primer nnmero: ");
            num1 = Double.parseDouble(scanner.nextLine());

            System.out.print("Ingrese el segundo número: ");
            num2 = Double.parseDouble(scanner.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
            return;
        }

        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");

        int opcion = leerEntero("Seleccione operación: ");

        if (opcion == 1) {
            System.out.println("Resultado: " + (num1 + num2));
        } else if (opcion == 2) {
            System.out.println("Resultado: " + (num1 - num2));
        } else if (opcion == 3) {
            System.out.println("Resultado: " + (num1 * num2));
        } else if (opcion == 4) {
            if (num2 == 0) {
                System.out.println("No se puede dividir entre cero.");
            } else {
                System.out.println("Resultado: " + (num1 / num2));
            }
        } else {
            System.out.println("Opción invalida.");
        }
    }
    public static void validarContrasena() {

        String clave;

        do {
            System.out.print("Ingrese la contraseña: ");
            clave = scanner.nextLine();

            if (!clave.equals("Osorio")) {
                System.out.println("Contraseña incorrecta.");
            }

        } while (!clave.equals("Osorio"));

        System.out.println("Bienvenido Jose");
    }
    public static boolean esPrimo(int numero) {

        if (numero <= 1) {
            return false;
        }

        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }
    public static void numeroPrimo() {

        int numero = leerEntero("Ingrese un nnmero: ");

        if (esPrimo(numero)) {
            System.out.println("El número es primo.");
        } else {
            System.out.println("El número NO es primo.");
        }
    }
    public static void sumaNumerosPares() {

        int numero;
        int suma = 0;

        numero = leerEntero("Ingrese un número (0 para salir): ");

        while (numero != 0) {

            if (numero % 2 == 0) {
                suma = suma + numero;
            }

            numero = leerEntero("Ingrese otro número (0 para salir): ");
        }

        System.out.println("La suma de los números pares es: " + suma);
    } 
    public static void conversionTemperatura() {

        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");

        int opcion = leerEntero("Seleccione una opción: ");

        double temperatura;

        try {
            System.out.print("Ingrese la temperatura: ");
            temperatura = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un número válido.");
            return;
        }

        if (opcion == 1) {

            double resultado = (temperatura * 9/5) + 32;
            System.out.println("Resultado: " + resultado);

        } else if (opcion == 2) {

            double resultado = (temperatura - 32) * 5/9;
            System.out.println("Resultado: " + resultado);

        } else {
            System.out.println("Opción inválida.");
        }
    }
    public static int contarVocales(String texto) {

        int contador = 0;

        texto = texto.toLowerCase();

        for (int i = 0; i < texto.length(); i++) {

            char letra = texto.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                contador++;
            }
        }

        return contador;
    }
    public static void contadorVocales() {

        System.out.print("Ingrese un texto: ");
        String texto = scanner.nextLine();

        int cantidad = contarVocales(texto);

        System.out.println("Cantidad de vocales: " + cantidad);
    }
    public static long calcularFactorial(int numero) {

        long resultado = 1;

        for (int i = 1; i <= numero; i++) {
            resultado = resultado * i;
        }

        return resultado;
    }
    public static void factorial() {

        int numero = leerEntero("Ingrese un número: ");

        if (numero < 0) {
            System.out.println("No se puede calcular factorial de un número negativo.");
            return;
        }

        long resultado = calcularFactorial(numero);

        System.out.println("El factorial es: " + resultado);
    }
    public static void juegoAdivinanza() {

        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;

        int intento;

        do {
            intento = leerEntero("Adivine el número (1-100): ");

            if (intento < numeroSecreto) {
                System.out.println("El número es mayor.");
            } else if (intento > numeroSecreto) {
                System.out.println("El número es menor.");
            }

        } while (intento != numeroSecreto);

        System.out.println("¡Correcto! Adivinaste el número.");
    }
    static class Numero {
        int valor;

        Numero(int valor) {
            this.valor = valor;
        }
    }
    public static void intercambiar(Numero a, Numero b) {

        int temp = a.valor;
        a.valor = b.valor;
        b.valor = temp;
    }
    public static void pasoPorReferencia() {

        Numero num1 = new Numero(5);
        Numero num2 = new Numero(10);

        System.out.println("Antes del intercambio:");
        System.out.println("num1 = " + num1.valor);
        System.out.println("num2 = " + num2.valor);

        intercambiar(num1, num2);

        System.out.println("Después del intercambio:");
        System.out.println("num1 = " + num1.valor);
        System.out.println("num2 = " + num2.valor);
    }
    public static void tablaMultiplicar(Scanner sc) {

        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();

        System.out.println("Tabla del " + numero + ":");

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }
    }
