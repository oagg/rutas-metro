package TDA;

import java.util.Iterator;

public interface PositionalList<E> extends Iterable<E>{

    //retorna el numero de elementos de la lista
    int size();

    //Prueba si la lista esta vacia
    boolean isEmpty();

    //Retorna la primera posicion en la lista
    Position<E> first();

    //Retorna la ultima Posicion en la lista
    Position<E> last();

    //Inserta un elemento al incio de la lista
    Position<E> addFirst(E e);

    //Inserta un elemento al final de la lista
    Position<E> addLast(E e);

    //Inserta un elemento inmediatamente antes de la Posicion dada
    Position<E> addBefore(Position<E> p, E e)
            throws IllegalArgumentException;

    //Inserta un elemento inmediatamente despues de la Posicion dada
    Position<E> addAfter(Position<E> p, E e)
            throws IllegalArgumentException;

    //Reemplaza el elemento guardado en la Position y retorna el elemento reemplazado
    E set(Position<E> p, E e) throws IllegalArgumentException;

    //Remueve el elemento guardado en la Posicion y lo retorna
    E remove(Position<E> p) throws IllegalArgumentException;

    //Retorna un iterador de elementos guardados en la lista
    Iterator<E> iterator();

    //Retorna las posiciones de la lista en una forma iterable desde la primer a la ultima
    Iterable<Position<E>> positions();
}
