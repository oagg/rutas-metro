package TDA;

public interface Position <E>{
    /*
     * Retorna el elemento guardado en esta posicion
     * @retorna el elemento guardado
     * @throws IllegalStateException si la posicion ya no es valida
     */

    E getElement() throws IllegalArgumentException;
}
