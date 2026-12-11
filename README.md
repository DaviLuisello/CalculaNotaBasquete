```txt

# 🏀 Simulador de Nota de Jogador de Basquete (Estilo SofaScore)



Projeto desenvolvido em **Java** com foco na aplicação prática dos pilares da **Programação Orientada a Objetos (POO)**. O sistema simula a avaliação de desempenho de jogadores da NBA em partidas individuais (escala de `3.0` a `10.0`), registrando o histórico de jogos em formato *box score*, atribuindo selos de atuação e calculando automaticamente as médias acumuladas da temporada.



---



## 🎯 Conceitos de POO Aplicados



* **Interface (`Avaliavel`):** Define o contrato obrigatório `calcularNota(Partida partida)`, garantindo que qualquer tipo de jogador saiba calcular sua própria pontuação de desempenho.

* **Classe Abstrata (`Jogador`):** Centraliza os atributos comuns (`nome` e `historicoPartidas`), o fluxo de registro de jogos e os 8 métodos de cálculo das médias da temporada, evitando repetição de código.

* **Herança e Polimorfismo (`Armador`, `Ala`, `Pivo`):** Subclasses que estendem `Jogador` e sobrescrevem o método `calcularNota()`, aplicando multiplicadores específicos para refletir o impacto esperado de cada posição em quadra.

* **Composição (`Partida`):** Representa as estatísticas individuais de cada jogo registrado no histórico do atleta (relação `1` para `0..*`).

* **Dependência (`Main`):** Ponto de entrada via console responsável pelo cadastro polimórfico do atleta, validação de entradas, exibição da tabela de *box score* e atribuição dos selos de desempenho.



---



## 📐 Arquitetura e Diagrama UML



A estrutura final de classes, assinaturas de métodos e relacionamentos do projeto pode ser consultada no diagrama completo:



👉 O diagrama de classes completo está disponível na pasta `docs/diagrama_uml_simulador_nba.pdf` deste repositório.


### Estrutura de Pastas



```text

src/

└── model/

    ├── Avaliavel.java    # Interface com o contrato de avaliação

    ├── Jogador.java      # Classe abstrata com histórico e 8 médias da temporada

    ├── Armador.java      # Especialização com pesos para criação e perímetro

    ├── Ala.java          # Especialização com pesos equilibrados

    ├── Pivo.java         # Especialização com pesos para garrafão e proteção de aro

    ├── Partida.java      # Estatísticas brutas, aproveitamento (FG%) e nota do jogo

    └── Main.java         # Menu interativo, tabela box score e selos de atuação

```



---



## 📊 Lógica de Cálculo da Nota



O cálculo adapta métricas de eficiência da NBA (*EFF* e *Game Score*) para a escala de **3.0 a 10.0**, tendo **6.5** como nota de atuação neutra/mediana.



### 1. Pontuação Base de Eficiência



```text

Base = (Pts * P1) + (Reb * P2) + (Ast * P3) + (Roubos * P4) + (Tocos * P5) - (Erros de Arremesso * 0.7) - (Turnovers * 1.0)

```



### 2. Pesos por Posição



| Estatística | Armador (`Armador`) | Ala (`Ala`) | Pivô (`Pivo`) |

| :--- | :---: | :---: | :---: |

| **Pontos (`P1`)** | `1.0` | `1.1` | `1.0` |

| **Rebotes (`P2`)** | `0.8` | `1.1` | `1.4` |

| **Assistências (`P3`)** | `1.5` | `1.1` | `0.8` |

| **Roubos de Bola (`P4`)** | `1.8` | `1.5` | `1.0` |

| **Tocos (`P5`)** | `0.8` | `1.3` | `1.8` |



### 3. Conversão para Escala SofaScore e Selos de Atuação



```text

Nota = max(3.0, min(10.0, 6.5 + ((Base - 12.0) / 10.0)))

```



* **`>= 9.0`:** `[ATUAÇÃO DE GALA]`

* **`>= 7.5`:** `[DESTAQUE]`

* **`>= 6.5`:** `[NA MÉDIA]`

* **`< 6.5`:** `[ABAIXO DO ESPERADO]`



---



## 🚀 Como Executar



1. Clone o repositório:



```bash

git clone https://github.com/seu-usuario/seu-repositorio.git

```



2. Abra o projeto na sua IDE Java de preferência (VS Code, IntelliJ ou Eclipse).

3. Compile e execute a classe `model.Main` para cadastrar um jogador, registrar partidas e consultar o *box score* e as médias da temporada.```

## Autor

**Davi Luisello Leão Dias Vianna**  
Estudante de Engenharia de Software na Universidade de Brasília (UnB — FCTE)

* **LinkedIn:** [linkedin.com/in/davi-luisello-77a7093a9](https://www.linkedin.com/in/davi-luisello-77a7093a9/)
* **GitHub:** [github.com/DaviLuisello](https://github.com/DaviLuisello)
* **E-mail:** davileaovianna@gmail.com