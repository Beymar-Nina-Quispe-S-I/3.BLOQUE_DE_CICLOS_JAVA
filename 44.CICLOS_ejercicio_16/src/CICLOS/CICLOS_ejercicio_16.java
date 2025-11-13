package CICLOS;

import java.util.Scanner;

public class CICLOS_ejercicio_16 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero, cont = 0 ; 
        System.out.print("Ingrese un numero: ");
        numero = entrada.nextInt();
        if(numero >= 0 && numero <= 10){
            for(int i=1; i<=10; i++){
                cont = numero * i;
                System.out.println((i)+" x "+numero+" = "+cont);
            }
        }else{
            System.out.println("La tabla no existe.");
        }
    }
    
}
