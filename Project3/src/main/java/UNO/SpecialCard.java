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
 * SPECIAL CARD (inherits from Card)
 * - effect: Effect
 *
 * + applyEffect(game: Game): void
 */

public class SpecialCard extends Card {
    private Effect effect;

    public SpecialCard(color color, Effect effect) {
        // special cards have no number
        super(color, null);
        this.effect = effect;
    }

    public Effect getEffect() {
        return effect;
    }

    /**
     * Apply effect in the context of the game.
     * Some effects require asking players (e.g., WILD color choice).
     */
    public void applyEffect(Game game) {
        switch (effect) {
            case SKIP:
                game.skipNext();
                break;
            case REVERSE:
                game.reverseOrder();
                break;
            case DRAW_TWO:
                game.drawToNext(2);
                break;
            case WILD:
                game.chooseColorForWild();
                break;
            case WILD_DRAW_FOUR:
                game.chooseColorForWild();
                game.drawToNext(4);
                break;
            default:
                // NONE -> do nothing
        }
    }
}