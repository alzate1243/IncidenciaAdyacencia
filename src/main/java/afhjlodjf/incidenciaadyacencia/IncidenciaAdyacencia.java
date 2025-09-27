/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package afhjlodjf.incidenciaadyacencia;

import java.util.Arrays;
import java.util.Scanner;
import java.util.*;

/**
 *
 * @author Estudiantes
 */
public class IncidenciaAdyacencia {




    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Seleccione tipo de grafo:");

        System.out.println("1. Matriz de adyacencia");

        System.out.println("2. Lista de adyacencia");

        System.out.println("3. Matriz de incidencia");

        System.out.println("4. Lista de incidencia");

        int opcion = sc.nextInt();

        System.out.print("Número de vértices: ");

        int n = sc.nextInt();

        sc.nextLine();

        System.out.println("Ingrese " + n + " etiquetas separadas por espacio:");

        String[] labels = sc.nextLine().split(" ");

        System.out.print("¿Es dirigido? (s/n): ");

        boolean directed = sc.nextLine().trim().equalsIgnoreCase("s");

        System.out.print("¿Es ponderado? (s/n): ");

        boolean weighted = sc.nextLine().trim().equalsIgnoreCase("s");

        System.out.print("Número de aristas: ");

        int m = sc.nextInt();

        sc.nextLine();

        if (opcion == 1) {

            GrafoAdyacencia g = new GrafoAdyacencia(n, labels, directed, weighted);

            for (int i = 0; i < m; i++) {

                System.out.print("Arista (u v [peso]): ");

                String[] parts = sc.nextLine().split(" ");

                int u = Arrays.asList(labels).indexOf(parts[0]);

                int v = Arrays.asList(labels).indexOf(parts[1]);

                double w = (weighted && parts.length > 2) ? Double.parseDouble(parts[2]) : 1;

                g.addEdge(u, v, w);

            }

            g.printMatrix();

        } else if (opcion == 2) {

            GrafoLista g = new GrafoLista(n, labels, directed, weighted);

            for (int i = 0; i < m; i++) {

                System.out.print("Arista (u v [peso]): ");

                String[] parts = sc.nextLine().split(" ");

                int u = Arrays.asList(labels).indexOf(parts[0]);

                int v = Arrays.asList(labels).indexOf(parts[1]);

                double w = (weighted && parts.length > 2) ? Double.parseDouble(parts[2]) : 1;

                g.addEdge(u, v, w);

            }

            g.printList();

        } else if (opcion == 3) {

            GrafoIncidencia g = new GrafoIncidencia(n, labels, directed, weighted);

            for (int i = 0; i < m; i++) {

                System.out.print("Arista (u v [peso]): ");

                String[] parts = sc.nextLine().split(" ");

                int u = Arrays.asList(labels).indexOf(parts[0]);

                int v = Arrays.asList(labels).indexOf(parts[1]);

                double w = (weighted && parts.length > 2) ? Double.parseDouble(parts[2]) : 1;

                g.addEdge(u, v, w);

            }

            g.printMatrix();

        } else if (opcion == 4) {

            GrafoListaIncidencia g = new GrafoListaIncidencia(n, labels, directed, weighted);

            for (int i = 0; i < m; i++) {

                System.out.print("Arista (u v [peso]): ");

                String[] parts = sc.nextLine().split(" ");

                int u = Arrays.asList(labels).indexOf(parts[0]);

                int v = Arrays.asList(labels).indexOf(parts[1]);

                double w = (weighted && parts.length > 2) ? Double.parseDouble(parts[2]) : 1;

                g.addEdge(u, v, w);

            }

            g.printList();

        } else {

            System.out.println("Opción inválida");

        }

        sc.close();

    }

}