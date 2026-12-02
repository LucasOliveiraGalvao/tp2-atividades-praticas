# Atividade 7 - Aula 8

Criei o ServicoAluno, que usa o AlunoDAO. Coloquei um método validar que confere se o nome não está vazio e se a média está entre 0 e 10. No consultar, se o aluno não existe ele dá erro em vez de devolver null.

Na AlunoDAOMemoria eu guardei os alunos numa lista e não deixei cadastrar duas vezes a mesma matrícula. O listarTodos devolve uma cópia da lista, assim se alguém adicionar coisa na lista de fora não muda o que está guardado.

Na Main eu testei os casos certos e os errados: matrícula repetida, média 50, consultar e excluir aluno que não existe e tentar enfiar um aluno pela lista. Todos os erros são pegos com try catch e aparece uma mensagem.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
