public class DivisorMitades {

    // TODO 1: Calcular el punto medio seguro evitando desbordamiento:
    // medio = izq + (der - izq) / 2.
    public int calcularPuntoMedio(int izq, int der) {
        return izq + (der - izq) / 2;
    }

    // TODO 1: Copiar los elementos arr[izq..medio] en un nuevo arreglo izquierdo.
    public int[] copiarIzquierda(int[] arr, int izq, int medio) {
        int n1 = medio - izq + 1;
        int[] izquierda = new int[n1];
        for (int i = 0; i < n1; i++) {
            izquierda[i] = arr[izq + i];
        }
        return izquierda;
    }

    // TODO 1: Copiar los elementos arr[medio+1..der] en un nuevo arreglo derecho.
    public int[] copiarDerecha(int[] arr, int medio, int der) {
        int n2 = der - medio;
        int[] derecha = new int[n2];
        for (int j = 0; j < n2; j++) {
            derecha[j] = arr[medio + 1 + j];
        }
        return derecha;
    }
}
