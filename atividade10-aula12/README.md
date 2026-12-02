# Atividade 10 - Aula 12

Essa atividade era sobre os padrões Strategy e Observer.

Strategy: criei a interface PoliticaDesconto e as classes DescontoBolsista (50%), DescontoServidor (20%), DescontoEgresso (10%) e SemDesconto. Quem cria a Matricula escolhe a política, e tanto a matrícula quanto o GeradorBoleto usam ela para calcular o valor. Assim o cálculo não fica repetido.

Observer: quando alguém se matricula várias coisas precisam acontecer (e-mail, painel de vagas, aviso para a coordenação, auditoria). Criei a interface OuvinteMatricula e a classe PublicadorMatricula, que guarda a lista de ouvintes e avisa todos. A FachadaMatricula só chama o publicador.

Coloquei um try catch dentro do publicador, porque se um ouvinte der erro (o AvisoCoordenacao quando a turma está lotada) os outros continuam funcionando. Depois adicionei o AtualizadorCarteirinha sem mexer na fachada, só registrando ele na Main.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
