package hamburgueria.state;

public class PedidoEstadoPronto extends PedidoEstado {

    private static PedidoEstadoPronto instance = new PedidoEstadoPronto();

    private PedidoEstadoPronto() {}

    public static PedidoEstadoPronto getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Pronto";
    }

    public boolean enviar(Pedido pedido) {
        pedido.setEstado(PedidoEstadoSaiuEntrega.getInstance());
        return true;
    }
}