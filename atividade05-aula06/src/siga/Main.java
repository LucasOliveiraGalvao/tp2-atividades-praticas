package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade de Padrões Criacionais (código inicial) ===\n");

        AcessoDados acesso = new AcessoDados();
        acesso.conectar(new FabricaMySQL());
        System.out.println();
        acesso.conectar(new FabricaPostgreSQL());

        System.out.println();
        String consulta = acesso.montarConsulta("aluno", "curso = 'DSM'", "nome",
                50, 0, 30, true);
        System.out.println("Consulta montada: " + consulta);

        System.out.println("\nObserve: nada garante que conexão e comando sejam do mesmo");
        System.out.println("fornecedor (Abstract Factory resolve); o método de consulta tem");
        System.out.println("parâmetros demais (Builder resolve); e não há controle de");
        System.out.println("instância única do acesso ao banco (Singleton resolve).");
    }
}
