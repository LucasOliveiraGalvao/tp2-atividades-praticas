package siga;

public class Confirmada extends EstadoMatricula {

    @Override
    public String getNome() {
        return "CONFIRMADA";
    }

    @Override
    public void trancar(Matricula matricula) {
        matricula.mudarPara(new Trancada());
    }

    @Override
    public void cancelar(Matricula matricula) {
        matricula.mudarPara(new Cancelada());
    }

    @Override
    public void concluir(Matricula matricula) {
        matricula.mudarPara(new Concluida());
    }
}
