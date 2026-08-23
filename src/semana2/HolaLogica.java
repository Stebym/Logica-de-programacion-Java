package semana2;

import java.util.Scanner;

/**
 * Primer programa de prueba para Lógica de Programación
 * Autor: Jimmy Stebym Rosero Barrera
 */
public class HolaLogica {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println(" Bienvenido al curso de Lógica de Programación   ");
        System.out.println(" ITM - Tecnología en Desarrollo de Software      ");
        System.out.println(" Entorno: Java 21 + Apache NetBeans 30           ");
        System.out.println("=================================================");
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nIngresa tu nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.println("¡Hola, " + nombre + "! Tu entorno de desarrollo está 100% listo.");
        scanner.close();
    }
}
