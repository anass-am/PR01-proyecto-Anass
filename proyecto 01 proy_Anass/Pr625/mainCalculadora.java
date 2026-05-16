package Pr625;

import java.util.Scanner;

/**
 * Main class that manages the menu system and interaction
 * with multiple Calculadora objects.
 */

public class mainCalculadora {

    /** Array that stores multiple calculator objects. */

    static Calculadora[] calc;

    /**
     * Entry point of the program.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        menu1(sc);
        sc.close();
    }

    /**
     * Main menu that allows creating calculators, modifying them
     * and selecting them to perform operations.
     *
     * @param sc Scanner used for user input
     */
    public static void menu1(Scanner sc) {

        int opcion;
        do {
            System.out.println("\n ---CALCULADORA DE ANASS ---");
            System.out.println(" 1.-Indique cuantas calculadoras va a crear ");
            System.out.println(" 2.-selecciona y rellene una calculadora en concreto");
            System.out.println(" 3.-operar con un calculadora en concreto");
            System.out.println(" 4.-salir");
            System.out.print("opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    // Create the array of calculators

                    System.out.print("cantidad de calculadoras: ");
                    int num = sc.nextInt();
                    calc = new Calculadora[num];
                    break;
                case 2:
                    // Fill a specific calculator

                    System.out.print("Seleccione posición (0-" + (calc.length - 1) + "): ");
                    int posicion = sc.nextInt();

                    System.out.print("Primer número: ");
                    double primerNumero = sc.nextDouble();

                    System.out.print("Segundo número: ");
                    double segundoNumero = sc.nextDouble();

                    calc[posicion] = new Calculadora(primerNumero, segundoNumero);
                    break;

                case 3:
                    // Operate with a calculator

                    System.out.print("Seleccione posición para operar (0-" + (calc.length - 1) + "): ");
                    int posicion2 = sc.nextInt();
                    menu2(sc, calc[posicion2]);
                    break;
                case 4:
                    System.out.println("saliendo .........");
                    break;

                default:
                    System.out.println("error, inténtalo de nuevo");
                    break;
            }
        } while (opcion != 4);
    }

    /**
     * Secondary menu used to perform mathematical operations on a specific
     * calculator.
     *
     * @param sc          Scanner used for user input
     * @param calculadora calculator object to perform operations on
     */

    public static void menu2(Scanner sc, Calculadora calculadora) {

        int opcion;
        do {
            System.out.println("1.-SUMAR");
            System.out.println("2.-RESTAR");
            System.out.println("3.-MULTIPLICAR");
            System.out.println("4.-DIVIDIR");
            System.out.println("5.-SALIR");
            System.out.print("opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    // Print addition result

                    System.out.println(calculadora.getResultadoSuma());
                    break;

                case 2:
                    // Print subtraction result

                    System.out.println(calculadora.getResultadoResta());
                    break;

                case 3:
                    // Print multiplication result

                    System.out.println(calculadora.getMultiplicacionResult());
                    break;

                case 4:
                    // Print division result

                    System.out.println(calculadora.getDivisionResult());
                    break;

                case 5:
                    System.out.println("saliendo....................");
                    break;

                default:
                    break;
            }
        } while (opcion != 5);
    }
}