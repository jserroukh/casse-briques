package org.openjfx.model.gameobject;

import org.openjfx.enums.BonusType;
import org.openjfx.model.Game;
import org.openjfx.model.Currency;
import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;
import org.openjfx.view.OvalView;

import java.util.ArrayList;

public class Bonus extends GameObject {

    private static ArrayList<Bonus> bonuses = new ArrayList<>(); // liste de tous les bonus tombant
    private boolean alive = true;
    private int velocity = 2; // vitesse en pixel par frame
    private BonusType type;
    private Game game; // Référence à l'instance de Game
    private Currency currency; // Référence à Currency

    // Constructeur existant (pour compatibilité)
    public Bonus(Spot spot, BonusType type, Game game) {
        super(spot, new Size(8, 8));
        bonuses.add(this); // ajout du bonus à la liste
        this.game = game; // Initialisation de la référence à Game
        this.type = type;
        color = type.getColor();
    }

    //constructeur avec Currency
    public Bonus(Spot spot, BonusType type, Game game, Currency currency) {
        this(spot, type, game); // Appelle le constructeur existant
        this.currency = currency; // Initialisation de la référence à Currency
    }

    public void update() {
        if (alive) {
            if (collide(Game.paddle)) { // collision avec la platforme
                destroy();
            }

            if (spot.getY() >= Game.height) { // supprime le bonus s'il touche le bas de la fenêtre
                bonuses.remove(this);
            }

            spot.setY(spot.getY() + velocity); // mouvement vertical
        }
    }

    public static void updateAllBonuses() {
        for (int i = 0; i < bonuses.size(); i++) { // parcours la liste des bonus
            Bonus bonus = bonuses.get(i);
            if (bonus.alive) {
                bonus.update();
            } else {
                bonuses.remove(i); // retire la balle de la liste pour qu'elle disparaisse
            }
        }
    }

    public void destroy() {
        alive = false;
        provideBonus();
    }

    public void provideBonus() {
        switch (type) {
            case TWINBALL:
                twinball();
                break;
            case PIERCING:
                piercing();
                break;
            case MONEY:
                MoneyBonus(); // Utilise la référence currency stockée
                break;
            default: // rien
                break;
        }
    }
    @Override
    public void render() {
        if (alive) {
            new OvalView().render(this);
        }
    }

    // FONCTIONS BONUS

        private void twinball() {
    int maxBalls = 25; // nombre maximum de balles autorisées
    ArrayList<Ball> ballToTwin = new ArrayList<>(); // liste des balles a cloner

    for (Ball ball : Ball.getBalls()) {
        ballToTwin.add(ball); // met toutes les balles existantes dans la liste
    }

    if (Ball.getBalls().size() < maxBalls) {
        for (Ball ball : ballToTwin) { // duplique apres coup pour ne pas ecrire sur la liste balls en meme temps qu'ecrire dessus
            Spot spot = new Spot(ball.getSpot().getX() + 5, ball.getSpot().getY() + 5);  //decale le spot du clone pour pas qu'elles se coincent
            new Ball(spot, ball.getSize(), ball.getAngle() + 5);  //créer la nouvelle balle (clone) avec un angle legerement différent
        }
    } else {
        System.out.println("Nombre de balles maximum atteint !");
    }
    }

    private void piercing() {
        Ball.setPiercing(Ball.getPiercing() + 1);
    }

    private void MoneyBonus() {
        Currency currency = Game.getCurrency();
        if (currency != null) {
            currency.add(10);
        }
    }

    // GETTERS

    public static ArrayList<Bonus> getBonuses() {
        return bonuses;
    }

    public BonusType getType() {
        return type;
    }
}
