package grafomatriz2;

import java.util.*;

public class GrafoList {
    private final Map<String, List<String>> listaAdyacencia;

    public GrafoList() {
        listaAdyacencia = new HashMap<>();
    }

    public void agregarVertice(String vertice) {
        if (!listaAdyacencia.containsKey(vertice)) {
            listaAdyacencia.put(vertice, new ArrayList<>());
        }
    }

    public void agregarArista(String origen, String destino) {
        if (!listaAdyacencia.containsKey(origen)) {
            agregarVertice(origen);
        }
        if (!listaAdyacencia.containsKey(destino)) {
            agregarVertice(destino);
        }
        listaAdyacencia.get(origen).add(destino);
        listaAdyacencia.get(destino).add(origen);
    }

    public void mostrarGrafo() {
        for (Map.Entry<String, List<String>> entry : listaAdyacencia.entrySet()) {
            System.out.println(entry.getKey() + " -> " + String.join(", ", entry.getValue()));
        }
    }

   public static void main(String[] args) {
        newclass grafo = new newclass();
        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        System.out.println("Grafo con lista de adyacencia:");
        grafo.mostrarGrafo();
    }
}