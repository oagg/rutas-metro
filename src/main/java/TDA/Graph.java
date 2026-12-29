package TDA;

public interface Graph<V,E> {

    // Devuelve el numero de vertices del grafo
    int numVertices();

    // Devuelve el número de aristas del grafo
    int numEdges();

    // Devuelve los vertices del grafo como una colección iterable
    Iterable<Vertex<V>> vertices();

    // Devuelve las aristas del grafo como una colección iterable
    Iterable<Edge<E>> edges();

    // Devuelve el número de aristas que salen del vértice v.
    int outDegree(Vertex<V> v) throws IllegalArgumentException;

    //Devuelve el numero de aristas para las cuales el vertice v es el destino.
    int inDegree(Vertex<V> v) throws IllegalArgumentException;

    //Devuelve una colección iterable de aristas para las cuales el vertice v es el origen.
    Iterable<Edge<E>> outgoingEdges(Vertex<V> v) throws IllegalArgumentException;

    //Devuelve una colección iterable de aristas para las cuales el vertice v es el destino.
    Iterable<Edge<E>> incomingEdges(Vertex<V> v) throws IllegalArgumentException;

    //Devuelve la arista de u a v, o null si no son adyacentes.
    Edge<E> getEdge(Vertex<V> u, Vertex<V> v) throws IllegalArgumentException;

    //Devuelve los vértices de la arista e como un array de longitud dos.
    Vertex<V>[] endVertices(Edge<E> e) throws IllegalArgumentException;

    //Devuelve el vértice opuesto a v en la arista e. */
    Vertex<V> opposite(Vertex<V> v, Edge<E> e) throws IllegalArgumentException;

    //Inserta y devuelve un nuevo vértice con el elemento dado.
    Vertex<V> insertVertex(V element);

    //Inserta y devuelve una nueva arista entre los vértices u y v, almacenando el elemento dado.
    Edge<E> insertEdge(Vertex<V> u, Vertex<V> v, E element) throws IllegalArgumentException;

    //Elimina un vértice y todas sus aristas incidentes del grafo
    void removeVertex(Vertex<V> v) throws IllegalArgumentException;

    //Elimina una arista del grafo.
    void removeEdge(Edge<E> e) throws IllegalArgumentException;

}
