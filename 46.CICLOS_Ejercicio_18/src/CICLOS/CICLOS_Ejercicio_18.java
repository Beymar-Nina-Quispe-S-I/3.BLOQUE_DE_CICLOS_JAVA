package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_18 {

    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);
       
       int facturaTotal = 0,
               codLitros,
               litros,
               litrosArticulo1 = 0,
               conteoMas600 = 0,
               opcrecio;
              
       float precioLitros = 0,
               importFactura;
       for(int i = 0; i<=5; i++){
           System.out.println("============================================");
           System.out.print("Ingrese codigo: ");
           codLitros = entrada.nextInt();
           
           System.out.print("Ingrese litros: ");
           litros = entrada.nextInt();
           
           System.out.print("OPCIONES DE PRECIO DE LITRO\n 1: $ 0.6/litro.\n 2: $ 3.8/litro. \n 3: $ 1.25/litro."
                   + "\n Ingresa opcion: ");
           opcrecio = entrada.nextInt();
           System.out.println("============================================");
           switch(opcrecio){
               case 1:
                   precioLitros = 0.6f;
                   break;
               case 2:
                   precioLitros = 3.8f;
                   break;
               case 3:
                   precioLitros = 1.25f;
                   break;  
           }
           importFactura = (float)litros * precioLitros;
           facturaTotal += importFactura;
           if(codLitros == 1){
               litrosArticulo1 += litros;
           }else if(importFactura > 600){
               conteoMas600++;
           }           
        System.out.println("RESULTADOS DEL CODIGO "+codLitros);
        System.out.println("La factura total es: "+facturaTotal);
        System.out.println("Los litros del Articulo 1 es: "+litrosArticulo1);
        System.out.println("Los articulos ams de $600 es: "+conteoMas600);
           
       }
       System.out.println("\n============================================");
        System.out.println("\n\nRESULTADOS FINAL");
        System.out.println("La factura total es: "+facturaTotal);
        System.out.println("Los litros del Articulo 1 es: "+litrosArticulo1);
        System.out.println("Los articulos ams de $600 es: "+conteoMas600);
        System.out.println("\n============================================");

    }
    
}
