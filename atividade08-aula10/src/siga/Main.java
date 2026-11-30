package siga;

public class Main {

    public static void main(String[] args) {
        FonteDeAlunos fonte = new AdaptadorSecretariaLegado(new SecretariaLegadoWS());
        AlunoDAO alunoDAO = new AlunoDAOMemoria();

        System.out.println("=== SIGA — Aula 10: Adapter e Facade (código inicial) ===");

        System.out.println();
        System.out.println("1) Importação a partir do sistema legado");
        ImportadorAlunos importador = new ImportadorAlunos(fonte, alunoDAO);
        System.out.println("   Alunos importados: " + importador.importar());
        System.out.println("   Situação segundo o importador:");
        for (Aluno aluno : alunoDAO.listarTodos()) {
            System.out.println("     " + aluno);
        }

        System.out.println();
        System.out.println("2) O mesmo dado, convertido por outro trecho do sistema");
        new RelatorioSituacao(fonte).imprimir();
        System.out.println("   Agora a aluna 2024003 aparece igual nos dois lugares.");

        System.out.println();
        System.out.println("3) Matrícula pela tela");
        Aluno bolsista = alunoDAO.buscarPorMatricula("2024001");
        bolsista.setBolsista(true);

        TelaMatricula tela = new TelaMatricula(
                new ValidadorCpf(),
                alunoDAO,
                new ControleVagas(),
                new CalculadoraDesconto(),
                new MatriculaDAOMemoria(),
                new NotificadorEmail());

        tela.aoClicarEmMatricular("2024001", "123.456.789-09", "DSM-2A");
        tela.aoClicarEmMatricular("2024002", "111", "DSM-2A");
        tela.aoClicarEmMatricular("2024009", "123.456.789-09", "DSM-2A");
        tela.aoClicarEmMatricular("2024004", "123.456.789-09", "DSM-2B");
        System.out.println("   >> DESLIZE 3: a tela precisou receber SEIS colaboradores");
        System.out.println("      e conhecer a ordem das chamadas, que é regra de negócio.");

        System.out.println();
        System.out.println("Sua tarefa: ver o README.md e a ficha de atividade prática.");
    }
}
