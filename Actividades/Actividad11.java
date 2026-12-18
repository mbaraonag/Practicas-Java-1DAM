package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad11 {
    //Función recursiva
    static int potencia(int base, int exponente){
        //Si el exponente es 0 el resultado sera 1
        if(exponente == 0){
            return 1;
        }
        return base * potencia(base, exponente -1);   
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario la base y el exponente
        System.out.println("Introduzca la base:");
        int base = sc.nextInt();
        System.out.println("Introduzca el exponente:");
        int exponente = sc.nextInt();
        
        //Llamo a la función para que devuelva el resultado por pantalla
        System.out.println("El resultado es: " + potencia(base, exponente));        
    }
}
