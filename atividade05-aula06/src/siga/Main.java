package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade de Padroes Criacionais ===\n");

        AcessoDados acesso = AcessoDados.getInstancia();
        acesso.conectar(new FabricaMySQL());
        System.out.println();
        acesso.conectar(new FabricaPostgreSQL());

        System.out.println();
        Consulta consulta = new ConsultaBuilder("aluno")
                .filtro("curso = 'DSM'")
                .somenteAtivos()
                .ordenarPor("nome")
                .limite(50)
                .construir();
        System.out.println("Consulta montada: " + consulta.getSql());

        Consulta simples = new ConsultaBuilder("professor").construir();
        System.out.println("Consulta simples: " + simples.getSql());

        AcessoDados outro = AcessoDados.getInstancia();
        System.out.println();
        System.out.println("E a mesma instancia? " + (acesso == outro));
    }
}
