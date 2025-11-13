package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_1 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int num, cuadrado;
        System.out.print("Ingresa un numero: ");
        num = entrada.nextInt();
        while(num >= 0){
            cuadrado = (int)Math.pow(num, 2);
            System.out.println("El cuadrado del numero es: "+cuadrado);
            System.out.print("Ingrese otro numero: ");
            num = entrada.nextInt();
        }
        
    }
    
}
