/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UNO;

/**
 *
 * @author ChaulaDevi
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * GAME
 * - players: List<Player>
 * - deck: Deck
 * - discardPile: DiscardPile
 * - currentPlayerIndex: int
 *
 * + start(): void
 * + nextTurn(): void
 * + end(): void
 *
 * Plus helper methods to implement effects: skipNext, reverseOrder, drawToNext, chooseColorForWild, etc.
 */

public class Game {
    private List<Player> players = new ArrayList<>();
    private Deck deck;
    private DiscardPile discardPile;
    private int currentPlayerIndex = 0;
    private boolean clockwise = true;
    private Scanner scanner = new Scanner(System.in);

    public Game(List<Player> players) {
        this.players.addAll(players);
        this.deck = new Deck();
        this.discardPile = new DiscardPile();
    }

    public void start() {
        // deal 7 cards to each player
        for (int i = 0; i < 7; i++) {
            for (Player p : players) {
                p.drawCard(deck);
            }
        }
        // put one card into discard pile as starter
        Card starter = deck.draw();
        if (starter == null) throw new IllegalStateException("Deck empty at start!");
        discardPile.addCard(starter);

        System.out.println("Game started. Starter card: " + starter);
        // If starter is special, apply its effect now (common UNO rules)
        if (starter instanceof SpecialCard) {
            ((SpecialCard) starter).applyEffect(this);
        }

        // main loop
        while (!isGameEnded()) {
            nextTurn();
        }

        end();
    }

    public void nextTurn() {
        Player current = players.get(currentPlayerIndex);
        Card top = discardPile.getTopCard();
        Card played = current.playTurnInteractively(deck, top);

        // reshuffle if deck empty
        if (deck.isEmpty()) {
            reshuffleFromDiscard();
        }

        if (played != null) {
            discardPile.addCard(played);
            System.out.println(current.getName() + " played " + played);

            // if special card, apply
            if (played instanceof SpecialCard) {
                ((SpecialCard) played).applyEffect(this);
            }
        } else {
            // no card played; turn ended (maybe drew)
        }

        // advance to next player normally if not skipped or otherwise modified by effect handlers
        advanceToNextPlayer();
    }

    private void advanceToNextPlayer() {
        if (clockwise) {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        } else {
            currentPlayerIndex = (currentPlayerIndex - 1 + players.size()) % players.size();
        }
    }

    public void skipNext() {
        System.out.println("Effect: SKIP next player.");
        // skip means we advance again one extra step
        advanceToNextPlayer();
    }

    public void reverseOrder() {
        System.out.println("Effect: REVERSE direction.");
        clockwise = !clockwise;
        // In 2-player games, reverse acts like skip. We'll implement that:
        if (players.size() == 2) {
            System.out.println("2-player reverse acts like skip; advancing to next player.");
            advanceToNextPlayer();
        }
    }

    public void drawToNext(int count) {
        int nextIndex = getNextIndex();
        Player next = players.get(nextIndex);
        System.out.println("Effect: DRAW " + count + " to " + next.getName());
        for (int i = 0; i < count; i++) {
            if (deck.isEmpty()) reshuffleFromDiscard();
            Card c = deck.draw();
            if (c != null) next.getHand().add(c);
        }
    }

    public void chooseColorForWild() {
        System.out.println("Choose color for WILD (RED/GREEN/BLUE/YELLOW): ");
        while (true) {
            String in = scanner.nextLine().trim().toUpperCase();
            try {
                color Color = color.valueOf(in);
                // set the top card's color if it's a special wild
                Card top = discardPile.getTopCard();
                if (top instanceof SpecialCard) {
                    ((SpecialCard) top).color = Color; // access protected field (same package)
                } else {
                    // if somehow not, we add a special marker card
                }
                System.out.println("Wild color set to " + Color);
                break;
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid color. Try again.");
            }
        }
    }

    private int getNextIndex() {
        if (clockwise) {
            return (currentPlayerIndex + 1) % players.size();
        } else {
            return (currentPlayerIndex - 1 + players.size()) % players.size();
        }
    }

    private void reshuffleFromDiscard() {
        System.out.println("Reshuffling discard pile into deck...");
        List<Card> toShuffle = discardPile.removeAllExceptTop();
        deck.addAll(toShuffle);
        deck.shuffle();
    }

    public boolean isGameEnded() {
        // per your rule: game ends when all players have no cards
        for (Player p : players) {
            if (!p.hasNoCards()) return false;
        }
        return true;
    }

    public void end() {
        System.out.println("\nGame ended. All players have no cards.");
        System.out.println("Final hands and scores (if any):");
        for (Player p : players) {
            System.out.println(p.getName() + " has " + p.getHand().size() + " cards left.");
        }
    }
}
