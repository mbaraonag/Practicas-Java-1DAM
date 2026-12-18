package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad8 {

    //Primera función, recibe dos números y devuelve el mayor
    static int maximo(int n1, int n2) {
        int mayor = 0;

        if (n1 >= n2) {
            mayor = n1;
        } else {
            mayor = n2;
        }

        return mayor;
    }

    //Segunda función sobrecargada, recibe tres números y devuelve el mayor
    static int maximo(int n1, int n2, int n3) {
        //Calculo primero el mayor entre n1 y n2 usando la primera función
        int mayorDeDos = maximo(n1, n2);

        //Comparo ese resultado con n3 usando otra vez la primera función
        int mayor = maximo(mayorDeDos, n3);

        return mayor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Pido los tres números para probar ambas funciones
        System.out.print("Introduce el primer número: ");
        int a = sc.nextInt();
        System.out.print("Introduce el segundo número: ");
        int b = sc.nextInt();
        System.out.print("Introduce el tercer número: ");
        int c = sc.nextInt();

        //Llamo a la primera función
        System.out.println("El mayor de los dos primeros es: " + maximo(a, b));

        //Llamo a la segunda función
        System.out.println("El mayor de los tres es: " + maximo(a, b, c));
    }
}