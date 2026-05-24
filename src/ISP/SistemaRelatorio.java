package ISP;

public class SistemaRelatorio implements Relatorio {

    @Override
    public void gerar() {
        System.out.println("Relatório gerado.");
    }
}