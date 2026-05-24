package DIP;

public class Sistema {

    private Mensagem mensagem;

    public Sistema(Mensagem mensagem) {
        this.mensagem = mensagem;
    }

    public void notificar(String texto) {
        mensagem.enviarMensagem(texto);
    }
}