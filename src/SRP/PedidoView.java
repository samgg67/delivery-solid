package SRP;

public class PedidoView {

    public void exibir(Pedido pedido) {
        System.out.println("Número: " + pedido.getNumero());
        System.out.println("Cliente: " + pedido.getCliente());
    }
}