package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_4 {

    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);
       int numero, contNum = 0;
       
        System.out.print("Ingrese un numero: ");
        numero = entrada.nextInt();
        while(numero >= 0){
            contNum += 1;
            
            System.out.print("Ingrese otro numero: ");
            numero = entrada.nextInt();
        }
        System.out.println("Se introdujo "+contNum+" numeros.");
    }
    
}
