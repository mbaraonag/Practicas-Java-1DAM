package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad5 {
    static boolean esVocal(char letra){
        //Inicio la variable boolean en false
        boolean vocal = false;
        //Miro si es una vocal
        if(letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'){
            //Si es una vocal lo guardo en la variable booleana
            vocal = true;
        }
        return vocal;
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario un carácter
        System.out.println("Introduzca una letra:");
        char letra = sc.next().charAt(0);  
        
        //Llamo y muestro por pantalla el resultado
        System.out.println("¿La letra es vocal? " + esVocal(letra));
    }
}