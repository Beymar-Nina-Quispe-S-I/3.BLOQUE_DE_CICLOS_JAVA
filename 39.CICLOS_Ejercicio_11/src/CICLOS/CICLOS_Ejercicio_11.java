package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_11 {
    
    public static void main(String[] args) {
     Scanner entrada = new Scanner(System.in);
     int producto = 1;
     for(int i = 1; i <= 20;i+=2){
         producto *= i;  
     }
     System.out.println("El producto es: "+producto);
    }
    
}
