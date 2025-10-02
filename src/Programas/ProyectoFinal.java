
package Programas;
import java.util.Scanner;


public class ProyectoFinal {
    public static void main(String[] args) {
        String nombre,dni;
        Double compra1,compra2,compra3,totalCompras,promedioCompras;
        
        Scanner lectura = new Scanner(System.in);
        
        System.out.print("Ingrese nombre: ");
        nombre = lectura.next();
        System.out.print("Ingrese N°DNI: ");
        dni = lectura.next();
        System.out.print("Ingrese las compras 1: ");
        compra1 = lectura.nextDouble();
        System.out.print("Ingrese las compras 2: ");
        compra2 = lectura.nextDouble();
        System.out.print("Ingrese las compras 3: ");
        compra3 = lectura.nextDouble();
        
        totalCompras = compra1 + compra2 + compra3;
        promedioCompras = totalCompras/3;
        
        System.out.print("Nombre y DNI del usuario: "+nombre);
        System.out.println(" "+dni);
        System.out.println("Total de compras es: " + totalCompras);
        System.out.println("el promedio de las compras es: " + promedioCompras);
    }
}
