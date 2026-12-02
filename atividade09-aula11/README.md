# Atividade 9 - Aula 11

Essa atividade era sobre os padrões Decorator e Composite.

Decorator: no começo tinha uma classe para cada combinação de relatório (com cabeçalho, com numeração, com os dois, com os três...). Isso ia ficar enorme. Criei a classe abstrata DecoradorRelatorio e três decoradores: ComCabecalho, ComNumeracao e ComMarcaDagua. Cada um recebe um relatório e acrescenta uma coisa. Na Main eu monto as combinações colocando um dentro do outro.

Composite: para a grade do curso criei a interface ItemCurricular. A Disciplina é a folha e o Modulo é a pasta, que pode ter disciplinas e outros módulos dentro. A carga horária do módulo é a soma dos filhos, e assim deu para colocar as optativas dentro do 2o semestre. Apaguei a classe GradeCurricular antiga.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
