import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        DivisorMitades divisor = new DivisorMitades();
        int[] muestra = {20, 5, 14, 8, 3, 19};
        int medio = divisor.calcularPuntoMedio(0, muestra.length - 1);
        System.out.println("Mitad [0..5]: medio=" + medio
                + " | izq=" + Arrays.toString(divisor.copiarIzquierda(muestra, 0, medio))
                + " | der=" + Arrays.toString(divisor.copiarDerecha(muestra, medio, muestra.length - 1)));

        int[] parOrdenado = {4, 10, 15, 2, 7, 12};
        MezcladorOrdenado mezcladorPrueba = new MezcladorOrdenado();
        mezcladorPrueba.merge(parOrdenado, 0, 2, 5);
        System.out.println("Fusion directa: " + Arrays.toString(parOrdenado)
                + " | comp=" + mezcladorPrueba.getComparaciones());

        int[] datos = {38, 27, 43, 3, 9, 82, 10};
        MezcladorOrdenado mezclador = new MezcladorOrdenado();
        MergeSortEnteros sorter = new MergeSortEnteros(mezclador);
        sorter.mergeSort(datos, 0, datos.length - 1);
        System.out.println("MergeSort enteros: " + Arrays.toString(datos)
                + " | comp=" + mezclador.getComparaciones());

        Pedido[] pedidos = {
            new Pedido("A1", 2),
            new Pedido("B1", 1),
            new Pedido("A2", 2),
            new Pedido("C1", 3),
            new Pedido("B2", 1)
        };
        MergeSortEstableObjetos sorterObj = new MergeSortEstableObjetos();
        sorterObj.ordenarPorPrioridad(pedidos, 0, pedidos.length - 1);
        System.out.println("Pedidos estables: " + Arrays.toString(pedidos));
    }
}
