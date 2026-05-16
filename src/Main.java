import java.util.List;
import java.util.ArrayList;

public class Main {

    /**
     * Encuentra el valor mínimo en una lista genérica.
     *
     * @param <T> tipo genérico que debe ser Number y Comparable
     * @param lista la lista de elementos a analizar
     * @return el menor valor de la lista
     * @throws IllegalArgumentException si la lista está vacía
     */
    public static <T extends Number & Comparable<T>> T minimo(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            throw new IllegalArgumentException("La lista no puede estar vacía");
        }

        T minimo = lista.get(0);
        for (T elemento : lista) {
            if (elemento.compareTo(minimo) < 0) {
                minimo = elemento;
            }
        }

        return minimo;
    }

    public static void main(String[] args) {
        // Prueba con una lista de Integer
        System.out.println("=== Prueba con Integer ===");
        List<Integer> listaInteger = new ArrayList<>();
        listaInteger.add(15);
        listaInteger.add(3);
        listaInteger.add(42);
        listaInteger.add(7);
        listaInteger.add(1);

        Integer minimoInteger = minimo(listaInteger);
        System.out.println("Lista de Integer: " + listaInteger);
        System.out.println("Mínimo: " + minimoInteger);

        // Prueba con una lista de Double
        System.out.println("\n=== Prueba con Double ===");
        List<Double> listaDouble = new ArrayList<>();
        listaDouble.add(15.5);
        listaDouble.add(3.2);
        listaDouble.add(42.1);
        listaDouble.add(0.8);
        listaDouble.add(7.9);

        Double minimoDouble = minimo(listaDouble);
        System.out.println("Lista de Double: " + listaDouble);
        System.out.println("Mínimo: " + minimoDouble);

        // Prueba con lista vacía (manejo de excepción)
        System.out.println("\n=== Prueba con lista vacía ===");
        List<Integer> listaVacia = new ArrayList<>();

        try {
            minimo(listaVacia);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }
    }
}
