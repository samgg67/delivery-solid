package SRP;

public class MainSRP {

    public static void main(String[] args) {

        PedidoService service = new PedidoService();
        Pedido pedido = service.criarPedido(1, "Samuel");

        PedidoRepository repository = new PedidoRepository();
        repository.salvar(pedido);

        PedidoView view = new PedidoView();
        view.exibir(pedido);
    }
}