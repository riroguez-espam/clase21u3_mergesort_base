public class Pedido {
    private final String codigo;
    private final int prioridad;

    public Pedido(String codigo, int prioridad) {
        this.codigo = codigo;
        this.prioridad = prioridad;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getPrioridad() {
        return prioridad;
    }

    @Override
    public String toString() {
        return codigo + "(P" + prioridad + ")";
    }
}
