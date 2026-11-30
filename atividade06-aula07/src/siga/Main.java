package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade de Persistencia e DAO ===\n");

        System.out.println("--- Usando o DAO em memoria ---");
        executar(new AlunoDAOMemoria());

        System.out.println("\n--- Usando o DAO com SQL ---");
        executar(new AlunoDAOSql());
    }

    private static void executar(AlunoDAO dao) {
        ServicoMatricula servico = new ServicoMatricula(dao);

        servico.matricular(new Aluno("Maria Silva", "2026001", 8.5));
        servico.matricular(new Aluno("Joao Souza",  "2026002", 6.0));
        servico.gerarRelatorio();

        try {
            servico.matricular(new Aluno("Teste Invalido", "2026003", -1));
        } catch (IllegalArgumentException e) {
            System.out.println("Regra de negocio funcionou: " + e.getMessage());
        }
    }
}
