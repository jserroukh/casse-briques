package org.openjfx.controller;

import org.openjfx.view.Display;
import org.openjfx.model.Audio;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyHandler {

    private Display display;

    public KeyHandler(Display display) {
        this.display = display;
        display.getScene().setOnKeyPressed(e -> keyPressed(e));
    }

    public void keyPressed(KeyEvent e) {
        KeyCode key = e.getCode();
        switch (key) {

            case F: // bascule entre plein écran et fenêtré
                display.toggleFullScreen();
                break;

            case UP:
                Audio.increaseVolume();
                break;

            case DOWN:
                Audio.decreaseVolume();
                break;

            case L:
                display.getLevelSelector().togglePane();
                break;

            case B: // Ouvrir la boutique
                display.openBoutique();
                break;

            default:
                break;
        }
    }
}