package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad2 {
    static void numerosComprendidos(int n1, int n2){
        //Planteo el bucle for para que recorra de n1 a n2
        for(int i = n1; n1 <= n2; n1++){
            //Muestro por pantalla el número actual
            System.out.println(n1);
        }
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido el número de filas
        System.out.println("Introduce el primer número:");
        int n1 = sc.nextInt();
        
        //Pido el número de filas
        System.out.println("Introduce el segundo número:");
        int n2 = sc.nextInt();
        
        numerosComprendidos(n1, n2);
    }
}
