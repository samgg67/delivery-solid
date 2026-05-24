package DIP;

public class SMS implements Mensagem {

    @Override
    public void enviarMensagem(String texto) {
        System.out.println("SMS: " + texto);
    }
}
