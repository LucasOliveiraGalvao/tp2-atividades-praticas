# Atividade 5 - Aula 6

Essa atividade era sobre padrões criacionais: Singleton, Abstract Factory e Builder.

Singleton: a classe AcessoDados tem o construtor private e um método getInstancia que só cria o objeto na primeira vez. No final da Main eu chamo getInstancia de novo e comparo, e aparece que é a mesma instância.

Abstract Factory: criei as interfaces Conexao e Comando e a interface FabricaBanco, que cria os dois. Fiz a FabricaMySQL e a FabricaPostgreSQL. O AcessoDados recebe a fábrica e usa a conexão e o comando sem saber qual banco é.

Builder: criei o ConsultaBuilder para montar um SELECT aos poucos, chamando filtro, somenteAtivos, ordenarPor e limite, e no final construir. Assim não precisa de um construtor com um monte de parâmetros.

Para rodar eu entrei na pasta da atividade e usei estes comandos:

javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
