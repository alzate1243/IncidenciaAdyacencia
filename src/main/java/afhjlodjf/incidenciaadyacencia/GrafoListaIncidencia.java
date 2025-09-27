/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package afhjlodjf.incidenciaadyacencia;

import java.util.*;

/**
 *
 * @author Estudiantes
 */
public class GrafoListaIncidencia {
    private int n;
    private boolean directed;
    private boolean weighted;
    private String[] labels;
    private List<List<String>> lista;

    public GrafoListaIncidencia(int n, String[] labels, boolean directed, boolean weighted) {
        this.n = n;
        this.directed = directed;
        this.weighted = weighted;
        this.labels = labels;
        this.lista = new ArrayList<>();
        for (int i = 0; i < n; i++) lista.add(new ArrayList<>());
    }

    public void addEdge(int u, int v, double w) {
        String eid = "e" + (int)(Math.random() * 1000);
        if (directed) {
            lista.get(u).add(weighted ? eid + "(salida," + w + ")" : eid + "(salida)");
            lista.get(v).add(weighted ? eid + "(entrada," + w + ")" : eid + "(entrada)");
        } else {
            lista.get(u).add(weighted ? eid + "(inc," + w + ")" : eid + "(inc)");
            lista.get(v).add(weighted ? eid + "(inc," + w + ")" : eid + "(inc)");
        }
    }

    public void printList() {
        for (int i = 0; i < n; i++) {
            System.out.println(labels[i] + " -> " + lista.get(i));
        }
    }
}
