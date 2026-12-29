package TDA;

import java.util.ArrayList;
import java.util.Map.Entry;

//----------- LINEAR PROBING -------------
public class ProbeHashMap<K,V> extends AbstractHashMap<K,V> {
    private MapEntry<K,V>[] table;      //un array arreglado de entradas(todas al inicio null)
    private MapEntry<K,V> DEFUNCT = new MapEntry<>(null, null); //sentinel

    public ProbeHashMap() {
        super();
    }

    public ProbeHashMap(int cap) {
        super(cap);
    }

    public ProbeHashMap(int cap, int p) {
        super(cap, p);
    }

     @Override
     @SuppressWarnings({"unchecked"})
    //Crea una tabla vacia teniendi longitud igual a la capicdad actual
    protected void createTable() {
        table = (MapEntry<K,V>[]) new MapEntry[capacity];   //Cast seguro
    }

    //Retorna true si la locacion esta vacia o la sentinel "defunct"
    private boolean isAvailable(int j) {
        return(table[j] == null || table[j] == DEFUNCT);
    }

    //Retorna el indice con llave k, o -(a+1) tal que k pueda ser aniadida al indice a
    private int findSlot(int h, K k) {
        int avail = -1;                                         //No slot disponible(por lo tanto lejos)
        int j = h;                                              //indice mientras se escanea la tabla
        do {
            if(isAvailable(j)) {                                //puede ser vacio o defunct
                if(avail == -1) avail = j;                      //es el primer slot disponible!
                if(table[j] == null) break;                     //si esta vacio, la busqueda falla de inmediato
            } else if(table[j].getKey().equals(k))
                return j;                                       //Match exitoso
            j = (j + 1) % capacity;                             //Sigue viendo (cyclically)
        } while(j != h);                                        //Para si retornamos al incio
        return -(avail + 1);                                    //La busqueda fallo
    }

    //Retorna valor asociado con la llave k en bucket con valor hash h, o sino null
    protected V bucketGet(int h, K k) {
        int j = findSlot(h, k);
        if(j < 0)
            return null;                                        //No match encontrado
        return table[j].getValue();
    }

    //Asocia llave k con un valor v en el bucket con hash value h; retorna valor viejo
    protected V bucketPut(int h, K k, V v) {
        int j = findSlot(h, k);
        if (j >= 0)  // This key has an existing entry
            return table[j].setValue(v);
        table[-(j + 1)] = new MapEntry<>(k, v);  // Convert -(a+1) back to index
        n++;
        return null;
    }

    //Remueve la entrada teniendo la llave k del bucket con un valor hash h (si hay alguno)
    protected V bucketRemove(int h, K k) {
        int j = findSlot(h, k);
        if( j < 0)
            return null;                                        //Nada que remover
        V answer = table[j].getValue();
        table[j] = DEFUNCT;                                     //Marka este slot como desactivado
        n--;
        return answer;
    }

    //Retorna una coleccion iterable de todas las entradas clave valor del mapa
    public Iterable<Entry<K,V>> entrySet(){
        ArrayList<Entry<K,V>> buffer = new ArrayList<>();
        for(int h = 0; h < capacity; h++) {
            if(!isAvailable(h)) buffer.add(table[h]);
        }
        return buffer;
    }
}
