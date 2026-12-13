/**
 * Clase principal con batería de pruebas para validar todos los métodos de listaDoble.
 * @author Juan Francisco
 */
public class Main {
    public static void main(String[] args) {
        listaDoble lista = new listaDoble();

        System.out.println("=== 1. PRUEBA DE insertarOrdenado ===");
        int[] valores = {25, 10, 40, 5, 30, 25, 50, 1};
        for (int v : valores) {
            System.out.println("Insertando ordenado: " + v);
            lista.insertarOrdenado(v);
        }
        lista.imprimirAdelante();
        lista.imprimirAtras();

        System.out.println("\n=== 2. PRUEBA DE insertarEnPosicion ===");
        System.out.println("Insertando 99 en posicion 0 (inicio):");
        lista.insertarEnPosicion(0, 99);
        System.out.println("Insertando 77 en posicion 4 (medio):");
        lista.insertarEnPosicion(4, 77);
        System.out.println("Insertando 88 al final (pos = tamano):");
        lista.insertarEnPosicion(lista.getTamanio(), 88);
        System.out.println("Intentando insertar en posicion invalida (50):");
        lista.insertarEnPosicion(50, 100);
        lista.imprimirAdelante();
        lista.imprimirAtras();

        System.out.println("\n=== 3. PRUEBA DE eliminarPorValor ===");
        System.out.println("Eliminar valor 77 (medio): " + lista.eliminarPorValor(77));
        System.out.println("Eliminar valor 99 (cabeza): " + lista.eliminarPorValor(99));
        System.out.println("Eliminar valor 88 (cola): " + lista.eliminarPorValor(88));
        System.out.println("Eliminar valor 999 (no existe): " + lista.eliminarPorValor(999));
        lista.imprimirAdelante();
        lista.imprimirAtras();

        System.out.println("\n=== 4. PRUEBA DE eliminarEnPosicion ===");
        System.out.println("Dato eliminado en posicion 0: " + lista.eliminarEnPosicion(0));
        System.out.println("Dato eliminado en posicion 2: " + lista.eliminarEnPosicion(2));
        System.out.println("Intento en posicion invalida (-1): " + lista.eliminarEnPosicion(-1));
        lista.imprimirAdelante();
        lista.imprimirAtras();

        System.out.println("\n=== 5. PRUEBA DE eliminarUltimo ===");
        System.out.println("Eliminando ultimo nodo: " + lista.eliminarUltimo());
        System.out.println("Eliminando ultimo nodo otra vez: " + lista.eliminarUltimo());
        lista.imprimirAdelante();
        lista.imprimirAtras();
    }
}