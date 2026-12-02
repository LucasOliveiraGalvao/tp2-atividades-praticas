# Atividade 6 - Aula 7

Essa atividade era sobre persistência e o padrão DAO.

No começo o ServicoMatricula usava direto uma classe BancoSimulado. Eu criei a interface AlunoDAO com os métodos inserir, buscarPorMatricula, listarTodos, atualizar e remover.

Depois fiz a AlunoDAOMemoria, que guarda os alunos num Map, e mudei o ServicoMatricula para receber um AlunoDAO no construtor. Aí apaguei o BancoSimulado.

Por último criei a AlunoDAOSql, que mostra os comandos SQL na tela (INSERT, SELECT, UPDATE, DELETE) e guarda numa lista, só para simular.

Na Main eu rodo o mesmo código com os dois DAOs e dá o mesmo resultado, só muda onde guarda. A regra de média entre 0 e 10 ficou no serviço e não no DAO.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
