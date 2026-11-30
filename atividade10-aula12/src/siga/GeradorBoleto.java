package siga;

public class GeradorBoleto {

    public void emitir(Matricula matricula, double valorBase) {
        double valor = matricula.calcularValor(valorBase);
        System.out.printf("   [boleto] %s: R$ %.2f%n", matricula.getAluno().getNome(), valor);
    }
}
