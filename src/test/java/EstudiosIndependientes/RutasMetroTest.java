package EstudiosIndependientes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import TDA.AdjacencyMapGraph;
import TDA.Edge;
import TDA.Graph;
import TDA.Map;
import TDA.ProbeHashMap;
import TDA.Vertex;

/** Comprobaciones ejecutables sin dependencias externas. */
public class RutasMetroTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        Graph<String, String> graph = new AdjacencyMapGraph<>(true);
        Vertex<String> a = graph.insertVertex("A");
        Vertex<String> b = graph.insertVertex("B");
        Vertex<String> c = graph.insertVertex("C");
        Vertex<String> d = graph.insertVertex("D");
        Vertex<String> f = graph.insertVertex("F");
        Vertex<String> isolated = graph.insertVertex("Aislada");
        graph.insertEdge(a, b, "A-B");
        graph.insertEdge(b, c, "B-C");
        graph.insertEdge(c, f, "C-F");
        graph.insertEdge(a, d, "A-D");
        graph.insertEdge(d, f, "D-F");
        graph.insertEdge(c, a, "C-A"); // Ciclo dirigido.

        Set<Vertex<String>> known = new HashSet<>();
        Map<Vertex<String>, Edge<String>> forest = new ProbeHashMap<>();
        EI6RutasDeMetro.BFS(graph, a, known, forest);
        List<String> route = new ArrayList<>();
        for (Edge<String> edge : EI6RutasDeMetro.ConstruirCamino(graph, a, f, forest)) {
            route.add(edge.getElement());
        }
        check(route.equals(List.of("A-D", "D-F")), "BFS debe elegir dos conexiones");
        check(known.size() == 5, "BFS debe visitar todos los nodos alcanzables");
        check(EI6RutasDeMetro.ConstruirCamino(graph, a, isolated, forest).isEmpty(),
                "Un destino inalcanzable no tiene camino");
        check(EI6RutasDeMetro.ConstruirCamino(graph, a, a, forest).isEmpty(),
                "El camino al mismo origen tiene cero conexiones");

        known = new HashSet<>();
        forest = new ProbeHashMap<>();
        EI6RutasDeMetro.DFS(graph, a, known, forest);
        check(known.size() == 5, "DFS debe terminar aun con ciclos");
        Vertex<String> walk = a;
        int steps = 0;
        for (Edge<String> edge : EI6RutasDeMetro.ConstruirCamino(graph, a, f, forest)) {
            check(graph.endVertices(edge)[0] == walk, "La ruta debe seguir el sentido de las aristas");
            walk = graph.opposite(walk, edge);
            steps++;
        }
        check(walk == f && steps > 0, "DFS debe alcanzar el destino");
        check(EI6RutasDeMetro.ConstruirCamino(graph, a, isolated, forest).isEmpty(),
                "DFS no debe inventar una ruta a un nodo aislado");
        known = new HashSet<>();
        forest = new ProbeHashMap<>();
        EI6RutasDeMetro.BFS(graph, f, known, forest);
        check(known.size() == 1, "Las conexiones no deben recorrerse en sentido inverso");
        check(EI6RutasDeMetro.ConstruirCamino(graph, f, a, forest).isEmpty(),
                "No hay ruta de regreso desde F");
        System.out.println("OK: BFS, DFS, ciclos, direcciones y destinos sin camino.");
    }
}
