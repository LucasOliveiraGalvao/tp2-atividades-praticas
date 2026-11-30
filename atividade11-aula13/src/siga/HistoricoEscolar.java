package siga;

public class HistoricoEscolar extends DocumentoAcademico {

    @Override
    protected String tipo() {
        return "HISTORICO";
    }

    @Override
    protected String corpo(Aluno aluno) {
        return "HISTORICO ESCOLAR\n" + aluno.getNome()
                + "\nCarga horaria cumprida: " + aluno.getCargaCumprida() + "h";
    }
}
