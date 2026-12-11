# 🏀 Simulador de Nota de Jogador de Basquete (Estilo SofaScore)



Projeto desenvolvido em **Java** com foco na aplicação prática dos pilares da **Programação Orientada a Objetos (POO)**. O sistema simula a avaliação de desempenho de jogadores da NBA em partidas individuais (escala de `3.0` a `10.0`), registrando o histórico de jogos e calculando automaticamente as médias acumuladas da temporada.



---



## 🎯 Conceitos de POO Aplicados



* **Interface (`Avaliavel`):** Define o contrato obrigatório `calcularNota(Partida partida)`, garantindo que qualquer tipo de jogador saiba calcular sua própria pontuação de desempenho.

* **Classe Abstrata (`Jogador`):** Centraliza os atributos comuns (`nome` e `historicoPartidas`), o fluxo de registro de jogos e os métodos de cálculo das médias da temporada, evitando repetição de código.

* **Herança e Polimorfismo (`Armador`, `Ala`, `Pivo`):** Subclasses que estendem `Jogador` e sobrescrevem o método `calcularNota()`, aplicando multiplicadores específicos para refletir o impacto esperado de cada posição em quadra.

* **Composição (`Partida`):** Representa as estatísticas individuais de cada jogo registrado no histórico do atleta (relação `1` para `0..*`).



---



## 📐 Arquitetura e Diagrama UML



A estrutura de classes, assinaturas de métodos e relacionamentos do projeto pode ser consultada no diagrama completo:



👉 **[Visualizar Diagrama de Classes UML (PDF)](./docs/diagrama_uml_simulador_nba.pdf)**



> *(Nota: Caso salve o PDF na raiz do repositório em vez da pasta `docs/`, ajuste o caminho do link acima para `./diagrama_uml_simulador_nba.pdf`)*



### Estrutura de Pastas



```text

src/

├── model/

│   ├── Avaliavel.java    # Interface com o contrato de avaliação

│   ├── Jogador.java      # Classe abstrata com histórico e médias da temporada

│   ├── Armador.java      # Especialização com pesos para criação e perímetro

│   ├── Ala.java          # Especialização com pesos equilibrados

│   ├── Pivo.java         # Especialização com pesos para garrafão e proteção de aro

│   └── Partida.java      # Estatísticas brutas e nota individual do jogo

└── Main.java             # Interface de execução e testes via console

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



### 3. Conversão para Escala SofaScore



```text

Nota = max(3.0, min(10.0, 6.5 + ((Base - 12.0) / 10.0)))

```



---



## 🚀 Como Executar



1. Clone o repositório:



```bash

git clone https://github.com/seu-usuario/seu-repositorio.git

```



2. Abra o projeto na sua IDE Java de preferência (VS Code, IntelliJ ou Eclipse).

3. Compile e execute a classe `Main.java` para cadastrar um jogador, registrar partidas e consultar as médias da temporada.