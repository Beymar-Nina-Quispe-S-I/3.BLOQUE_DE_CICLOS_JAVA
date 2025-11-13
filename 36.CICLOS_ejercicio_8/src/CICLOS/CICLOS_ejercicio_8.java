package CICLOS;

import java.util.Scanner;

public class CICLOS_ejercicio_8 {

    public static void main(String[] args) {
      Scanner entrada = new Scanner(System.in);
      int num;
        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();
        for(int i = 1; i <= num; i++){
            System.out.println("Numero "+i);
        }
   
    }
    
}
