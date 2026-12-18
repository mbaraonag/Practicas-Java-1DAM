package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad1 {
    //Defino la función
    static void eco(int n){
        //Planteo el bucle for para que se repita n veces
        for(int i = 1; i <= n; i++){
            System.out.println("Eco...");
        }
    }
    public static void main(String[] args) {
        
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario un número
        System.out.println("Introduzca un número:");
        int n = sc.nextInt();
        
        //LLamo a la función
        eco(n);
        
        //Indico que pasa despues de llamar a la función
        System.out.println("--- Después de llamar a la función ---");
    }
}
