package DIP;

public class WhatsApp implements Mensagem {

    @Override
    public void enviarMensagem(String texto) {
        System.out.println("WhatsApp: " + texto);
    }
}