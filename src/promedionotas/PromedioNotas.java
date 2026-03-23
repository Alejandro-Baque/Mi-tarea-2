/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package promedionotas;

/**
 *
 * @Byron Baque
 */
import java.util.Scanner;

public class PromedioNotas {
    
    // Función con parámetros y retorno
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese la primera nota: ");
        double n1 = sc.nextDouble();

        System.out.print("Ingrese la segunda nota: ");
        double n2 = sc.nextDouble();

        System.out.print("Ingrese la tercera nota: ");
        double n3 = sc.nextDouble();

        // Llamada a la función
        double resultado = calcularPromedio(n1, n2, n3);

        // Mostrar resultado
        System.out.println("El promedio es: " + resultado);
    }
}
