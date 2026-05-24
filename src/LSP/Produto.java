package LSP;

public class Produto {

    protected String nome;

    public Produto(String nome) {
        this.nome = nome;
    }

    public void exibir() {
        System.out.println("Produto: " + nome);
    }
}