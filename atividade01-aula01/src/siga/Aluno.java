package siga;

public class Aluno {

    private String nome;
    private String matricula;
    private double media;
    private boolean ativo;

    public Aluno(String nome, String matricula, double media) {
        setNome(nome);
        this.matricula = matricula;
        setMedia(media);
        this.ativo = true;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio");
        }
        this.nome = nome;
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

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
