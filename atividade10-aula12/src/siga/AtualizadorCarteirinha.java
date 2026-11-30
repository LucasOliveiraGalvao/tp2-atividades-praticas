package siga;

public class AtualizadorCarteirinha implements OuvinteMatricula {

    @Override
    public void aoMatricular(Matricula matricula, boolean turmaLotada) {
        System.out.println("   [carteirinha] solicitada para " + matricula.getAluno().getNome());
    }
}
