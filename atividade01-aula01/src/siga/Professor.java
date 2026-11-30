package siga;

public class Professor extends Pessoa {

    private String siape;

    public Professor(String nome, String siape) {
        super(nome);
        this.siape = siape;
    }

    public String getSiape() {
        return siape;
    }
}
