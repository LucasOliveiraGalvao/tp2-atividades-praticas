package siga;

import java.util.ArrayList;
import java.util.List;

public class Modulo {

    private final String nome;
    private final List<Object> filhos = new ArrayList<>();

    public Modulo(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void adicionar(Object filho) {
        filhos.add(filho);
    }

    public List<Object> getFilhos() {
        return filhos;
    }
}
