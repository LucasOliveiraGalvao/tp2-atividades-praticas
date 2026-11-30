package siga;

public class AtestadoFrequencia extends DocumentoAcademico {

    @Override
    protected String tipo() {
        return "ATESTADO";
    }

    @Override
    protected String corpo(Aluno aluno) {
        return "ATESTADO DE FREQUENCIA\n" + aluno.getNome();
    }

    @Override
    protected boolean precisaAssinatura() {
        return false;
    }
}
