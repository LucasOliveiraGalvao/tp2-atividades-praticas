package siga;

public class Matricula {

    private Aluno aluno;
    private double valorBase;
    private Desconto desconto;
    private Gravador gravador;

    public Matricula(Aluno aluno, double valorBase, Desconto desconto, Gravador gravador) {
        this.aluno = aluno;
        this.valorBase = valorBase;
        this.desconto = desconto;
        this.gravador = gravador;
    }

    public double calcularMensalidade() {
        return desconto.aplicar(valorBase);
    }

    public void salvar() {
        gravador.gravar("Matricula de " + aluno.getNome()
                + " - mensalidade: " + calcularMensalidade());
    }
}
