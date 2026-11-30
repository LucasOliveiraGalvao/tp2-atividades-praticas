package siga;

import java.util.ArrayList;
import java.util.List;

public class GravadorMemoria implements Gravador {

    private List<String> registros = new ArrayList<>();

    @Override
    public void gravar(String dados) {
        registros.add(dados);
        System.out.println("[Memoria] Gravando: " + dados);
    }
}
