/**
 * Clase que representa un nodo para una Lista Doblemente Enlazada.
 * @author Juan Francisco
 */
public class nodoD {
    private int dato;
    private nodoD siguiente;
    private nodoD anterior;

    // Constructor: inicializa el dato y ambos apuntadores en null
    public nodoD(int dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }

    // Getters y Setters
    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public nodoD getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(nodoD siguiente) {
        this.siguiente = siguiente;
    }

    public nodoD getAnterior() {
        return anterior;
    }

    public void setAnterior(nodoD anterior) {
        this.anterior = anterior;
    }
}