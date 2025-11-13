package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_14 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int sueldo, suma = 0, contMay = 0;
        for(int i=0; i<10; i++){
            System.out.print((i+1)+". Ingrese sueldo: ");
            sueldo = entrada.nextInt();
            if(sueldo > 1000 ){
                contMay++;
            }
            suma += sueldo;
        }
        System.out.println("La suma total es: "+suma);
        System.out.println("saldo mayores a 1000 hay: "+contMay);
    }    
    
}
