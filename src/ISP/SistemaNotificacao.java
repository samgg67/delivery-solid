package ISP;

public class SistemaNotificacao implements Notificacao {

    @Override
    public void enviar() {
        System.out.println("Notificação enviada.");
    }
}