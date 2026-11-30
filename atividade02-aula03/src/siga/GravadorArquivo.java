package siga;

public class GravadorArquivo {

    public void salvar(String conteudo, String caminho) {
        System.out.println("[disco] Gravando relatorio em: " + caminho);
        System.out.println(conteudo);
    }
}
