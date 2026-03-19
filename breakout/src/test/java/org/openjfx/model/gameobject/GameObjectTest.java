package org.openjfx.model.gameobject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;

class GameObjectTest {

    private GameObject obj1;
    private GameObject obj2;

    @BeforeEach
    void setUp() {
        // Initialiser
        obj1 = new GameObject(new Spot(0, 0), new Size(10, 10)) {
            @Override
            public void render() {
                // Implémentation vide pour le test
            }
        };

        obj2 = new GameObject(new Spot(5, 5), new Size(10, 10)) {
            @Override
            public void render() {
                // Implémentation vide pour le test
            }
        };
    }

    @Test
    void testUpdateCoreSpot() {
        // Vérifier que coreSpot est correctement calculé
        assertEquals(5, obj1.getCoreSpot().getX(), 0.001); 
        assertEquals(5, obj1.getCoreSpot().getY(), 0.001); 

        // Modifier la position de l'objet
        obj1.getSpot().setSpot(50, 60);
        obj1.updateCoreSpot();

        // Vérifier que coreSpot est mis à jour
        assertEquals(55, obj1.getCoreSpot().getX(), 0.001); 
        assertEquals(65, obj1.getCoreSpot().getY(), 0.001);
    }

    @Test
    void testCollide() {

        assertTrue(obj1.collide(obj2));

        obj2.getSpot().setSpot(15, 15);

        assertFalse(obj1.collide(obj2));
    }

    @Test
    void testSetCoreSpot() {
        obj1.setCoreSpot(new Spot(20, 20));

        // Vérifier que le spot est mis à jour en fonction du coreSpot
        assertEquals(15, obj1.getSpot().getX(), 0.001);
        assertEquals(15, obj1.getSpot().getY(), 0.001); 

        // Vérifier que coreSpot est correctement défini
        assertEquals(20, obj1.getCoreSpot().getX(), 0.001);
        assertEquals(20, obj1.getCoreSpot().getY(), 0.001);
    }

    @Test
    void testClearGameObjects() {
        // Ajouter des objets à la liste
        GameObject.clearGameObjects(); // Nettoyage la liste avant le test
        assertEquals(0, GameObject.gameObjects.size());

        // Ajouter des objets
        GameObject obj3 = new GameObject(new Spot(0, 0), new Size(10, 10)) {
            @Override
            public void render() {
            }
        };

        GameObject obj4 = new GameObject(new Spot(10, 10), new Size(10, 10)) {
            @Override
            public void render() {
            }
        };

        assertEquals(2, GameObject.gameObjects.size());

        // Nettoyer la liste
        GameObject.clearGameObjects();
        assertEquals(0, GameObject.gameObjects.size());
    }
}