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
 * PLAYER
 * - name: String
 * - hand: List<Card>
 * - score: int
 *
 * + playCard(card: Card): void
 * + drawCard(deck: Deck): void
 * + hasPlayableCard(topCard: Card): boolean
 */

public class Player {
    private String name;
    private List<Card> hand;
    private int score;

    // For console interaction
    private Scanner scanner = new Scanner(System.in);

    public Player(String name) {
        this.name = name;
        this.hand = new ArrayList<>();
        this.score = 0;
    }

    public String getName() { return name; }
    public List<Card> getHand() { return hand; }
    public int getScore() { return score; }
    public void addScore(int s) { score += s; }

    public void drawCard(Deck deck) {
        Card c = deck.draw();
        if (c != null) hand.add(c);
    }

    /**
     * Attempt to play a card from hand. For console UI, shows options.
     * Returns the Card played, or null if player drew or passed.
     */
    public Card playTurnInteractively(Deck deck, Card topCard) {
        System.out.println("\n" + name + "'s turn. Top card: " + topCard);
        printHand();
        if (!hasPlayableCard(topCard)) {
            System.out.println("No playable card. Auto-draw 1 card.");
            drawCard(deck);
            // If drawn card is playable, allow immediate play (common rule). We'll allow it.
            Card drawn = hand.get(hand.size() - 1);
            if (drawn.matches(topCard)) {
                System.out.println("Drew playable card: " + drawn + ". Playing it.");
                hand.remove(drawn);
                return drawn;
            } else {
                System.out.println("Drew: " + drawn + ". Turn ends.");
                return null;
            }
        } else {
            // choose card index to play
            while (true) {
                System.out.print("Enter index of card to play (1-" + hand.size() + ") or 0 to draw: ");
                String in = scanner.nextLine();
                int choice;
                try {
                    choice = Integer.parseInt(in.trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input.");
                    continue;
                }
                if (choice == 0) {
                    drawCard(deck);
                    Card drawn = hand.get(hand.size() - 1);
                    System.out.println("Drew: " + drawn);
                    if (drawn.matches(topCard)) {
                        System.out.println("Playing drawn card.");
                        hand.remove(drawn);
                        return drawn;
                    } else {
                        return null;
                    }
                } else if (choice >= 1 && choice <= hand.size()) {
                    Card selected = hand.get(choice - 1);
                    if (selected.matches(topCard)) {
                        hand.remove(selected);
                        return selected;
                    } else {
                        System.out.println("Selected card cannot be played on top of " + topCard);
                    }
                } else {
                    System.out.println("Index out of range.");
                }
            }
        }
    }

    public boolean hasPlayableCard(Card topCard) {
        for (Card c : hand) {
            if (c.matches(topCard)) return true;
        }
        return false;
    }

    public void printHand() {
        System.out.println("Hand:");
        for (int i = 0; i < hand.size(); i++) {
            System.out.println((i + 1) + ": " + hand.get(i));
        }
    }

    public boolean hasNoCards() {
        return hand.isEmpty();
    }
}