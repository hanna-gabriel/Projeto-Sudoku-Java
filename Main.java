
package Sudoku;

import java.util.Scanner;

public class Main {
    

    private static void loop(Game game, Scanner sc) {
        System.out.println("Bem-vindo ao Sudoku! Digite 'ajuda' para comandos.");
        System.out.print(game.board.render());

        while (true) {
            System.out.print("> ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            String cmd = parts[0].toLowerCase();

            try {
                switch (cmd) {
                    case "ajuda":
                        System.out.println("Comandos:");
                        System.out.println("  set x y v    -> coloca valor v na célula (x,y)");
                        System.out.println("  limpar x y   -> limpa célula (x,y)");
                        System.out.println("  candidatos x y -> mostra candidatos possíveis");
                        System.out.println("  validar      -> verifica conflitos");
                        System.out.println("  desfazer     -> desfaz última jogada");
                        System.out.println("  refazer      -> refaz jogada desfeita");
                        System.out.println("  resolver     -> resolve automaticamente");
                        System.out.println("  sair         -> encerra o jogo");
                        break;

                    case "set": {
                        if (parts.length != 4) {
                            System.out.println("Uso: set x y v");
                            break;
                        }
                        int x = Integer.parseInt(parts[1]);
                        int y = Integer.parseInt(parts[2]);
                        int v = Integer.parseInt(parts[3]);
                        int r = y, c = x;
                        if (!game.board.inBounds(r, c)) {
                            System.out.println("Coordenadas fora (0..8).");
                            break;
                        }
                        if (game.board.isFixed(r, c)) {
                            System.out.println("Célula fixa; não pode alterar.");
                            break;
                        }
                        game.pushUndo();
                        game.board.set(r, c, v);
                        System.out.print(game.board.render());
                        if (game.board.isComplete()) {
                            System.out.println("Parabéns! Você completou o Sudoku! 🎉");
                            return;
                        }
                        break;
                    }

                    case "limpar": {
                        if (parts.length != 3) {
                            System.out.println("Uso: limpar x y");
                            break;
                        }
                        int x = Integer.parseInt(parts[1]);
                        int y = Integer.parseInt(parts[2]);
                        int r = y, c = x;
                        if (!game.board.inBounds(r, c)) {
                            System.out.println("Coordenadas fora (0..8).");
                            break;
                        }
                        if (game.board.isFixed(r, c)) {
                            System.out.println("Célula fixa; não pode limpar.");
                            break;
                        }
                        game.pushUndo();
                        game.board.clear(r, c);
                        System.out.print(game.board.render());
                        break;
                    }

                    case "candidatos": {
                        if (parts.length != 3) {
                            System.out.println("Uso: candidatos x y");
                            break;
                        }
                        int x = Integer.parseInt(parts[1]);
                        int y = Integer.parseInt(parts[2]);
                        int r = y, c = x;
                        if (!game.board.inBounds(r, c)) {
                            System.out.println("Coordenadas fora (0..8).");
                            break;
                        }
                        if (!game.board.isEmpty(r, c)) {
                            System.out.println("A célula não está vazia.");
                            break;
                        }
                        System.out.println("Candidatos: " + game.board.candidates(r, c));
                        break;
                    }

                    case "validar": {
                        System.out.println(game.board.isFullyValid() ?
                                "Sem conflitos." : "Existem conflitos (linha/coluna/box).");
                        break;
                    }

                    case "desfazer": {
                        if (game.doUndo()) System.out.print(game.board.render());
                        else System.out.println("Nada para desfazer.");
                        break;
                    }

                    case "refazer": {
                        if (game.doRedo()) System.out.print(game.board.render());
                        else System.out.println("Nada para refazer.");
                        break;
                    }

                    case "resolver": {
                        Board copy = game.board.clone();
                        if (!copy.isFullyValid()) {
                            System.out.println("Estado atual inválido; não é possível resolver.");
                            break;
                        }
                        boolean ok = Solver.solve(copy);
                        if (!ok) {
                            System.out.println("Sem solução encontrada (cheque as entradas).");
                        } else {
                            System.out.println("Solução:\n" + copy.render());
                        }
                        break;
                    }

                    case "sair":
                        System.out.println("Até mais!");
                        return;

                    default:
                        System.out.println("Comando desconhecido. Digite 'ajuda'.");
                }
            } catch (NumberFormatException nfe) {
                System.out.println("Valores numéricos inválidos.");
            } catch (Exception ex) {
                System.out.println("Erro: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Game game = new Game();
        loadFromArgs(game.board, args);
        try (Scanner sc = new Scanner(System.in)) {
            loop(game, sc);
        }
    }

    private static void loadFromArgs(Board board, String[] args) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
    
        
    
    

