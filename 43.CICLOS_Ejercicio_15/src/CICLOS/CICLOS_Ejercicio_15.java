package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_15 {

    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);
       int promAltura = 0,
               edades,
               sumEdad = 0,
               sumEsta =0,
               contMay18 = 0,
               contMay175 = 0,
               promEdad = 0;
       float alturas;
       
       for(int i=0; i<5; i++){
           System.out.print((i+1)+". Ingrese su edad: ");
           edades = entrada.nextInt();         
           System.out.print((i+1)+". Ingrese su altura: ");
           alturas = entrada.nextFloat();   
           sumEdad += edades;
           sumEsta += alturas;
           if(edades > 18){
               contMay18++;
           }
           if(alturas > 1.75){
               contMay175++;
           }
       }
        promEdad = sumEdad / 5;
        promAltura = sumEsta / 5;
        System.out.println("El promedio de edad es: "+promEdad);
        System.out.println("El promedio de altura es: "+promAltura);
        System.out.println("El conteo de mayor a 18 años es: "+contMay18+" alumnos");
        System.out.println("El conteo  de mayor estatura(175) es: "+contMay175+" alumnos");
                
    }
    
}
