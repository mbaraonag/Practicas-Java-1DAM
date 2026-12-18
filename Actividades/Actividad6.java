package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad6 {
    //Funcion que devuelve si el numero es primo
    static boolean esPrimo(int num){
        //Inicio el contador en 2 para comprobar los divisores
        int i = 2;
        //Inicio la variable booleana para guardar si es primo o no
        boolean primo = true;
        
        //Si el num es menor que dos guardo que no es primo
        if(num < 2){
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
    //Funcion que devuelve la cantidad de divisores primos 
    static int numDivisoresPrimos(int num){
        //Inicio el contador de divisores
        int contador = 0;

        //Recorro desde el 2 (ya que el 1 no es primo) hasta el propio número introducido
        for (int i = 2; i <= num; i++) {
            //Compruebo que i divida exactamente a num y que i sea primo
            if (num % i == 0 && esPrimo(i)) {
                //Sumo uno al contador para los divisores primos
                contador++;
            }
        }
        return contador;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número entero: ");
        int numero = sc.nextInt();

        System.out.println("Divisores primos de " + numero + ": " + numDivisoresPrimos(numero));

        sc.close();
    }
}