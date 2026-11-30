package siga;

public class Aluno extends Pessoa {

    private String matricula;
    private double media;

    public Aluno(String nome, String matricula, double media) {
        super(nome);
        this.matricula = matricula;
        setMedia(media);
    }

    public String getMatricula() {
        return matricula;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        if (media < 0 || media > 10) {
            throw new IllegalArgumentException("Media invalida: " + media);
        }
        this.media = media;
    }
}
