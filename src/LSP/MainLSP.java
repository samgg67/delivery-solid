package LSP;

public class MainLSP {

    public static void main(String[] args) {

        Produto p1 = new Pizza("Pizza de Queijo");
        Produto p2 = new Hamburguer("Hamburguer");
        Produto p3 = new Bebida("Coca Cola");

        p1.exibir();
        p2.exibir();
        p3.exibir();
    }
}