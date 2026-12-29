package TDA;

import java.util.ArrayList;
import java.util.Map.Entry;
import java.util.Random;

public abstract class AbstractHashMap<K,V> extends AbstractMap<K, V> {
    protected int n = 0;            //numero de entradas en el diccionario
    protected int capacity;         //tamanio de la tabla
    private int prime;              //factor principal
    private long scale, shift;      //los factores de cambio y escalada

    public AbstractHashMap(int cap, int p) {
        prime = p;
        capacity = cap;
        Random rand = new Random();
        scale = rand.nextInt(prime - 1) + 1;
        shift = rand.nextInt(prime);
        createTable();
    }

    public AbstractHashMap(int cap) {
        this(cap, 109345121);       //default principal
    }

    public AbstractHashMap() {
        this(17);                   //capacidad default
    }

    //Metodos publicos
    public int size() {
        return n;
    }

    public V get(K key) {
        return bucketGet(hashValue(key), key);
    }

    public V remove(K key) {
        return bucketRemove(hashValue(key), key);
    }

    public V put(K key, V value) {
        V answer = bucketPut(hashValue(key), key, value);
        if(n > capacity / 2)                //mantiene el factor de carga <= 5
            resize(2 * capacity - 1);       //(o encuentra un principal cercano)
        return answer;
    }

    //Utilidades privadas
    private int hashValue(K key) {
        return (int) ((Math.abs(key.hashCode() * scale + shift) % prime) % capacity);
    }

    private void resize(int newCap) {
        ArrayList<Entry<K,V>> buffer = new ArrayList<>(n);
        for(Entry<K,V> e : entrySet())
            buffer.add(e);
        capacity = newCap;
        createTable();                          //Basado en la capacidad de actualizacion
        n = 0;                                  //Va a ser recomputado mientras las entradas se reinsertan
        for(Entry<K,V> e : buffer)
            put(e.getKey(), e.getValue());
    }

    //metodos protegidos abstractos para ser implementados en la subclase
    protected abstract void createTable();
    protected abstract V bucketGet(int h, K k);
    protected abstract V bucketPut(int h, K k, V v);
    protected abstract V bucketRemove(int h, K key);
}
