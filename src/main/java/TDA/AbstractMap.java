package TDA;

import java.util.Iterator;
import java.util.Map.Entry;

public abstract class AbstractMap <K, V> implements Map<K,V>{
    public boolean isEmpty() {
        return size() == 0;
    }

    //------- Clase anidad MapEntry -------
    protected static class MapEntry<K, V> implements Entry<K,V>{
        private K k; //key
        private V v; //value
        public MapEntry(K key, V value){
            k = key;
            v = value;
        }
        //metodos publicos de la interface Entry
        public K getKey() {return k;}
        public V getValue() {return v;}
        //utilidades no expuestas como parte de la interface Entry
        protected void setKey(K key) {k = key;}
        public V setValue(V value) {
            V old = v;
            v = value;
            return old;
        }
    } //------- Fin de la clase anidada MapEntry -------

    //Soporte para el metodo publicp keySet...
    private class KeyIterator implements Iterator<K>{
        public Iterator<Entry<K,V>> entries = entrySet().iterator(); //reusa entrySet
        public boolean hasNext() {return entries.hasNext();}
        public K next() {return entries.next().getKey();}           //returna key!
        public void remove() {throw new UnsupportedOperationException();}
    }
    private class KeyIterable implements Iterable<K>{
        public Iterator<K> iterator() {
            return new KeyIterator();
        }
    }
    public Iterable<K> keySet() {
        return new KeyIterable();
    }

    //Soporte para metodos de valores publicos
    private class ValueIterator implements Iterator<V>{
        public Iterator<Entry<K,V>> entries = entrySet().iterator(); //reusa entrySet
        public boolean hasNext() {return entries.hasNext();}
        public V next() {return entries.next().getValue();}         //returna value!
        public void remove() {throw new UnsupportedOperationException();}
    }
    private class ValueIterable implements Iterable<V>{
        public Iterator<V> iterator(){
            return new ValueIterator();
        }
    }
    public Iterable<V> values() {
        return new ValueIterable();
    }
}
