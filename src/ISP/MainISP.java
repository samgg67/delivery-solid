package ISP;

public class MainISP {

    public static void main(String[] args) {

        SistemaPedido pedido = new SistemaPedido();
        pedido.gerenciarPedido();

        SistemaEntrega entrega = new SistemaEntrega();
        entrega.gerenciarEntrega();

        SistemaRelatorio relatorio = new SistemaRelatorio();
        relatorio.gerar();

        SistemaNotificacao notificacao = new SistemaNotificacao();
        notificacao.enviar();
    }
}