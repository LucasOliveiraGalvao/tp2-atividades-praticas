package siga;

public class Matricula {

    private Aluno aluno;
    private double valorBase;
    private String tipoDesconto;

    private GravadorMySQL gravador = new GravadorMySQL();

    public Matricula(Aluno aluno, double valorBase, String tipoDesconto) {
        this.aluno = aluno;
        this.valorBase = valorBase;
        this.tipoDesconto = tipoDesconto;
    }

    public double calcularMensalidade() {
        if (tipoDesconto.equals("BOLSISTA")) {
            return valorBase * 0.5;
        } else if (tipoDesconto.equals("CONVENIO")) {
            return valorBase * 0.8;
        } else if (tipoDesconto.equals("FUNCIONARIO")) {
            return valorBase * 0.7;
        } else {
            return valorBase;
        }
    }

    public void salvar() {
        gravador.gravar("Matrícula de " + aluno.getNome()
                + " - mensalidade: " + calcularMensalidade());
    }
}
