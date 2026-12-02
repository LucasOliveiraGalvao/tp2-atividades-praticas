# Atividade 3 - Aula 4

Primeiro fiz o diagrama de classes com Pessoa, Aluno, Professor, Turma, Disciplina e Matricula. Cada classe tem o nome, os atributos e os métodos, e coloquei a visibilidade: + é público, - é privado e # é protegido. Coloquei nome e ativo como # na Pessoa porque as classes filhas usam.

Depois liguei Aluno e Professor na Pessoa com a seta de herança (triângulo vazio e linha cheia).

A Turma tem os alunos, então usei agregação (o losango vazio), com 1 na ponta da turma e 1..* na ponta dos alunos, porque uma turma tem pelo menos um aluno. Usei agregação e não composição porque o aluno continua existindo se a turma acabar. Também liguei a Turma ao Professor e à Disciplina, e a Matricula ao Aluno e à Turma.

Depois coloquei a interface Desconto com o <<interface>> e liguei DescontoBolsista, DescontoConvenio, DescontoFuncionario e SemDesconto com a seta tracejada de realização, igual fiz no código da atividade 2.

Por último fiz o diagrama de sequência do cálculo da mensalidade. A Main cria a matrícula e chama calcularMensalidade, a matrícula chama aplicar no desconto do bolsista, que devolve 500.0, e esse valor volta até a tela. As setas cheias são as chamadas e as tracejadas são os retornos.

