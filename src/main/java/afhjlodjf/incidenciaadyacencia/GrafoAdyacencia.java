/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package afhjlodjf.incidenciaadyacencia;

/**
 *
 * @author Estudiantes
 */
public class GrafoAdyacencia {
 private int n;

    private boolean directed;

    private boolean weighted;

    private String[] labels;

    private double[][] matriz;

    public GrafoAdyacencia(int n, String[] labels, boolean directed, boolean weighted) {

        this.n = n;

        this.directed = directed;

        this.weighted = weighted;

        this.labels = labels;

        this.matriz = new double[n][n];

        // Inicializar matriz

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                matriz[i][j] = weighted ? Double.NaN : 0;

            }

        }

    }

    public void addEdge(int u, int v, double w) {

        matriz[u][v] = weighted ? w : 1;

        if (!directed) {

            matriz[v][u] = weighted ? w : 1;

        }

    }

    public void printMatrix() {

        System.out.print(" \t");

        for (String label : labels) System.out.print(label + "\t");

        System.out.println();

        for (int i = 0; i < n; i++) {

            System.out.print(labels[i] + "\t");

            for (int j = 0; j < n; j++) {

                if (weighted && Double.isNaN(matriz[i][j])) {

                    System.out.print("-\t");

                } else {

                    System.out.print((int)matriz[i][j] + "\t");

                }

            }

            System.out.println();

        }

    }

}

 