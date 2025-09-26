package br.mack.labirinto.app;

import br.mack.labirinto.core.Board;
import br.mack.labirinto.core.Position;
import br.mack.labirinto.core.RNG;
import br.mack.labirinto.io.CLI;
import br.mack.labirinto.io.MapLoader;
import br.mack.labirinto.io.MapLoader.MapData;
import br.mack.labirinto.model.Inventory;
import br.mack.labirinto.model.ScoreEntry;
import br.mack.labirinto.model.Scoreboard;
import br.mack.labirinto.ds.ListaLigadaSimples;

import java.nio.file.Path;

public class Game {
    public static void main(String[] args) throws Exception {
        // defaults
        String mapPath = "./mapas/map1.txt";
        int seed = 1;
        String player = "Player";

        for (String a : args) {
            if (a.startsWith("--map=")) mapPath = a.substring("--map=".length());
            else if (a.startsWith("--seed=")) {
                try { seed = Integer.parseInt(a.substring("--seed=".length())); }
                catch (NumberFormatException ignored) {}
            } else if (a.startsWith("--player=")) player = a.substring("--player=".length()).replaceAll("^\"|\"$", "");
        }

        MapData md = MapLoader.load(mapPath);
        Board board = new Board(md.board, md.startPosition);
        Inventory inv = new Inventory(md.stackCapacity);
        RNG rng = new RNG(seed);
        ListaLigadaSimples<String> trapsLog = new ListaLigadaSimples<>();

        int score = 0;
        boolean finished = false;

        // load scoreboard from file (persistência)
        Scoreboard scoreboard = new Scoreboard(64);
        try {
            scoreboard.loadFromCsv(Path.of("ranking.csv"));
        } catch (Exception e) {
            // sem ranking existente ok
        }

        System.out.println("Digite o comando (W/A/S/D ou Q para sair):");

        while (!finished) {
            System.out.println();
            board.render();
            System.out.println("Player: " + player + " | Score: " + score + " | Keys (top -> bottom): " + inv);
            System.out.println("Digite o comando (W/A/S/D ou Q): ");
            char cmd = CLI.getCommand();
            if (cmd == 'Q' || cmd == 'q') {
                System.out.println("Saindo do jogo...");
                break;
            }
            Position current = board.getPlayerPos();
            Position next = board.move(current, cmd);

            if (!board.inBounds(next)) {
                System.out.println("Movimento inválido (fora do tabuleiro).");
                continue;
            }

            char cell = board.getCell(next);
            if (cell == '#') {
                System.out.println("Bateu na parede.");
                continue;
            }

            // custo de movimento
            score -= 1;

            if (cell == '.' || cell == 'S') {
                board.updatePlayerPos(next);
            } else if (cell >= 'a' && cell <= 'z') { // chave
                boolean added = inv.addKey(cell);
                if (added) {
                    System.out.println("Pegou chave '" + cell + "'.");
                    board.setCell(next, '.');
                    board.updatePlayerPos(next);
                } else {
                    System.out.println("Inventário cheio. Não pegou a chave '" + cell + "'.");
                    // permite andar mesmo sem pegar
                    board.updatePlayerPos(next);
                }
            } else if (cell >= 'A' && cell <= 'Z') { // porta
                boolean opened = inv.openDoor(cell);
                if (opened) {
                    System.out.println("Porta '" + cell + "' aberta (LIFO). +15 pontos.");
                    score += 15;
                    board.setCell(next, '.');
                    board.updatePlayerPos(next);
                } else {
                    System.out.println("Porta '" + cell + "' não abriu (chave topo diferente).");
                    // não entra na casa.
                }
            } else if (cell == '$') { // tesouro
                int val = rng.nextIntInclusive(10, 50) + ((next.row + next.col) % 5);
                System.out.println("Achou tesouro! +" + val + " pontos.");
                score += val;
                board.setCell(next, '.');
                board.updatePlayerPos(next);
            } else if (cell == 'T') { // armadilha
                System.out.println("Caiu em armadilha! -20 pontos. Registrando no log.");
                score -= 20;
                trapsLog.addLast("Trap at " + next.row + "," + next.col);
                board.setCell(next, '.');
                board.updatePlayerPos(next);
            } else if (cell == 'E') { // saída
                System.out.println("Chegou à saída!");
                board.updatePlayerPos(next);
                score += 100;
                int unusedKeys = inv.size();
                score += 5 * unusedKeys;
                System.out.println("Bônus por chaves não usadas: " + (5 * unusedKeys));
                finished = true;
            } else {
                System.out.println("Símbolo desconhecido: " + cell);
            }
        }

        System.out.println("Pontuação final: " + score);

        // persistir no ranking
        scoreboard.addScore(new ScoreEntry(player, score));
        scoreboard.sortByScore(); // ordena decrescente
        try {
            scoreboard.saveToCsv(Path.of("ranking.csv"));
        } catch (Exception e) {
            System.out.println("Não foi possível salvar ranking: " + e.getMessage());
        }

        // exibir top 10
        System.out.println();
        scoreboard.printTop(10);

        // busca binária por nome de exemplo (ordenar por nome e buscar)
        ScoreEntry[] arr = scoreboard.getArrayCopy();
        int n = scoreboard.size();
        // ordena por nome para demonstrar busca binária (alfabético crescente)
        scoreboard.sortByName();
        int idx = scoreboard.binarySearchByName(player);
        if (idx >= 0) {
            System.out.println("Busca binária: jogador '" + player + "' encontrado: " + scoreboard.getArrayCopy()[idx]);
        } else {
            System.out.println("Busca binária: jogador '" + player + "' não encontrado.");
        }

        // imprimir log de armadilhas
        if (!trapsLog.isEmpty()) {
            System.out.println("Log de armadilhas: " + trapsLog.toString());
        }
    }
}
