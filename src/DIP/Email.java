package DIP;

public class Email implements Mensagem {

    @Override
    public void enviarMensagem(String texto) {
        System.out.println("Email: " + texto);
    }
}