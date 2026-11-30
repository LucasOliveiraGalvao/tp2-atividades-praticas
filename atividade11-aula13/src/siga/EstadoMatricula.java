package siga;

public abstract class EstadoMatricula {

    public abstract String getNome();

    public void confirmar(Matricula matricula) {
        throw new IllegalStateException("Nao e possivel confirmar uma matricula " + getNome());
    }

    public void trancar(Matricula matricula) {
        throw new IllegalStateException("Nao e possivel trancar uma matricula " + getNome());
    }

    public void cancelar(Matricula matricula) {
        throw new IllegalStateException("Nao e possivel cancelar uma matricula " + getNome());
    }

    public void concluir(Matricula matricula) {
        throw new IllegalStateException("Nao e possivel concluir uma matricula " + getNome());
    }
}
