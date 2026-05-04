package hamburgueria.state;

public class Main {

    public static void main(String[] args) {

        Pedido pedido = new Pedido();

        System.out.println("Estado inicial: " + pedido.getNomeEstado());

        pedido.preparar();
        System.out.println("Após preparar: " + pedido.getNomeEstado());

        pedido.finalizar();
        System.out.println("Após finalizar: " + pedido.getNomeEstado());

        pedido.enviar();
        System.out.println("Após enviar: " + pedido.getNomeEstado());

        pedido.entregar();
        System.out.println("Após entregar: " + pedido.getNomeEstado());
    }
}