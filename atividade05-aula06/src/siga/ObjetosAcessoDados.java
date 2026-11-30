package siga;

class ConexaoMySQL implements Conexao {
    public void abrir() { System.out.println("[MySQL] conexão aberta"); }
}
class ComandoMySQL implements Comando {
    public void executar(String sql) { System.out.println("[MySQL] executando: " + sql); }
}

class ConexaoPostgreSQL implements Conexao {
    public void abrir() { System.out.println("[PostgreSQL] conexão aberta"); }
}
class ComandoPostgreSQL implements Comando {
    public void executar(String sql) { System.out.println("[PostgreSQL] executando: " + sql); }
}
