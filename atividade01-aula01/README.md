# Atividade 1 - Aula 1 #

Nessa atividade eu comecei o SIGA, que é um sistema de gestão acadêmica bem simples.

Primeiro criei as classes Aluno, Professor e Matricula e a Main para testar. Depois deixei os atributos do Aluno como private e coloquei getters e setters, porque aprendi que assim ninguém mexe direto no valor. No setMedia coloquei um if que não deixa a média ser menor que 0 nem maior que 10, se for ele dá erro (IllegalArgumentException).

Depois vi que Aluno e Professor tinham coisas iguais, como o nome e se está ativo, então criei a classe Pessoa e fiz os dois usarem extends Pessoa. Assim não precisei repetir o código.

Por último criei a classe Turma, que tem um professor e uma lista de alunos (ArrayList) e calcula a média da turma somando as médias e dividindo pela quantidade.

Na Main eu testei criar um aluno com média negativa e mudar a média para 15 pra ver se o erro aparecia, e apareceu.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
