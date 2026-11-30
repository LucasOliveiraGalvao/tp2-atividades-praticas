package siga;

public class ServicoMatricula {

    private AlunoDAO dao;

    public ServicoMatricula(AlunoDAO dao) {
        this.dao = dao;
    }

    public void matricular(Aluno aluno) {
        if (aluno.getMedia() < 0 || aluno.getMedia() > 10) {
            throw new IllegalArgumentException("Media invalida: " + aluno.getMedia());
        }
        dao.inserir(aluno);
    }

    public void gerarRelatorio() {
        System.out.println("=== Relatorio de Alunos ===");
        for (Aluno aluno : dao.listarTodos()) {
            System.out.println(aluno);
        }
    }
}
