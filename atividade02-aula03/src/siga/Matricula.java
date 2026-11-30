package siga;

public class Matricula {

    private Aluno aluno;
    private double valorBase;
    private Desconto desconto;

    private GravadorMySQL gravador = new GravadorMySQL();

    public Matricula(Aluno aluno, double valorBase, Desconto desconto) {
        this.aluno = aluno;
        this.valorBase = valorBase;
        this.desconto = desconto;
    }

    public double calcularMensalidade() {
        return desconto.aplicar(valorBase);
    }

    public void salvar() {
        gravador.gravar("Matricula de " + aluno.getNome()
                + " - mensalidade: " + calcularMensalidade());
    }
}
