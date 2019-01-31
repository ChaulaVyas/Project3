/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UNO;

/**
 *
 * @author ChaulaDevi
 */
/**
 * CARD
 * - color: Color
 * - number: Integer (null for special)
 *
 * + matches(topCard: Card): boolean
 */

public class Card {
    protected color color;
    protected Integer number; // null means this is not a numeric card (use SpecialCard)

    public Card(color color, Integer number) {
        this.color = color;
        this.number = number;
    }

    public color getColor() {
        return color;
    }

    public Integer getNumber() {
        return number;
    }

    /**
     * A card matches the top card if:
     * - same color (except WILD), or
     * - same number (if both numeric), or
     * - this card is a wild (color == WILD) or topCard is wild
     */
    public boolean matches(Card topCard) {
        if (this instanceof SpecialCard || topCard instanceof SpecialCard) {
            // Special card matching rules:
            // wilds can be played anytime
            if (this.color == color.WILD) return true;
            if (topCard.getColor() == color.WILD) {
                // top card was wild; treat match by color or number if applicable
                if (this.color == topCard.getColor()) return true;
                if (this.number != null && topCard.getNumber() != null && this.number.equals(topCard.getNumber())) return true;
            }
            // otherwise, compare color or number
            if (this.color == topCard.getColor()) return true;
            if (this.number != null && topCard.getNumber() != null && this.number.equals(topCard.getNumber())) return true;
            return false;
        } else {
            // Both numeric cards
            if (this.color == color.WILD) return true;
            if (this.color == topCard.getColor()) return true;
            if (this.number != null && topCard.getNumber() != null && this.number.equals(topCard.getNumber())) return true;
            return false;
        }
    }

    @Override
    public String toString() {
        if (this instanceof SpecialCard) {
            SpecialCard s = (SpecialCard) this;
            return "[" + s.getEffect() + (s.getColor() == color.WILD ? " WILD" : " " + s.getColor()) + "]";
        } else {
            return "[" + color + " " + number + "]";
        }
    }
}