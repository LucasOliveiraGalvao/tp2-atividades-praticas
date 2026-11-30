package siga;

import java.util.ArrayList;
import java.util.List;

public class AlunoDAOMemoria implements AlunoDAO {

    private final List<Aluno> armazem = new ArrayList<>();

    @Override
    public void inserir(Aluno aluno) {
        if (buscarPorMatricula(aluno.getMatricula()) != null) {
            throw new IllegalStateException("Ja existe aluno com a matricula " + aluno.getMatricula());
        }
        armazem.add(aluno);
    }

    @Override
    public Aluno buscarPorMatricula(String matricula) {
        for (Aluno aluno : armazem) {
            if (aluno.getMatricula().equals(matricula)) {
                return aluno;
            }
        }
        return null;
    }

    @Override
    public List<Aluno> listarTodos() {
        return new ArrayList<>(armazem);
    }

    @Override
    public void atualizar(Aluno aluno) {
        Aluno antigo = buscarPorMatricula(aluno.getMatricula());
        if (antigo == null) {
            throw new IllegalStateException("Aluno nao encontrado: " + aluno.getMatricula());
        }
        int posicao = armazem.indexOf(antigo);
        armazem.set(posicao, aluno);
    }

    @Override
    public void remover(String matricula) {
        Aluno encontrado = buscarPorMatricula(matricula);
        if (encontrado == null) {
            throw new IllegalStateException("Aluno nao encontrado: " + matricula);
        }
        armazem.remove(encontrado);
    }
}
