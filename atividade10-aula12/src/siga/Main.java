package siga;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Aula 12: Strategy e Observer ===");

        Aluno bolsista = new Aluno("2024001", "Maria Silva");
        bolsista.setBolsista(true);

        Aluno egresso = new Aluno("2024003", "Ana Pereira");
        egresso.setEgresso(true);

        double valorBase = 800.00;
        GeradorBoleto gerador = new GeradorBoleto();

        System.out.println();
        System.out.println("1) Desconto pela politica escolhida por quem monta a matricula");
        Matricula m1 = new Matricula(bolsista, "DSM-2A", new DescontoBolsista());
        Matricula m2 = new Matricula(egresso, "DSM-2A", new DescontoEgresso());
        for (Matricula m : new Matricula[] { m1, m2 }) {
            System.out.printf("   %-14s matricula: R$ %.2f%n",
                    m.getAluno().getNome(), m.calcularValor(valorBase));
            gerador.emitir(m, valorBase);
        }

        System.out.println();
        System.out.println("2) Reacoes a matricula como ouvintes");
        PublicadorMatricula publicador = new PublicadorMatricula();
        publicador.registrar(new NotificadorEmail());
        publicador.registrar(new PainelVagas());
        publicador.registrar(new AvisoCoordenacao());
        publicador.registrar(new RegistroAuditoria());
        publicador.registrar(new AtualizadorCarteirinha());

        FachadaMatricula fachada = new FachadaMatricula(publicador);
        fachada.matricular(bolsista, "DSM-2A", new DescontoBolsista(), false);

        System.out.println();
        System.out.println("   Agora com a turma lotada, e o aviso a coordenacao falhando:");
        fachada.matricular(egresso, "DSM-2B", new DescontoEgresso(), true);
    }
}
