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

public class GrafoLista {

    private int n;

    private boolean directed;

    private boolean weighted;

    private String[] labels;

    private List<List<String>> lista;

    public GrafoLista(int n, String[] labels, boolean directed, boolean weighted) {

        this.n = n;

        this.directed = directed;

        this.weighted = weighted;

        this.labels = labels;

        this.lista = new ArrayList<>();

        for (int i = 0; i < n; i++) lista.add(new ArrayList<>());

    }

    public void addEdge(int u, int v, double w) {

        lista.get(u).add(weighted ? labels[v] + "(" + w + ")" : labels[v]);

        if (!directed) {

            lista.get(v).add(weighted ? labels[u] + "(" + w + ")" : labels[u]);

        }

    }

    public void printList() {

        for (int i = 0; i < n; i++) {

            System.out.println(labels[i] + " -> " + lista.get(i));

        }

    }

}


 