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

/**
 * DISCARD PILE
 * - pile: List<Card>
 *
 * + addCard(card: Card): void
 * + getTopCard(): Card
 */

public class DiscardPile {
    private List<Card> pile = new ArrayList<>();

    public void addCard(Card card) {
        pile.add(card);
    }

    public Card getTopCard() {
        if (pile.isEmpty()) return null;
        return pile.get(pile.size() - 1);
    }

    /**
     * Remove all but the top card and return those removed (used to reshuffle into deck).
     */
    public List<Card> removeAllExceptTop() {
        List<Card> toReturn = new ArrayList<>();
        if (pile.size() <= 1) return toReturn;
        // take everything except last
        for (int i = 0; i < pile.size() - 1; i++) {
            toReturn.add(pile.get(i));
        }
        // keep only last
        Card top = pile.get(pile.size() - 1);
        pile.clear();
        pile.add(top);
        return toReturn;
    }

    public int size() {
        return pile.size();
    }
}
