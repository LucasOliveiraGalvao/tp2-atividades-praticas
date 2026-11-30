package siga;

public class EnviadorEmail {

    public void enviar(String conteudo, String destinatario) {
        System.out.println("[email] Enviando relatorio para: " + destinatario);
        System.out.println(conteudo);
    }
}
