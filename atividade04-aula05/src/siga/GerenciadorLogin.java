package siga;

public class GerenciadorLogin {

    public Painel montarPainel(String tipoUsuario) {
        Painel painel;

        if (tipoUsuario.equals("ALUNO")) {
            painel = new PainelAluno();
        } else if (tipoUsuario.equals("PROFESSOR")) {
            painel = new PainelProfessor();
        } else if (tipoUsuario.equals("COORDENADOR")) {
            painel = new PainelCoordenador();
        } else {
            throw new IllegalArgumentException("Perfil desconhecido: " + tipoUsuario);
        }

        painel.montar();
        return painel;
    }
}
