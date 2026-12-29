package TDA;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedPositionalList<E> implements PositionalList<E>{

    private static class Node<E> implements Position<E> {
        //El elemento almacenado en este nodo
        private E element;               // referencia al elemento almacenado en este nodo

        //Una referencia al nodo precedente en la lista
        private Node<E> prev;            // referencia al nodo anterior en la lista

        //Una referencia al nodo siguiente en la lista
        private Node<E> next;            // referencia al nodo siguiente en la lista

        //Crea un nodo con el elemento dado y el siguiente nodo.
        public Node(E e, Node<E> p, Node<E> n) {
            element = e;
            prev = p;
            next = n;
        }

        //Metodos públicos de acceso
        //Devuelve el elemento almacenado en el nodo.
        public E getElement() throws IllegalStateException {
            if (next == null)                         // convención para nodo defectuoso
                throw new IllegalStateException("Posición ya no válida");
            return element;
        }

        //Devuelve el nodo que precede a este (o null si no hay tal nodo).
        public Node<E> getPrev() {
            return prev;
        }

        //Devuelve el nodo que sigue a este (o null si no hay tal nodo).
        public Node<E> getNext() {
            return next;
        }

        //Metodos de actualización
        //Establece el elemento del nodo al nuevo elemento e.
        public void setElement(E e) {
            element = e;
        }

        // Establece la referencia anterior del nodo para que apunte al nodo n.

        public void setPrev(Node<E> p) {
            prev = p;
        }

        // Establece la referencia siguiente del nodo para que apunte al nodo n.

        public void setNext(Node<E> n) {
            next = n;
        }
    } //----------- fin de la clase anidada Node -----------

    // Variables de instancia de LinkedPositionalList
    //Nodo centinela al inicio de la lista
    private Node<E> header;                       // centinela de encabezado

    //Nodo centinela al final de la lista
    private Node<E> trailer;                      // centinela de final

    //Numero de elementos en la lista (sin contar los centinelas)
    private int size = 0;                         //número de elementos en la lista

    //Construye una nueva lista vacía.
    public LinkedPositionalList() {
        header = new Node<>(null, null, null);      // crea el encabezado
        trailer = new Node<>(null, header, null);   // el trailer es precedido por el encabezado
        header.setNext(trailer);                    // el encabezado es seguido por el trailer
    }

    // Utilidades privadas
    // Verifica que una posición pertenezca a la clase apropiada y no haya sido previamente eliminada.

    private Node<E> validate(Position<E> p) throws IllegalArgumentException {
        if (!(p instanceof Node)) throw new IllegalArgumentException("Posición inválida");
        Node<E> node = (Node<E>) p;     // cast seguro
        if (node.getNext() == null)     // convención para nodo defectuoso
            throw new IllegalArgumentException("p ya no está en la lista");
        return node;
    }

    //Devuelve el nodo dado como una posición, a menos que sea un centinela, en cuyo caso se devuelve null (para no exponer los centinelas al usuario).

    private Position<E> position(Node<E> node) {
        if (node == header || node == trailer)
            return null;   // no exponer al usuario a los centinelas
        return node;
    }

    //Metodos públicos de acceso
    public int size() { return size; }

    //Prueba si la lista está vacía.
    public boolean isEmpty() { return size == 0; }

    //Retorna la primera posición en la lista.
    public Position<E> first() {
        return position(header.getNext());
    }

    //Retorna la ultima posicion en la lista.
    public Position<E> last() {
        return position(trailer.getPrev());
    }

    // Devuelve la posición inmediatamente antes de la posicion p
    public Position<E> before(Position<E> p) throws IllegalArgumentException {
        Node<E> node = validate(p);
        return position(node.getPrev());
    }

    // Devuelve la posición inmediatamente después de la posicion p
    public Position<E> after(Position<E> p) throws IllegalArgumentException {
        Node<E> node = validate(p);
        return position(node.getNext());
    }

    // Métodos de actualización
    //Aniade un elemento a la lista enlazada entre los nodos dados. Los nodos dados preceden y siguen al nuevo nodo.

    private Position<E> addBetween(E e, Node<E> pred, Node<E> succ) {
        Node<E> newest = new Node<>(e, pred, succ);  // crear y enlazar un nuevo nodo
        pred.setNext(newest);
        succ.setPrev(newest);
        size++;
        return newest;
    }

    // Metodos publicos de actualización
    // Inserta un elemento al incio de la lista.
    public Position<E> addFirst(E e) {
        return addBetween(e, header, header.getNext());       //justo después del encabezado
    }

    //Inserta un elemento al final de la lista.
    public Position<E> addLast(E e) {
        return addBetween(e, trailer.getPrev(), trailer);     //justo antes del trailer
    }

    // Inserta un elemento inmediatamente antes de la posición dada.
    public Position<E> addBefore(Position<E> p, E e)
                                throws IllegalArgumentException {
        Node<E> node = validate(p);
        return addBetween(e, node.getPrev(), node);
    }

    // Inserta un elemento inmediatamente después de la posición dada.
    public Position<E> addAfter(Position<E> p, E e) throws IllegalArgumentException {
        Node<E> node = validate(p);
        return addBetween(e, node, node.getNext());
    }

    //Elimina el elemento en la posición dada.
    public E remove(Position<E> p) throws IllegalArgumentException {
        Node<E> node = validate(p);
        Node<E> pred = node.getPrev();
        Node<E> succ = node.getNext();
        pred.setNext(succ);
        succ.setPrev(pred);
        size--;
        E answer = node.getElement();
        node.setElement(null);           // ayuda al GC
        node.setNext(null);              // ayuda al GC
        node.setPrev(null);              // ayuda al GC
        return answer;
    }

    //Reemplaza el elemento en la posición dada.
    public E set(Position<E> p, E e) throws IllegalArgumentException {
        Node<E> node = validate(p);
        E answer = node.getElement();
        node.setElement(e);
        return answer;
    }

 // support for iterating either positions and elements
    //---------------- nested PositionIterator class ----------------
    /**
     * A (nonstatic) inner class. Note well that each instance
     * contains an implicit reference to the containing list,
     * allowing us to call the list's methods directly.
     */
    private class PositionIterator implements Iterator<Position<E>> {

      /** A Position of the containing list, initialized to the first position. */
      private Position<E> cursor = first();   // position of the next element to report
      /** A Position of the most recent element reported (if any). */
      private Position<E> recent = null;       // position of last reported element

      /**
       * Tests whether the iterator has a next object.
       * @return true if there are further objects, false otherwise
       */
      public boolean hasNext() { return (cursor != null);  }

      /**
       * Returns the next position in the iterator.
       *
       * @return next position
       * @throws NoSuchElementException if there are no further elements
       */
      public Position<E> next() throws NoSuchElementException {
        if (cursor == null) throw new NoSuchElementException("nothing left");
        recent = cursor;           // element at this position might later be removed
        cursor = after(cursor);
        return recent;
      }

      /**
       * Removes the element returned by most recent call to next.
       * @throws IllegalStateException if next has not yet been called
       * @throws IllegalStateException if remove was already called since recent next
       */
      public void remove() throws IllegalStateException {
        if (recent == null) throw new IllegalStateException("nothing to remove");
        LinkedPositionalList.this.remove(recent);         // remove from outer list
        recent = null;               // do not allow remove again until next is called
      }
    } //------------ end of nested PositionIterator class ------------

    //---------------- nested PositionIterable class ----------------
    private class PositionIterable implements Iterable<Position<E>> {
      public Iterator<Position<E>> iterator() { return new PositionIterator(); }
    } //------------ end of nested PositionIterable class ------------

    /**
     * Returns an iterable representation of the list's positions.
     * @return iterable representation of the list's positions
     */
    @Override
    public Iterable<Position<E>> positions() {
      return new PositionIterable();       // create a new instance of the inner class
    }

    //---------------- nested ElementIterator class ----------------
    /* This class adapts the iteration produced by positions() to return elements. */
    private class ElementIterator implements Iterator<E> {
      Iterator<Position<E>> posIterator = new PositionIterator();
      public boolean hasNext() { return posIterator.hasNext(); }
      public E next() { return posIterator.next().getElement(); } // return element!
      public void remove() { posIterator.remove(); }
    }

    /**
     * Returns an iterator of the elements stored in the list.
     * @return iterator of the list's elements
     */
    @Override
    public Iterator<E> iterator() { return new ElementIterator(); }

    // Debugging code
    /**
     * Produces a string representation of the contents of the list.
     * This exists for debugging purposes only.
     */
    public String toString() {
      StringBuilder sb = new StringBuilder("(");
      Node<E> walk = header.getNext();
      while (walk != trailer) {
        sb.append(walk.getElement());
        walk = walk.getNext();
        if (walk != trailer)
          sb.append(", ");
      }
      sb.append(")");
      return sb.toString();
    }
}
