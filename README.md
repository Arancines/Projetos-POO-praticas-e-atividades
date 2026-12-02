# Projetos e estudos de Programacao Orientada a Objetos em Java

Este repositorio reúne atividades desenvolvidas durante meus estudos de Programacao Orientada a Objetos (POO) com Java. Os exemplos demonstram conceitos fundamentais e servem como registro do meu aprendizado. São projetos pequenos, feitos para praticar a criação de classes e objetos e entender como conceitos como encapsulamento, herança, abstração, polimorfismo e relacionamentos entre objetos aparecem no código.

O foco é didático: cada atividade explora alguns conceitos por meio de um exemplo concreto, como animais, contas bancárias, livros, controles e vídeos.

## Atividades

| Atividade | Conteudo |
| --- | --- |
| [Animais](./atvPolimorfirmo1/) | Hierarquia de animais e comportamentos diferentes para metodos comuns. Utiliza o conceito de herança e classe abstrata e polimorfisco de sobrescrita e sobrecarga. |
| [Luta](./atvObjComposto/) | Lutadores e lutas, demonstrando a relacao entre objetos. Simula uma luta entre dois lutadores, cada `Lutador` guarda informações próprias — nome, nacionalidade, peso e histórico de vitórias, derrotas, empates e calcula uma categoria a partir do peso. Utiliza os conceitos de encapsulamento, Relacionamento entre objetos, Agregação e Regras de negócio.| O projeto representa pessoas e alguns papéis relacionados, utiliza com foco os conceitos de Especialização, sobrescrita e encapsulamento |
| [Escola](./atvHenranca/) | Classes de pessoas, alunos, professores e funcionarios, representa pessoas e alguns papéis relacionados. `Pessoa` concentra dados gerais, como nome, idade e sexo. `Aluno`, `Professor` e `Funcionario` herdam essas características e acrescentam informações próprias. Utiliza com foco os conceitos de Abstração e herança, Interfaces. |
| [Controle Remoto](./atvEncapsulamento/) | Controle remoto e controlador, com atributos e operacoes encapsulados. O controle remoto representa ações como ligar e desligar, aumentar ou diminuir o volume, silenciar, reproduzir e pausar utiliza com foco os conceitos de Controle de estado os métodos públicos validam as condições antes de modificar esses campos, Abstração por interface, Interação com o objeto. |
| [Player videos](./atvCursoEmVideoo/) | Videos, usuarios e visualizacoes. O projeto modela vídeos, espectadores e visualizações. Utiliza com foco os conceitos de Abstração e herança, Interfaces, Relacionamento entre objetos e Sobrecarga. | 
| [Biblioteca](./atv4/) | Exemplo com pessoas, livros e publicacoes. O projeto representa uma pessoa leitora e um livro. Utiliza com foco os conceitos de Classes e objetos, Relacionamento entre objetos, Estado e comportamento e Interface. |
| [Conta Bancaria](./atv2/) | Exemplo de contas bancarias e operacoes como deposito e saque. O projeto cria contas com titular, número, tipo, saldo e situação. A classe `Conta` oferece operações para abrir e fechar a conta, depositar, sacar, cobrar mensalidade e exibir os dados. Utiliza com foco os conceitos de Classe e instâncias, Construtor, Estado e comportamento, Regras condicionais |

## Conceitos explorados

| Conceito | Onde aparece |
| --- | --- |
| Classes, objetos, atributos e métodos | Em todas as atividades |
| Encapsulamento | Controle remoto, lutadores, pessoas, vídeos e contas |
| Abstração e classes abstratas | Hierarquia de animais e hierarquia de pessoas |
| Herança | Animais, pessoas e espectadores |
| Polimorfismo e sobrescrita | Comportamentos dos animais e pagamento de mensalidade |
| Sobrecarga de métodos | Reações do cachorro e avaliações de vídeos |
| Interfaces | Controle remoto, ações de vídeo e publicação |
| Relacionamentos entre objetos | Lutas, visualizações e livro/leitor |


## Como executar

Os projetos foram organizados como projetos Java do Eclipse. Importe a pasta da atividade desejada no Eclipse, localize a classe que contem o metodo equivalente a `main` e execute como uma aplicacao Java.

## Tecnologias

- Java
- Eclipse IDE

> Projetos de estudo com foco nos conceitos basicos de POO; são exercícios de aprendizagem.
