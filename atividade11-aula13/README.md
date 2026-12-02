# Atividade 11 - Aula 13

Essa atividade era sobre os padrões Template Method e State.

Template Method: o Histórico Escolar, o Atestado de Frequência e a Declaração de Vínculo repetiam o cabeçalho, o rodapé, a verificação do aluno e o log. Criei a classe abstrata DocumentoAcademico com o método emitir, que faz os passos sempre na mesma ordem. Cada documento só escreve o seu corpo e o tipo. O atestado não precisa de assinatura, então ele muda o método precisaAssinatura para false. Também testei emitir para um aluno irregular e dá erro antes de gravar no log.

State: a matrícula pode estar PRE_MATRICULADA, CONFIRMADA, TRANCADA, CANCELADA ou CONCLUIDA. Em vez de um monte de if, criei a classe EstadoMatricula e uma classe para cada estado. Cada estado diz para onde pode ir. Se tentar algo que não pode, como confirmar uma matrícula cancelada ou trancar uma concluída, dá erro.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
