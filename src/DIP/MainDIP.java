package DIP;

public class MainDIP {

    public static void main(String[] args) {

        Mensagem email = new Email();
        Sistema sistema1 = new Sistema(email);
        sistema1.notificar("Seu pedido está a caminho");

        Mensagem sms = new SMS();
        Sistema sistema2 = new Sistema(sms);
        sistema2.notificar("    Seu pedido foi entregue");

        Mensagem whatsapp = new WhatsApp();
        Sistema sistema3 = new Sistema(whatsapp);
        sistema3.notificar("Seu pedido foi confirmado");
    }
}