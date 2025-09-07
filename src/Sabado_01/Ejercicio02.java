package Sabado_01;

import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        double n1,n2,n3,prom;
        Scanner intro = new Scanner(System.in);
        System.out.print("Ingrese nota 01: ");
        n1 = intro.nextDouble();
        System.out.println("Ingrese nota 02");
        n2 = intro.nextDouble();
        System.out.println("Ingrese nota 03");
        n3 = intro.nextDouble();
        prom = (n1+n2+n3*2)/4;
        System.out.println("PROMEDIO: " +prom );        
    }
}
