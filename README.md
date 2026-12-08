# SENAI RJ – Programador Back-End

Repositório com os códigos, exercícios e atividades que fiz no curso **Programador Back-End** do **Firjan SENAI RJ** (turma da noite, 180 h, 50% EAD), de outubro a dezembro de 2026.

> **Status:** em andamento. Atualizo o repositório conforme as aulas avançam (término previsto: 17/12/2026).

Os exercícios foram propostos pelo SENAI RJ. Os códigos e as respostas são de minha autoria.

## 📚 Unidades do curso

| Unidade curricular | Sigla | Carga horária | Período | Tecnologias |
|---|---|---|---|---|
| Lógica de Programação | LP | 28 h | 14/10 a 22/10/2026 | Python |
| Banco de Dados | BD | 32 h | 23/10 a 04/11/2026 | MySQL, SQL |
| Modelagem de Sistemas | MS | 16 h | 05/11 a 10/11/2026 | UML, requisitos |
| Programação Orientada a Objetos | POO | 28 h | 11/11 a 19/11/2026 | Python, Java |
| Desenvolvimento de API RESTful | DAR | 56 h | 23/11 a 10/12/2026 | HTTP, REST, Java, ORM |
| Integração de Competências Profissionais | ICP | 20 h | 11/12 a 17/12/2026 | em andamento |

O cronograma completo está em [`Cronograma.png`](Cronograma.png). Cada pasta `Aula NN` tem os arquivos daquela aula. Aulas sem arquivo entregue não aparecem na lista.

## 🧠 O que aprendi, aula por aula

### Lógica de Programação (Python)

| Aula | Tema | O que aprendi e pratiquei |
|---|---|---|
| [01](Aula%2001) | Entrada, saída e condicionais | `input` e `print`, variáveis, conversão de tipos (`int`, `float`), `if/else`, f-strings. Exercícios: altura mínima, temperatura da cidade e meta de pontos de um jogador. |
| [02](Aula%2002) | Operadores e repetição | Operadores relacionais (`==`, `!=`, `>`, `<`, `>=`, `<=`) e lógicos (`and`, `or`, `not`); laço `for` com `range`; média de notas com `if/elif/else` (aprovado, recuperação, reprovado). Adaptei o exercício para aceitar qualquer quantidade de notas. |
| [03](Aula%2003) | Listas | `append`, `sort`, `pop`, `insert`, `count`, `clear` e `len`. Exercício da "geladeira": cadastro, ordenação, remoção e busca de itens. |
| [04](Aula%2004) | Funções, matrizes e `while` | Funções com parâmetros e `return`; módulos próprios importados (`calculadora.py`, `Operacoes.py`); matrizes (listas de listas); `while` para validar senha e PIN e para menus com várias opções. |
| [05](Aula%2005) | Registros (dicionários) | Dicionários com chave e valor, listas de dicionários e cadastro de livros com menu, usando funções em um módulo separado (`funcoes.py`). |
| [06](Aula%2006) | Modelo Entidade-Relacionamento | Entidades, atributos e relacionamentos (MER) e fundamentos de banco de dados. |
| [07](Aula%2007) | Revisão de Lógica de Programação | Listas de listas, dicionários e `for` com `if/else` (notas e média 7), mais questões de pesquisa e interpretação de código. |

### Banco de Dados (MySQL)

| Aula | Tema | O que aprendi e pratiquei |
|---|---|---|
| [10](Aula%2010) | DDL | `CREATE DATABASE` e `CREATE TABLE`, chave primária com `AUTO_INCREMENT`, chave estrangeira, `NOT NULL`, `UNIQUE`; `ALTER TABLE` para adicionar, modificar e remover colunas e renomear tabela. Sistema **Biblioteca** (Autores, Livros, Leitores). |
| [11](Aula%2011) | DDL (continuação) | Mesmo sistema, agora até o fim do ciclo: `DROP TABLE` e `DROP DATABASE`. |
| [12](Aula%2012) | Junção de tabelas | `INNER JOIN`, `LEFT JOIN` e `RIGHT JOIN`, e a cláusula `ON` que cria o relacionamento. |
| [13](Aula%2013) | Atividade de SQL (20 questões) | Conceitos (modelagem conceitual, entidade, atributo e relacionamento), consultas com `JOIN` e agregação sobre um esquema de e-commerce (clientes, pedidos, produtos, itens e categorias) e noções de otimização. Inclui a base de exemplo `aula_mysql` e o modelo do Workbench. |
| [14](Aula%2014) | Avaliação prática | Consulta com `INNER JOIN`, `SUM` e `GROUP BY` (valor total por cliente), comparada com uma versão com subconsulta (gerada com apoio de IA). |

### Modelagem de Sistemas

| Aula | Tema | O que aprendi e pratiquei |
|---|---|---|
| [16](Aula%2016) | Introdução à modelagem e planejamento de projetos | Viabilidade técnica, requisitos funcionais e não funcionais e planejamento de projetos de software. Exercício de fixação. |
| [17](Aula%2017) | Atividade avaliativa: Sistema de Atendimento ao Cidadão | Levantamento de requisitos funcionais e não funcionais, atores, **diagrama de casos de uso (UML)**, fluxo principal de atendimento, riscos e soluções, comparação com um sistema real e proposta de uso de IA. |

O arquivo [`Pratica.py`](Pratica.py) tem minha proposta de modelagem para o mesmo sistema (escopo, requisitos, regras de negócio e UML).

### Programação Orientada a Objetos

| Aula | Tema | O que aprendi e pratiquei |
|---|---|---|
| [20](Aula%2020) | POO em Python | Classes, objetos, atributos, métodos, construtor `__init__` e `self`; classe em módulo separado; validação de entrada com `try/except` e `while`. Projeto de controle de consumo de combustível (km/l e meta). |
| [21](Aula%2021) | Herança em Python | Superclasse e subclasses para evitar repetição de código: Funcionário → Vendedor e Gerente (bonificação) e Jogador → Goleiro e Atacante. |
| [22](Aula%2022) | POO em Java | Classes abstratas (`abstract`), herança (`extends`), `super` e sobrescrita (`@Override`): Animal → Cachorro e Boi; Veículo → Carro Esportivo e Carro Elétrico. |
| [23](Aula%2023) | Encapsulamento e arquivos XML | Atributos `private` com getters e setters, `ArrayList<Aluno>`, `Scanner`, `do/while` e gravação e leitura de arquivo XML (`FileWriter` e `BufferedReader`). |
| [24](Aula%2024) | Leitura e análise de código | Explicação linha a linha de um programa que cadastra alunos e gera XML: imports, laços, objetos e tratamento de `IOException`. |
| [25](Aula%2025) | Herança e polimorfismo em Java | Lista do tipo da superclasse recebendo objetos das filhas: Animal → Cachorro e Gato; Figura → Círculo e Quadrado; Pessoa → Aluno gerando XML. |

### Desenvolvimento de API RESTful

| Aula | Tema | O que aprendi e pratiquei |
|---|---|---|
| [27](Aula%2027) | HTTP, métodos e REST | Como funciona a comunicação web (requisição e resposta), métodos HTTP, códigos de status e a arquitetura REST. Lista de exercícios. |
| [28](Aula%2028) | Atividade avaliativa: métodos HTTP | Uso de `GET`, `POST`, `PUT`, `PATCH` e `DELETE`; identificação de recursos, rotas e requisições. |
| [29](Aula%2029) | Atividade avaliativa 02: modelagem de uma API REST | Aplicação dos métodos HTTP na modelagem de uma API: rotas, endpoints e exemplos em JSON. |
| [30](Aula%2030) | Cadastro e login com XML (Java) | Sistema de cadastro e autenticação que grava um arquivo XML por usuário (DOM: `DocumentBuilder` e `Transformer`) e valida o login com expressão regular. |
| [31](Aula%2031) | Revisão teórica de back-end | HTTP e REST, métodos, rotas, endpoints e controllers, frameworks, Maven e Gradle, IoC e injeção de dependências, ORM, Swagger e OpenAPI, HTTP × HTTPS, autenticação, upload, e-mail, Git e códigos de status. |
| [32](Aula%2032) | ORM, JPA e Hibernate | Projeto Maven `cadastroAlunoORM`: classe mapeada como tabela (`@Entity`, `@Id`, `@GeneratedValue`), `EntityManager` e `persistence.xml` com banco H2. |
| [33](Aula%2033) | Injeção de dependência (Java) | Dependência recebida pelo construtor em vez de criada dentro da classe: Cantor e Microfone; `AlunoService` e `AlunoRepository`. |
| [34](Aula%2034) | Como as APIs são usadas em empresas reais | Pesquisa sobre o iFood: quais sistemas precisam se comunicar, como as APIs facilitam a integração e vantagens de usar APIs em vez de um sistema único. |

## 🛠️ Tecnologias e conceitos

- **Python:** entrada e saída, listas, dicionários, funções, módulos, POO e herança
- **Java:** POO, classes abstratas, herança, polimorfismo, encapsulamento, XML, injeção de dependência
- **SQL / MySQL:** DDL, `JOIN`s, agregação e subconsultas
- **Back-end:** HTTP, REST, ORM (JPA e Hibernate) e Maven
- **Modelagem:** requisitos, MER e diagrama de casos de uso (UML)
- **Ferramentas:** OnlineGDB, MySQL Workbench, IntelliJ IDEA, Visual Paradigm

## ▶️ Como executar

- **Python:** `python "Aula 02/aula 2 - atividade (minha).py"` (Python 3).
- **Java:** na pasta da aula, `javac *.java` e depois `java Main`. Os arquivos de algumas aulas (como a 33) usam `package org.example;` e precisam estar dentro dessa estrutura de pastas, ou podem ser testados no [OnlineGDB](https://www.onlinegdb.com/online_java_compiler).
- **SQL:** abra o `.sql` no MySQL Workbench e execute. O de `Aula 13` é um dump de MySQL 5.7.
- **Projeto Maven (`Aula 32/cadastroAlunoORM`):** abra no IntelliJ IDEA e deixe o Maven baixar as dependências. O `pom.xml` usa Java 25 e o banco H2, que roda na memória.

## 📂 Estrutura

```
.
├── Aula 01 … Aula 34/   # atividades e códigos de cada aula
├── Cronograma.png       # cronograma do curso
└── Pratica.py           # proposta de modelagem (Modelagem de Sistemas)
```

## 📫 Contato

José Vinícius Garcia Menezes · [LinkedIn](https://www.linkedin.com/in/jose-gmenezes/) · [GitHub](https://github.com/JoseVinGarcia)
