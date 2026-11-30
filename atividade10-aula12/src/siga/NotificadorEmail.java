package siga;

public class NotificadorEmail implements OuvinteMatricula {

    @Override
    public void aoMatricular(Matricula matricula, boolean turmaLotada) {
        System.out.println("   [e-mail] confirmacao para " + matricula.getAluno().getNome());
    }
}
