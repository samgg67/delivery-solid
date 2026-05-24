package SRP;

public class Pedido {

    private int numero;
    private String cliente;

    public Pedido(int numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }
}