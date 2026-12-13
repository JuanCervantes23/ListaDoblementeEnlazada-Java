/**
 * Implementación completa de una Lista Doblemente Enlazada.
 * @author Juan Francisco
 */
public class listaDoble {
    private nodoD cabeza;
    private nodoD cola;
    private int tamanio;

    // Constructor: inicializa una lista doble vacía
    public listaDoble() {
        this.cabeza = null;
        this.cola = null;
        this.tamanio = 0;
    }

    // Verifica si la lista no tiene elementos
    public boolean estaVacia() {
        return cabeza == null;
    }

    // Devuelve la cantidad actual de nodos en la lista
    public int getTamanio() {
        return tamanio;
    }

    // MÉTODOS BASE DE INSERCIÓN Y ELIMINACIÓN EN EXTREMOS

    /**
     * Inserta un nuevo nodo al inicio de la lista (actualiza cabeza y cola).
     */
    public void insertarAlInicio(int dato) {
        nodoD nuevo = new nodoD(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }
        tamanio++;
    }

    /**
     * Inserta un nuevo nodo al final de la lista (actualiza cola y cabeza).
     */
    public void insertarAlFinal(int dato) {
        nodoD nuevo = new nodoD(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        }
        tamanio++;
    }

    /**
     * Elimina el primer nodo de la lista (cabeza).
     */
    public boolean eliminarPrimero() {
        if (estaVacia()) {
            return false;
        }
        if (cabeza == cola) { // Solo había un nodo
            cabeza = null;
            cola = null;
        } else {
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);
        }
        tamanio--;
        return true;
    }

    // =========================================================================
    // MÉTODOS FALTANTES SOLICITADOS EN LA ACTIVIDAD
    // =========================================================================

    /**
     * 1. Inserta un dato en una posición específica (0 hasta tamanio).
     */
    public void insertarEnPosicion(int pos, int dato) {
        // Validación de rango permitido para inserción
        if (pos < 0 || pos > tamanio) {
            System.out.println("Error: Posicion " + pos + " fuera de rango para insertar.");
            return;
        }

        // Caso borde: insertar al inicio
        if (pos == 0) {
            insertarAlInicio(dato);
            return;
        }

        // Caso borde: insertar al final
        if (pos == tamanio) {
            insertarAlFinal(dato);
            return;
        }

        // Caso general: insertar en medio de dos nodos
        nodoD actual = cabeza;
        for (int i = 0; i < pos - 1; i++) {
            actual = actual.getSiguiente();
        }

        nodoD nuevo = new nodoD(dato);
        nodoD siguienteNodo = actual.getSiguiente();

        // Se conectan los 4 enlaces (ida y vuelta) sin perder referencias
        nuevo.setSiguiente(siguienteNodo);
        nuevo.setAnterior(actual);
        siguienteNodo.setAnterior(nuevo);
        actual.setSiguiente(nuevo);

        tamanio++;
    }

    /**
     * 2. Busca la primera ocurrencia del valor x, la elimina y devuelve true.
     * Si el valor no existe o la lista está vacía, devuelve false.
     */
    public boolean eliminarPorValor(int x) {
        if (estaVacia()) {
            return false;
        }

        nodoD actual = cabeza;
        while (actual != null) {
            if (actual.getDato() == x) {
                // Caso borde: el valor está en la cabeza
                if (actual == cabeza) {
                    return eliminarPrimero();
                }
                // Caso borde: el valor está en la cola
                if (actual == cola) {
                    return eliminarUltimo();
                }
                // Caso general: el valor está en un nodo intermedio
                actual.getAnterior().setSiguiente(actual.getSiguiente());
                actual.getSiguiente().setAnterior(actual.getAnterior());
                tamanio--;
                return true;
            }
            actual = actual.getSiguiente();
        }

        return false; // No se encontró el valor
    }

    /**
     * 3. Elimina el nodo ubicado en la posición pos y retorna su dato.
     * Si la posición es inválida, muestra aviso y retorna -1.
     */
    public int eliminarEnPosicion(int pos) {
        // Validación de índices fuera de rango para evitar NullPointerException
        if (estaVacia() || pos < 0 || pos >= tamanio) {
            System.out.println("Error: Posicion " + pos + " fuera de rango para eliminar.");
            return -1;
        }

        int datoEliminado;

        // Caso borde: eliminar el primer nodo
        if (pos == 0) {
            datoEliminado = cabeza.getDato();
            eliminarPrimero();
            return datoEliminado;
        }

        // Caso borde: eliminar el último nodo
        if (pos == tamanio - 1) {
            datoEliminado = cola.getDato();
            eliminarUltimo();
            return datoEliminado;
        }

        // Caso general: eliminar un nodo intermedio
        nodoD actual = cabeza;
        for (int i = 0; i < pos; i++) {
            actual = actual.getSiguiente();
        }

        datoEliminado = actual.getDato();
        actual.getAnterior().setSiguiente(actual.getSiguiente());
        actual.getSiguiente().setAnterior(actual.getAnterior());
        tamanio--;

        return datoEliminado;
    }

    /**
     * 4. Elimina el último nodo de la lista (cola) aprovechando el puntero anterior.
     */
    public boolean eliminarUltimo() {
        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) { // Solo había un nodo
            cabeza = null;
            cola = null;
        } else {
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        }

        tamanio--;
        return true;
    }

    /**
     * 5. Inserta un dato manteniendo el orden ascendente y actualizando
     * cabeza, cola y enlaces doble (anterior y siguiente).
     */
    public void insertarOrdenado(int dato) {
        // Caso (a): Lista vacía -> se inserta al inicio
        if (estaVacia()) {
            insertarAlInicio(dato);
            return;
        }

        // Caso (b): Dato menor o igual que cabeza -> se inserta al inicio
        if (dato <= cabeza.getDato()) {
            insertarAlInicio(dato);
            return;
        }

        // Caso (c): Dato mayor o igual que cola -> se inserta al final
        if (dato >= cola.getDato()) {
            insertarAlFinal(dato);
            return;
        }

        // Caso (d): El nuevo dato va en medio de dos nodos
        nodoD actual = cabeza;
        while (actual.getSiguiente() != null && actual.getSiguiente().getDato() < dato) {
            actual = actual.getSiguiente();
        }

        nodoD nuevo = new nodoD(dato);
        nodoD siguienteNodo = actual.getSiguiente();

        nuevo.setSiguiente(siguienteNodo);
        nuevo.setAnterior(actual);
        siguienteNodo.setAnterior(nuevo);
        actual.setSiguiente(nuevo);

        tamanio++;
    }

    // =========================================================================
    // MÉTODOS DE IMPRESIÓN EN AMBOS SENTIDOS
    // =========================================================================

    /**
     * Imprime la lista de inicio a fin (cabeza -> cola).
     */
    public void imprimirAdelante() {
        System.out.print("Inicio -> Fin: null <- ");
        nodoD actual = cabeza;
        while (actual != null) {
            System.out.print("[" + actual.getDato() + "]");
            if (actual.getSiguiente() != null) {
                System.out.print(" <-> ");
            }
            actual = actual.getSiguiente();
        }
        System.out.println(" -> null (tamano: " + tamanio + ")");
    }

    /**
     * Imprime la lista de fin a inicio (cola -> cabeza) para validar enlaces anterior.
     */
    public void imprimirAtras() {
        System.out.print("Fin -> Inicio: null <- ");
        nodoD actual = cola;
        while (actual != null) {
            System.out.print("[" + actual.getDato() + "]");
            if (actual.getAnterior() != null) {
                System.out.print(" <-> ");
            }
            actual = actual.getAnterior();
        }
        System.out.println(" -> null (tamano: " + tamanio + ")");
    }
}