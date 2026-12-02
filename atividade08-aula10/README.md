# Atividade 8 - Aula 10

Essa atividade era sobre os padrões Adapter e Facade.

Adapter: tinha um sistema antigo da secretaria (SecretariaLegadoWS) que devolve os alunos como tabela de String, com a situação "A" ou "I". O problema é que a aluna 2024003 vinha com "a" minúsculo e cada parte do sistema convertia de um jeito. Criei a interface FonteDeAlunos e a classe AdaptadorSecretariaLegado, que faz a conversão num lugar só, ignorando maiúscula e minúscula. O ImportadorAlunos e o RelatorioSituacao passaram a usar o adaptador e agora mostram a mesma coisa.

Facade: a TelaMatricula fazia tudo sozinha (validar CPF, buscar aluno, ver vaga, calcular desconto, salvar e mandar e-mail). Criei a FachadaMatricula, que faz esses passos na ordem, e a tela só chama fachada.matricular.

Na Main testei uma matrícula certa, um CPF inválido, um aluno que não existe e uma turma sem vaga.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
