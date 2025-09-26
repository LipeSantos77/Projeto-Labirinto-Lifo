# Labirinto-LIFO

Entrega do projeto: Labirinto (estratégia LIFO / Stack)

## Conteúdo
- `src/` - código-fonte em Java.
- `mapas/` - arquivos de mapa (`map1.txt`, `map2.tx2`, `map3.txt`).
- `ranking.csv` - arquivo de pontuações.
- `README.md` - este arquivo.
- `RELATORIO.md` - relatório com decisões, pseudocódigos e análise de complexidade.

## Como compilar e executar (linha de comando)
1. Assegure que você tem JDK 11+ instalado e variável `JAVA_HOME` configurada.
2. No terminal, posicione na pasta do projeto:
```bash
cd /mnt/data/labirinto_project/labirinto-lifo
```
3. Compilar:
```bash
javac -d out $(find src -name "*.java")
```
4. Executar (exemplo usando CLI):
```bash
java -cp out br.mack.labirinto.app.Game
```
5. Para carregar mapas, use os arquivos em `mapas/`. Ex.: `map1.txt`.

## Gerar Javadoc
Existe um script de exemplo:
```bash
./generate_javadoc.sh
```
Ele gera a pasta `doc/` com Javadoc. Recomenda-se adicionar comentários `/** ... */` acima de cada classe e método com descrição, parâmetros e `@return`.

### Exemplo de comentário Javadoc
```java
/**
 * Representa a grade do labirinto.
 * Cada célula pode ser parede, chão, início ou saída.
 */
public class Board {
    /**
     * Carrega um mapa a partir de um arquivo.
     * @param path caminho do arquivo de mapa
     * @throws IOException em caso de falha na leitura
     */
    public void load(String path) { ... }
}
```

