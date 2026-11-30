# Diagramas do projeto

## Diagrama de classes

```mermaid
classDiagram
    class Pessoa {
        #String nome
        #boolean ativo
        +Pessoa(String nome)
        +getNome() String
        +setNome(String nome) void
        +isAtivo() boolean
    }
    class Aluno {
        -String matricula
        -double media
        +getMatricula() String
        +getMedia() double
        +setMedia(double media) void
    }
    class Professor {
        -String siape
        +getSiape() String
    }
    class Turma {
        -String codigo
        +adicionarAluno(Aluno aluno) void
        +getAlunos() List~Aluno~
        +calcularMediaDaTurma() double
    }
    class Disciplina {
        -String nome
        -int cargaHoraria
        +getNome() String
        +getCargaHoraria() int
    }
    class Matricula {
        -double valorBase
        +calcularMensalidade() double
        +salvar() void
    }
    class Desconto {
        <<interface>>
        +aplicar(double valorBase) double
    }
    class DescontoBolsista {
        +aplicar(double valorBase) double
    }
    class DescontoConvenio {
        +aplicar(double valorBase) double
    }
    class DescontoFuncionario {
        +aplicar(double valorBase) double
    }
    class SemDesconto {
        +aplicar(double valorBase) double
    }

    Pessoa <|-- Aluno
    Pessoa <|-- Professor
    Turma "1" o-- "1..*" Aluno : alunos
    Turma "0..*" --> "1" Professor : professor
    Turma "0..*" --> "1" Disciplina : disciplina
    Matricula "0..*" --> "1" Aluno : aluno
    Matricula "0..*" --> "1" Turma : turma
    Matricula "0..*" --> "1" Desconto : desconto
    Desconto <|.. DescontoBolsista
    Desconto <|.. DescontoConvenio
    Desconto <|.. DescontoFuncionario
    Desconto <|.. SemDesconto
```

## Diagrama de sequência do cálculo da mensalidade

```mermaid
sequenceDiagram
    actor Secretaria
    participant Main
    participant m as m1 : Matricula
    participant d as DescontoBolsista
    Secretaria->>Main: pede a mensalidade da Maria
    Main->>m: new Matricula(aluno, 1000.0, desconto, gravador)
    Main->>m: calcularMensalidade()
    activate m
    m->>d: aplicar(1000.0)
    activate d
    d-->>m: 500.0
    deactivate d
    m-->>Main: 500.0
    deactivate m
    Main-->>Secretaria: mostra "Mensalidade (bolsista): 500.0"
```
