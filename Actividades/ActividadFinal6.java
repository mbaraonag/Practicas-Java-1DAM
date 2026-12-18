package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ActividadFinal6 {
    //Reutilozo la función esPrimo que vimos en clase para comprobar si cada divisor es primo
    static boolean esPrimo(int num) {
        boolean primo = true;
        int i = 2;

        if (num < 2) {
            primo = false;
        }

        while (i <= (int) Math.sqrt(num) && primo == true) {
            if (num % i == 0) {
                primo = false;
            }
            i++;
        }

        return primo;
    }
    //Función que muestra por consola todos los divisores primos de num
    static void divisoresPrimos(int num) {
        //Recorro con un bucle for desde el 2 hasta el propio número
        for (int i = 2; i <= num; i++) {
            //Comprobo que i divida exactamente a num y que i sea primo
            if (num % i == 0 && esPrimo(i)) {
                System.out.println(i + " es un divisor primo de " + num);
            }
        }
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario el número que desea ver todos sus divisores primos
        System.out.println("Introduce un número:");
        int num = sc.nextInt();
        
        //Llamo a la función
        divisoresPrimos(num);
    }
}