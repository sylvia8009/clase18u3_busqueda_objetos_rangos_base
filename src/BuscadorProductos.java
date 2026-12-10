import java.util.Comparator;

public class BuscadorProductos {

    // TODO 1: Implementar busqueda binaria sobre catalogo ordenado por codigo usando compareTo().
    // Crea un objeto clave temporal con codigoObjetivo y retorna el indice encontrado o -1 si no existe.
    public int buscarPorCodigo(Producto[] catalogo, int codigoObjetivo) {
        if (catalogo == null || catalogo.length == 0) {
            return -1;
        }
        Producto clave = new Producto(codigoObjetivo, "", 0.0);
        int inicio = 0;
        int fin = catalogo.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            int comparacion = catalogo[medio].compareTo(clave);

            if (comparacion == 0) {
                return medio;
            } else if (comparacion < 0) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }

    // TODO 2: Implementar busqueda binaria sobre catalogo ordenado usando comparador.compare(catalogo[medio], clave).
    // Retorna el indice encontrado o -1 si no existe.
    /** Documentacion TODO 2: Busqueda binaria flexible usando Comparator. */

    public int buscarConComparador(Producto[] catalogo, Producto clave, Comparator<Producto> comparador) {
        if (catalogo == null || catalogo.length == 0 || clave == null || comparador == null) {
            return -1;
        }
        int inicio = 0;
        int fin = catalogo.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            int comparacion = comparador.compare(catalogo[medio], clave);

            if (comparacion == 0) {
                return medio;
            } else if (comparacion < 0) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }
}
