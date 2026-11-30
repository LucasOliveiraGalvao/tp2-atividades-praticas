package siga;

public class GravadorMySQL implements Gravador {

    @Override
    public void gravar(String dados) {
        System.out.println("[MySQL] Gravando: " + dados);
    }
}
