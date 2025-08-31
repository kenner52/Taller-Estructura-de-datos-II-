package grafomatriz2;

import java.util.*;

public class newclass {
    private final Map<String, List<String>> listaAdyacencia;

    public newclass() {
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
        System.out.println(entry.getKey() + " -> " + entry.getValue());
    }
}

    }
