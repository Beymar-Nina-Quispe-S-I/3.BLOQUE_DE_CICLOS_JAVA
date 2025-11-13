package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_17 {

    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);
       int facturaTotal = 0,
               codigo,
               litros,
               litrosArticulo1 = 0,
               contMas600 = 0;
       float precioLitro,
               importFactura;
       for(int i=0; i<=5; i++){
           System.out.print("Ingrese codigo: ");
           codigo = entrada.nextInt();
           
           System.out.print("Ingrese litros: ");
           litros = entrada.nextInt();
           
           System.out.print("Ingrese precio del litro: ");
           precioLitro = entrada.nextInt();
           
           importFactura = (float)litros * precioLitro;
           facturaTotal += importFactura;
           
           if(codigo == 1){
               litrosArticulo1 += litros;
           }else if(importFactura > 600){
               contMas600++;
           }           
       }
        System.out.println("La factura total es: "+facturaTotal);
        System.out.println("Los litros del Articulo 1 es: "+litrosArticulo1);
        System.out.println("Los articulos ams de $600 es: "+contMas600);
    }
    
}
