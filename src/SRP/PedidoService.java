package SRP;

public class PedidoService {

    public Pedido criarPedido(int numero, String cliente) {
        return new Pedido(numero, cliente);
    }
}