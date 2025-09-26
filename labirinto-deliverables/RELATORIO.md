# Relatório do Projeto — Labirinto (LIFO)

**Resumo das decisões**
- Estratégia de busca: Depth-First Search (LIFO) implementada via `Stack` personalizada em `br.mack.labirinto.ds.Stack`.
- Estruturas principais:
  - `Board` — representação do mapa como matriz de caracteres.
  - `Position` — par (linha, coluna).
  - `Stack` / `Node` / `ListaLigadaSimples` — estrutura de dados ligada usada para a pilha.
  - `MapLoader` — responsável por ler arquivos de mapa em `mapas/`.
  - `CLI` — interface de linha de comando para jogar/testar.
- Decisão de projeto: implementar stack própria para demonstrar manipulação de memória (alocação de nós, push/pop).

**Pseudocódigo (algoritmo principal — busca LIFO/DFS)**
```
procedure DFS_LIFO(board, start, goal):
    stack = new Stack()
    visited = new boolean[board.rows][board.cols]
    stack.push(start)
    while not stack.isEmpty():
        current = stack.pop()
        if current == goal:
            return SOLUTION_PATH  // path reconstruction (se implementada)
        if visited[current.row][current.col]:
            continue
        visited[current.row][current.col] = true
        for each neighbor in neighbors(current):
            if isWalkable(neighbor) and not visited[neighbor.row][neighbor.col]:
                stack.push(neighbor)
    return NO_SOLUTION
```

**Pseudocódigo (Stack simples)**
```
class Node:
    value
    next

class Stack:
    top = null

    method push(x):
        node = new Node(x)
        node.next = top
        top = node

    method pop():
        if top == null: throw EmptyStackException
        value = top.value
        top = top.next
        return value

    method isEmpty():
        return top == null
```

**Complexidade (Big‑O)**
- Carregamento do mapa (`MapLoader`): O(R * C) onde R = linhas, C = colunas (leitura de cada caractere).
- DFS usando pilha:
  - Tempo: O(V + E) ~ O(R * C) (cada célula visitada no máximo uma vez; arestas ~ constantes por célula).
  - Espaço: O(V) para `visited` e `stack` no pior caso O(R * C).
- Operações da `Stack`: `push` e `pop` O(1) amortizado.
- Outras operações:
  - Ordenações ou utilitários (em `Sorts`): dependerá do método; tipicamente O(n log n) para ordenação comparativa.

