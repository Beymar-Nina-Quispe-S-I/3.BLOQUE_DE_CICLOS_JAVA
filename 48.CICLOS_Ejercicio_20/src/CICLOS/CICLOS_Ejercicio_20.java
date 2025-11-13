package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_20 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero, sueldo, sueldoMay = 0;
        System.out.print("Ingrese un numero N: ");
        numero = entrada.nextInt();
        for(int i=0;i<numero;i++){
            System.out.print("Ingrese sueldo nro "+(i+1)+": ");
            sueldo = entrada.nextInt();
            if(sueldo > sueldoMay){
                sueldoMay = sueldo;
            }
        }
        System.out.println("El sueldo mayor es: "+sueldoMay);
        
    }
    
}
