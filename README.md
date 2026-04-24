# ♟️ Chess System - Projeto de Xadrez em Java

Este projeto é uma implementação completa de um jogo de xadrez em Java, desenvolvido com foco em **orientação a objetos**, **boas práticas de design** e **separação de responsabilidades em camadas**.

A aplicação simula uma partida de xadrez tradicional, incluindo regras como **check**, **checkmate**, **en passant** e **promoção de peão**.

---

## 📌 Objetivos do Projeto

* Praticar conceitos avançados de **POO (Programação Orientada a Objetos)**
* Aplicar princípios como **encapsulamento, herança e polimorfismo**
* Estruturar um sistema em **camadas bem definidas**
* Simular regras reais do xadrez de forma robusta

---

## 🧱 Arquitetura do Sistema

O projeto está dividido em duas principais camadas:

### 🔹 Chess Layer (Regra de Negócio)

Responsável pela lógica do jogo e regras do xadrez.

Principais classes:

* `ChessMatch` → controla o fluxo da partida
* `ChessPiece` → classe base para peças de xadrez
* `King`, `Queen`, `Rook`, `Bishop`, `Knight`, `Pawn` → peças específicas
* `ChessPosition` → representa posições no formato do xadrez (ex: e4)
* `Color` → enumeração das cores (WHITE / BLACK)
* `ChessException` → exceções específicas da regra de xadrez

---

### 🔹 Board Layer (Infraestrutura do Tabuleiro)

Responsável pela estrutura genérica do tabuleiro.

Principais classes:

* `Board` → representa o tabuleiro (linhas e colunas)
* `Piece` → classe genérica de peça
* `Position` → posição baseada em matriz (row/column)
* `BoardException` → exceções relacionadas ao tabuleiro

---

## 🧠 Principais Conceitos Aplicados

### ✔️ Herança

```java
ChessPiece extends Piece
```

### ✔️ Polimorfismo

Cada peça implementa seu próprio comportamento de movimento:

```java
public boolean[][] possibleMoves();
```

### ✔️ Encapsulamento

Regras de movimentação e validações ficam dentro das classes corretas.

### ✔️ Camadas (Separation of Concerns)

* Regras de negócio isoladas da estrutura do tabuleiro
* Facilita manutenção e evolução

---

## ♟️ Funcionalidades Implementadas

* Movimentação completa das peças
* Validação de jogadas
* Detecção de **check**
* Detecção de **checkmate**
* Movimento especial **en passant**
* **Promoção de peão**
* Controle de turnos
* Validação de jogadas inválidas

---

## 🔄 Fluxo de Jogo

1. O jogador escolhe uma peça
2. O sistema valida os movimentos possíveis
3. O jogador executa o movimento
4. O sistema:

   * Atualiza o tabuleiro
   * Verifica **check/checkmate**
   * Alterna o turno

---

## 🧩 Estrutura de Classes (Resumo)

```
ChessMatch
 ├── Board
 │    └── Piece
 │         └── ChessPiece
 │              ├── King
 │              ├── Queen
 │              ├── Rook
 │              ├── Bishop
 │              ├── Knight
 │              └── Pawn
 ├── ChessPosition
 └── Color
```

---

## 🚀 Como Executar

### Pré-requisitos

* Java 8+

### Passos

```bash
# Clone o repositório
git clone <url-do-repo>

# Acesse a pasta
cd chess-system

# Compile
javac application/Program.java

# Execute
java application.Program
```

---

## 🧪 Possíveis Melhorias

* Interface gráfica (JavaFX ou Swing)
* API REST para multiplayer
* Persistência de partidas
* IA para jogar contra o computador
* Testes automatizados (JUnit)

---

## 📚 Aprendizados

Este projeto é excelente para consolidar:

* Modelagem orientada a objetos
* Design de sistemas
* Regras complexas de domínio
* Organização de código em camadas

---

## 👨‍💻 Autor

Desenvolvido com base no curso de Java do **Nelio Alves**, adaptado e expandido para fins de estudo e prática.

---
<img width="1592" height="1701" alt="chess-system-design" src="https://github.com/user-attachments/assets/d69b2328-6e6d-4eb2-8786-9bd51c6a9c66" />

