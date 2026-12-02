# Atividade 4 - Aula 5

No começo tinha uma classe GerenciadorLogin que escolhia qual painel abrir (aluno, professor ou coordenador) usando if. Primeiro tentei tirar isso para uma classe FabricaPainel, e depois troquei pelo Factory Method de verdade.

Criei a interface Painel com o método montar, e uma classe para cada painel: PainelAluno, PainelProfessor, PainelCoordenador. Depois criei a classe abstrata CriadorPainel, que tem o método abstrato criarPainel e o método abrirPainel. Cada criador (CriadorPainelAluno, CriadorPainelProfessor, CriadorPainelCoordenador) só diz qual painel ele cria.

Depois adicionei o painel da secretaria para testar se dava para crescer o sistema sem mexer no que já existia. Só precisei criar PainelSecretaria e CriadorPainelSecretaria.

Na Main eu coloquei todos os criadores num vetor e abri um painel de cada.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
