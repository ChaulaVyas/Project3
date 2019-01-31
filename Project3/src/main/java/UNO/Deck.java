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
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * DECK
 * - cards: List<Card>
 *
 * + draw(): Card
 * + shuffle(): void
 * + isEmpty(): boolean
 */

public class Deck {
    private List<Card> cards;
    private Random rand = new Random();

    public Deck() {
        cards = new ArrayList<>();
        initializeStandardUnoDeck();
        shuffle();
    }

    private void initializeStandardUnoDeck() {
        // Standard simplified UNO deck:
        // For each color, numbers 0-9 (one 0, two of 1-9); for brevity create 1 of each number and include some special cards.
        for (color c : new color[]{color.RED, color.GREEN, color.BLUE, color.YELLOW}) {
            // numbers 0-9 one each (simplified)
            for (int i = 0; i <= 9; i++) {
                cards.add(new Card(c, i));
            }
            // add some special cards for each color
            cards.add(new SpecialCard(c, Effect.SKIP));
            cards.add(new SpecialCard(c, Effect.REVERSE));
            cards.add(new SpecialCard(c, Effect.DRAW_TWO));
            // (we add one of each per color for simplicity)
        }
        // Add wild cards (color WILD)
        for (int i = 0; i < 4; i++) {
            cards.add(new SpecialCard(color.WILD, Effect.WILD));
            cards.add(new SpecialCard(color.WILD, Effect.WILD_DRAW_FOUR));
        }
    }

    public void shuffle() {
        Collections.shuffle(cards, rand);
    }

    public Card draw() {
        if (cards.isEmpty()) return null;
        return cards.remove(cards.size() - 1);
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public void addAll(List<Card> moreCards) {
        cards.addAll(moreCards);
    }

    public int size() {
        return cards.size();
    }
}