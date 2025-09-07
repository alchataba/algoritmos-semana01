package Sabado_01;

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        String nombre;
        double sueldo, phora;
        int htrabajadas;
        Scanner intro = new Scanner(System.in);
        
        System.out.print("Ingrese Nombre del Tarbajador: ");
        nombre = intro.nextLine();
        
        System.out.print("Ingrese pago x hora: S/. ");
        phora = intro.nextDouble();
        
        System.out.print("Ingrese horas trabajadas: ");
        htrabajadas = intro.nextInt();
        
        sueldo = phora * htrabajadas;
        System.out.println("");
        System.out.println("*-*-* Boleta de Pago *-*-*");
        System.out.println("Nombre: " + nombre);
        System.out.println("Pago x Hora: " + phora);
        System.out.println("Horas Trabajadas: " + htrabajadas);
        System.out.println("Sueldo: S/. " + sueldo);
    }
}
