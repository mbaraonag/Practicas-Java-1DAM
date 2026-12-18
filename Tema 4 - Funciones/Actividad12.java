package Actividades;

import static Actividades.Actividad11.potencia;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad12 {
    //Planteo la función recursiva
    static int cifras(int num){
        //Caso base: Si el número es menor de 10, significa que solo tiene una cifra
        if(num < 10){
            //Devuelvo 1
            return 1;
        }
        /*
        Caso recursivo: sumo 1 a la última cifra y vuelvo a llamar a la función dividiendo entre 10 para contar una cifra
        y pasar a la siguiente
        */
        return 1 + cifras(num / 10);
    }
     public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario el número
        System.out.println("Introduzca el número entero:");
        int num = sc.nextInt();
        
        //Llamo a la función para que devuelva el resultado por pantalla
        System.out.println("El número tiene: " + cifras(num) + " cifras");        
    }
}