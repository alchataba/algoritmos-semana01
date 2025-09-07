package Sabado_01;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        String nombre;
        double sueldo, phora, pbono, bono, paportacion, aportacion;
        int htrabajadas;
        Scanner intro = new Scanner(System.in);
        pbono = 0.20;
        paportacion = 0.13;
        
        System.out.print("Ingrese Nombre del Tarbajador: ");
        nombre = intro.nextLine();
        
        System.out.print("Ingrese pago x hora: S/. ");
        phora = intro.nextDouble();
        
        System.out.print("Ingrese horas trabajadas: ");
        htrabajadas = intro.nextInt();
        
        sueldo = (phora * htrabajadas);
        bono = sueldo * pbono;
        aportacion = sueldo * paportacion;
        sueldo = sueldo + bono - aportacion;
        
        System.out.println("");
        System.out.println("*-*-* Boleta de Pago *-*-*");
        System.out.println("Nombre: " + nombre);
        System.out.println("Pago x Hora: " + phora);
        System.out.println("Horas Trabajadas: " + htrabajadas);
        System.out.println("Sueldo Bruto: S/. " + (phora * htrabajadas));
        System.out.println("Bono: S/. " + bono);
        System.out.println("Apotaciones: S/. " + aportacion);
        System.out.println("Sueldo a cobrar: S/. " + sueldo);
    }
}
