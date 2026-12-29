package EstudiosIndependientes;

public class EI6Metro {

    private String nombre;
    private String codigo;
    private int capacidad;

    EI6Metro(String nombre, String codigo, int capacidad){
        this.nombre = nombre;
        this.codigo = codigo;
        this.capacidad = capacidad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public String toString() {
        return "El tren " + nombre + ", con codigo " + codigo + ", con una capacidad: " + capacidad;
    }
}
