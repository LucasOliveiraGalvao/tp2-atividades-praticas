# Atividade 2 - Aula 3

Essa atividade era sobre os princípios SOLID. Eu peguei um código que fazia tudo numa classe só e fui separando.

Tinha uma classe RelatorioAluno que montava o relatório, salvava em arquivo e mandava e-mail ao mesmo tempo. Eu separei em três classes: FormatadorRelatorio (só monta o texto), GravadorArquivo (só salva) e EnviadorEmail (só envia). Cada classe faz uma coisa só.

Na Matricula o desconto era calculado com vários if e else. Troquei por uma interface Desconto com o método aplicar, e criei uma classe para cada tipo: DescontoBolsista, DescontoConvenio, DescontoFuncionario e SemDesconto. Assim se aparecer um desconto novo é só criar outra classe, sem mexer na Matricula.

Também criei a interface Gravador, com GravadorMySQL e GravadorMemoria. A Matricula recebe o gravador no construtor, então ela não depende de um banco específico.

Na Main eu criei três alunos, gerei o relatório e testei as matrículas com descontos e gravadores diferentes.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
