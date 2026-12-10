public class BuscadorRangos {

    // TODO 3: Implementar frontera izquierda (primera aparicion de objetivo en arreglo ordenado con repetidos).
    // Cuando datos[medio] == objetivo, guarda resultado = medio y sigue buscando a la izquierda (fin = medio - 1).
    /** Documentacion TODO 3: Busqueda de frontera izquierda en arreglo ordenado. */

    public int primeraAparicion(int[] datos, int objetivo) {
        if (datos == null || datos.length == 0) {
            return -1;
        }
        int inicio = 0;
        int fin = datos.length - 1;
        int resultado = -1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;

            if (datos[medio] == objetivo) {
                resultado = medio;
                fin = medio - 1;
            } else if (datos[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return resultado;
    }

    // TODO 4: Implementar frontera derecha (ultima aparicion de objetivo en arreglo ordenado con repetidos).
    // Cuando datos[medio] == objetivo, guarda resultado = medio y sigue buscando a la derecha (inicio = medio + 1).
    /** Documentacion TODO 4: Busqueda de frontera derecha en arreglo ordenado. */

    public int ultimaAparicion(int[] datos, int objetivo) {
        if (datos == null || datos.length == 0) {
            return -1;
        }
        int inicio = 0;
        int fin = datos.length - 1;
        int resultado = -1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;

            if (datos[medio] == objetivo) {
                resultado = medio;
                inicio = medio + 1;
            } else if (datos[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return resultado;
    }

    public int contarOcurrencias(int[] datos, int objetivo) {
        int izq = primeraAparicion(datos, objetivo);
        if (izq == -1) {
            return 0;
        }
        int der = ultimaAparicion(datos, objetivo);
        if (der == -1) {
            return 0;
        }
        return der - izq + 1;
    }
}
