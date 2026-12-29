package EstudiosIndependientes;

import java.util.HashSet;
import java.util.Set;

import TDA.AdjacencyMapGraph;
import TDA.Edge;
import TDA.Graph;
import TDA.Map;
import TDA.ProbeHashMap;
import TDA.Vertex;

public class EstudioIndependiente6 {

    public static void main(String[] args) {

         Graph<EI6Metro, String> grafoMetro = new AdjacencyMapGraph<>(true);

            EI6Metro a = new EI6Metro("Estacion A", "A001", 100);
            EI6Metro b = new EI6Metro("Estacion B", "B001", 120);
            EI6Metro c = new EI6Metro("Estacion C", "C001", 150);
            EI6Metro d = new EI6Metro("Estacion D", "D001", 130);
            EI6Metro e = new EI6Metro("Estacion E", "E001", 110);
            EI6Metro f = new EI6Metro("Estacion F", "F001", 140);

            Vertex<EI6Metro> va = grafoMetro.insertVertex(a);
            Vertex<EI6Metro> vb = grafoMetro.insertVertex(b);
            Vertex<EI6Metro> vc = grafoMetro.insertVertex(c);
            Vertex<EI6Metro> vd = grafoMetro.insertVertex(d);
            Vertex<EI6Metro> ve = grafoMetro.insertVertex(e);
            Vertex<EI6Metro> vf = grafoMetro.insertVertex(f);

            //Conectar estaciones
            grafoMetro.insertEdge(va, vb, "Ruta A-B");
            grafoMetro.insertEdge(va, vc, "Ruta A-C");
            grafoMetro.insertEdge(vb, vd, "Ruta B-D");
            grafoMetro.insertEdge(vc, ve, "Ruta C-E");
            grafoMetro.insertEdge(vd, vf, "Ruta D-F");

            EI6RutasDeMetro<EI6Metro, String> rutas = new EI6RutasDeMetro<>();

            //mapas y conjuntos para DFS y BFS
            Map<Vertex<EI6Metro>, Edge<String>> forestDFS = new ProbeHashMap<>();
            Set<Vertex<EI6Metro>> knownDFS = new HashSet<>();

            Map<Vertex<EI6Metro>, Edge<String>> forestBFS = new ProbeHashMap<>();
            Set<Vertex<EI6Metro>> knownBFS = new HashSet<>();


           //DFS
        System.out.println("DFS: Camino desde la Estacion A a la Estacion F");
        EI6RutasDeMetro.DFS(grafoMetro, va, knownDFS, forestDFS);
        rutas.ImprimirCamino(grafoMetro, va, vf, forestDFS);

            // BFS
        System.out.println("\nBFS: Camino desde la Estacion A a la Estacion F");
        EI6RutasDeMetro.BFS(grafoMetro, va, knownBFS, forestBFS);
        rutas.ImprimirCamino(grafoMetro, va, vf, forestBFS);
        }


}
