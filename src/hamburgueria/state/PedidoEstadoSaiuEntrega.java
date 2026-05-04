package hamburgueria.state;

public class PedidoEstadoSaiuEntrega extends PedidoEstado {

    private static PedidoEstadoSaiuEntrega instance = new PedidoEstadoSaiuEntrega();

    private PedidoEstadoSaiuEntrega() {}

    public static PedidoEstadoSaiuEntrega getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Saiu para entrega";
    }

    public boolean entregar(Pedido pedido) {
        pedido.setEstado(PedidoEstadoEntregue.getInstance());
        return true;
    }
}