package siga;

import java.util.ArrayList;
import java.util.List;

public class AlunoDAOSql implements AlunoDAO {

    private List<Aluno> tabelaSimulada = new ArrayList<>();

    @Override
    public void inserir(Aluno aluno) {
        System.out.println("[SQL] INSERT INTO aluno (nome, matricula, media) VALUES (?, ?, ?)");
        tabelaSimulada.add(aluno);
    }

    @Override
    public Aluno buscarPorMatricula(String matricula) {
        System.out.println("[SQL] SELECT * FROM aluno WHERE matricula = ?");
        for (Aluno aluno : tabelaSimulada) {
            if (aluno.getMatricula().equals(matricula)) {
                return aluno;
            }
        }
        return null;
    }

    @Override
    public List<Aluno> listarTodos() {
        System.out.println("[SQL] SELECT nome, matricula, media FROM aluno");
        return new ArrayList<>(tabelaSimulada);
    }

    @Override
    public void atualizar(Aluno aluno) {
        System.out.println("[SQL] UPDATE aluno SET nome = ?, media = ? WHERE matricula = ?");
        remover(aluno.getMatricula());
        tabelaSimulada.add(aluno);
    }

    @Override
    public void remover(String matricula) {
        System.out.println("[SQL] DELETE FROM aluno WHERE matricula = ?");
        tabelaSimulada.removeIf(aluno -> aluno.getMatricula().equals(matricula));
    }
}
