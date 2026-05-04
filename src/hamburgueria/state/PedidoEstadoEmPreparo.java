package hamburgueria.state;

public class PedidoEstadoEmPreparo extends PedidoEstado {

    private static PedidoEstadoEmPreparo instance = new PedidoEstadoEmPreparo();

    private PedidoEstadoEmPreparo() {}

    public static PedidoEstadoEmPreparo getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Em preparo";
    }

    public boolean finalizar(Pedido pedido) {
        pedido.setEstado(PedidoEstadoPronto.getInstance());
        return true;
    }

    public boolean cancelar(Pedido pedido) {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        return true;
    }
}