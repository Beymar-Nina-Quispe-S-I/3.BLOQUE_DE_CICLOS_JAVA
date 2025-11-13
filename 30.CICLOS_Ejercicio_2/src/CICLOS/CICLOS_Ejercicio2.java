package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio2 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero ;
        System.out.print("Ingrese numero: ");
        numero = entrada.nextInt();
        while(numero != 0){
            if(numero>0){
                System.out.println("El numero es positivo...");
            }else{
                System.out.println("El numero es negativo...");
            }
            System.out.print("Ingrese otro nuemro: ");
            numero = entrada.nextInt();     
        }
        
    }
    
}
