package org.openjfx.model;

import org.openjfx.model.gameobject.Paddle;

import javafx.scene.paint.Color;

public class Boutique {

    // Liste des couleurs disponibles avec leurs prix
    private static final Color[] COULEURS_PADDLE = {
            Color.RED,    // Couleur 1
            Color.BLUE,   // Couleur 2
            Color.GREEN,  // Couleur 3
            Color.YELLOW, // Couleur 4
            Color.PURPLE  // Couleur 5
    };

    private static final int[] PRIX_COULEURS = {
            50,  // Prix pour la couleur rouge
            100, // Prix pour la couleur bleue
            150, // Prix pour la couleur verte
            200, // Prix pour la couleur jaune
            250  // Prix pour la couleur violette
    };

    public static boolean acheterCouleur(int indexCouleur, Currency currency) {
        if (currency.getAmount() >= PRIX_COULEURS[indexCouleur]) {
            currency.setAmount(currency.getAmount() - PRIX_COULEURS[indexCouleur]);
    
            // Obtenir l'instance actuelle du paddle
            Paddle paddle = Game.getPaddle();
    
            // Mettre à jour la couleur du paddle
            paddle.setCouleur(COULEURS_PADDLE[indexCouleur]);
    
            return true;
        }
        return false;
    }

    public static Color[] getCouleursDisponibles() {
        return COULEURS_PADDLE;
    }

    public static int[] getPrixCouleurs() {
        return PRIX_COULEURS;
    }
}