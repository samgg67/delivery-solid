package OCP;

public class MainOCP {

    public static void main(String[] args) {

        Pagamento pagamento1 = new Cartao();
        pagamento1.pagar(50);

        Pagamento pagamento2 = new Pix();
        pagamento2.pagar(30);

        Pagamento pagamento3 = new Dinheiro();
        pagamento3.pagar(20);
    }
}