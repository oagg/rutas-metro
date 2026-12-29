package TDA;

public class AdjacencyMapGraph<V,E> implements Graph<V,E> {

    private boolean isDirected;
    private PositionalList<Vertex<V>> vertices = new LinkedPositionalList<>();
    private PositionalList<Edge<E>> edges = new LinkedPositionalList<>();

    // Construye un grafo vacío, estableciendo si es dirigido o no dirigido
      public AdjacencyMapGraph(boolean directed) {
        isDirected = directed;
      }

      // Devuelve el número de vértices en el grafo
      public int numVertices() {
        return vertices.size();
      }

      // Devuelve los vértices del grafo como una colección iterable
      public Iterable<Vertex<V>> vertices() {
        return vertices;
      }

      // Devuelve el número de aristas en el grafo
      public int numEdges() {
        return edges.size();
      }

      // Devuelve las aristas del grafo como una colección iterable
      public Iterable<Edge<E>> edges() {
        return edges;
      }

      // Devuelve el número de aristas para las cuales el vértice v es el origen
      public int outDegree(Vertex<V> v) throws IllegalArgumentException {
        InnerVertex<V> vert = validate(v);
        return vert.getOutgoing().size();
      }

      // Devuelve una colección iterable de aristas para las cuales el vértice v es el origen
      public Iterable<Edge<E>> outgoingEdges(Vertex<V> v) throws IllegalArgumentException {
        InnerVertex<V> vert = validate(v);
        return vert.getOutgoing().values(); // las aristas son los valores en el mapa de adyacencia
      }

      // Devuelve el número de aristas para las cuales el vértice v es el destino
      public int inDegree(Vertex<V> v) throws IllegalArgumentException {
        InnerVertex<V> vert = validate(v);
        return vert.getIncoming().size();
      }

      // Devuelve una colección iterable de aristas para las cuales el vértice v es el destino
      public Iterable<Edge<E>> incomingEdges(Vertex<V> v) throws IllegalArgumentException {
        InnerVertex<V> vert = validate(v);
        return vert.getIncoming().values(); // las aristas son los valores en el mapa de adyacencia
      }

      // Devuelve la arista de u a v, o null si no son adyacentes
      public Edge<E> getEdge(Vertex<V> u, Vertex<V> v) throws IllegalArgumentException {
        InnerVertex<V> origin = validate(u);
        return origin.getOutgoing().get(v); // será null si no hay arista de u a v
      }

      // Devuelve los vértices de la arista e como un arreglo de longitud dos
      public Vertex<V>[] endVertices(Edge<E> e) throws IllegalArgumentException {
        InnerEdge<E> edge = validate(e);
        return edge.getEndpoints();
      }

      // Devuelve el vértice opuesto a v en la arista e
      public Vertex<V> opposite(Vertex<V> v, Edge<E> e) throws IllegalArgumentException {
        InnerEdge<E> edge = validate(e);
        Vertex<V>[] endpoints = edge.getEndpoints();
        if (endpoints[0] == v)
          return endpoints[1];
        else if (endpoints[1] == v)
          return endpoints[0];
        else
          throw new IllegalArgumentException("v no es incidente a esta arista");
      }

      // Inserta y devuelve un nuevo vértice con el elemento dado
      public Vertex<V> insertVertex(V element) {
        InnerVertex<V> v = new InnerVertex<>(element, isDirected);
        v.setPosition(vertices.addLast(v));
        return v;
      }

      // Inserta y devuelve una nueva arista entre los vértices u y v, almacenando el elemento dado
      public Edge<E> insertEdge(Vertex<V> u, Vertex<V> v, E element) throws IllegalArgumentException {
        if (getEdge(u,v) == null) {
          InnerEdge<E> e = new InnerEdge<>(u, v, element);
          e.setPosition(edges.addLast(e));
          InnerVertex<V> origin = validate(u);
          InnerVertex<V> dest = validate(v);
          origin.getOutgoing().put(v, e);
          dest.getIncoming().put(u, e);
          return e;
        } else
          throw new IllegalArgumentException("La arista de u a v ya existe");
      }

      // Elimina un vértice y todas sus aristas incidentes del grafo
      public void removeVertex(Vertex<V> v) throws IllegalArgumentException {
        InnerVertex<V> vert = validate(v);
        // remove all incident edges from the graph
        for (Edge<E> e : vert.getOutgoing().values())
          removeEdge(e);
        for (Edge<E> e : vert.getIncoming().values())
          removeEdge(e);
        // remove this vertex from the list of vertices
        vertices.remove(vert.getPosition());
        vert.setPosition(null);
      }

      // Elimina una arista del grafo
      public void removeEdge(Edge<E> e) throws IllegalArgumentException {
        InnerEdge<E> edge = validate(e);
        InnerVertex<V>[] verts = (InnerVertex<V>[]) edge.getEndpoints();
        verts[0].getOutgoing().remove(verts[1]);
        verts[1].getIncoming().remove(verts[0]);
        edges.remove(edge.getPosition());
        edge.setPosition(null); // invalida la arista
      }

      // Valida que un vértice sea parte del grafo
      private InnerVertex<V> validate(Vertex<V> v) {
        if (!(v instanceof InnerVertex)) throw new IllegalArgumentException("Vértice inválido");
        InnerVertex<V> vert = (InnerVertex<V>) v; // conversión segura
        if (!vert.validate(this)) throw new IllegalArgumentException("Vértice inválido");
        return vert;
      }

      // Valida que una arista sea parte del grafo
      private InnerEdge<E> validate(Edge<E> e) {
        if (!(e instanceof InnerEdge)) throw new IllegalArgumentException("Arista inválida");
        InnerEdge<E> edge = (InnerEdge<E>) e; // conversión segura
        if (!edge.validate(this)) throw new IllegalArgumentException("Arista inválida");
        return edge;
      }

    // Clase anidada para los vértices del grafo
      private class InnerVertex<T> implements Vertex<T> {
          private T element;
          private Position<Vertex<T>> pos;
          private Map<Vertex<T>, Edge<E>> outgoing, incoming;

          public InnerVertex(T elem, boolean graphIsDirected) {
              element = elem;
              outgoing = new ProbeHashMap<>();
              incoming = graphIsDirected ? new ProbeHashMap<>() : outgoing;
          }

          public boolean validate(Graph<T, E> graph) {
              return (AdjacencyMapGraph.this == graph && pos != null);
          }

          public T getElement() { return element; }
          public void setPosition(Position<Vertex<T>> p) { pos = p; }
          public Position<Vertex<T>> getPosition() { return pos; }
          public Map<Vertex<T>, Edge<E>> getOutgoing() { return outgoing; }
          public Map<Vertex<T>, Edge<E>> getIncoming() { return incoming; }
      }

      // Clase anidada para las aristas del grafo
      private class InnerEdge<U> implements Edge<U> {
          private U element;
          private Position<Edge<U>> pos;
          private Vertex<V>[] endpoints;

          @SuppressWarnings({"unchecked"})
          public InnerEdge(Vertex<V> u, Vertex<V> v, U elem) {
              element = elem;
              endpoints = (Vertex<V>[]) new Vertex[]{u, v};
          }

          public U getElement() { return element; }
          public Vertex<V>[] getEndpoints() { return endpoints; }
          public boolean validate(Graph<V, E> graph) {
              return AdjacencyMapGraph.this == graph && pos != null;
          }
          public void setPosition(Position<Edge<U>> p) { pos = p; }
          public Position<Edge<U>> getPosition() { return pos; }
      }

      public String toString() {
            StringBuilder sb = new StringBuilder();
//           sb.append("Edges:");
//           for (Edge<E> e : edges) {
//             Vertex<V>[] verts = endVertices(e);
//             sb.append(String.format(" (%s->%s, %s)", verts[0].getElement(), verts[1].getElement(), e.getElement()));
//           }
//           sb.append("\n");
            for (Vertex<V> v : vertices) {
              sb.append("Vertex " + v.getElement() + "\n");
              if (isDirected)
                sb.append(" [outgoing]");
              sb.append(" " + outDegree(v) + " adjacencies:");
              for (Edge<E> e: outgoingEdges(v))
                sb.append(String.format(" (%s, %s)", opposite(v,e).getElement(), e.getElement()));
              sb.append("\n");
              if (isDirected) {
                sb.append(" [incoming]");
                sb.append(" " + inDegree(v) + " adjacencies:");
                for (Edge<E> e: incomingEdges(v))
                  sb.append(String.format(" (%s, %s)", opposite(v,e).getElement(), e.getElement()));
                sb.append("\n");
              }
            }
            return sb.toString();
          }
}
