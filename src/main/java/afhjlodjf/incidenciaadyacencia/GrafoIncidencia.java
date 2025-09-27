/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package afhjlodjf.incidenciaadyacencia;

/**
 *
 * @author Estudiantes
 */
import java.util.*;

public class GrafoIncidencia {

    private int n;

    private boolean directed;

    private boolean weighted;

    private String[] labels;

    private List<int[]> matriz; // columnas de aristas

    private List<String> aristas;

    public GrafoIncidencia(int n, String[] labels, boolean directed, boolean weighted) {

        this.n = n;

        this.directed = directed;

        this.weighted = weighted;

        this.labels = labels;

        this.matriz = new ArrayList<>();

        this.aristas = new ArrayList<>();

    }

    public void addEdge(int u, int v, double w) {

        int[] columna = new int[n];

        if (directed) {

            columna[u] = weighted ? (int)(-w) : -1;

            columna[v] = weighted ? (int)(w) : 1;

        } else {

            columna[u] = weighted ? (int)w : 1;

            columna[v] = weighted ? (int)w : 1;

        }

        matriz.add(columna);

        aristas.add("(" + labels[u] + "," + labels[v] + ")");

    }

    public void printMatrix() {

        System.out.print(" \t");

        for (int i = 0; i < matriz.size(); i++) System.out.print("e" + i + "\t");

        System.out.println();

        for (int i = 0; i < n; i++) {

            System.out.print(labels[i] + "\t");

            for (int[] col : matriz) {

                System.out.print(col[i] + "\t");

            }

            System.out.println();

        }

    }

}