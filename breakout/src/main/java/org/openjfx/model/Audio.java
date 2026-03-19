package org.openjfx.model;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;


public class Audio {

  protected static MediaPlayer bounceSound;
  protected static MediaPlayer mainThemeSong;
  protected static MediaPlayer loseSound;
  protected static double volume = 0;

  public static void setUpSound(){
    String audioPath1 = "/org/openjfx/sound/Yippee.mp3"; 
    String audioPath2 = "/org/openjfx/sound/mc.mp3"; 
    String audioPath3 = "/org/openjfx/sound/lose.mp3"; 

    // prépare les sons
    Media sound1 = new Media(Game.class.getResource(audioPath1).toExternalForm());
    bounceSound = new MediaPlayer(sound1);
    Media sound2 = new Media(Game.class.getResource(audioPath2).toExternalForm());
    mainThemeSong = new MediaPlayer(sound2);
    Media sound3 = new Media(Game.class.getResource(audioPath3).toExternalForm());
    loseSound = new MediaPlayer(sound3);
  }

  public static void updateVolume() {
    bounceSound.setVolume(volume);
    mainThemeSong.setVolume(volume);
    loseSound.setVolume(volume);
}

  public static void playMainThemeSong() {
    mainThemeSong.play();  // Joue la musique la premiere fois

    Timeline musicTimeline = new Timeline(new KeyFrame(Duration.seconds(8), e -> { //Change le temps en fonction de la musique
      mainThemeSong.stop(); // Arrête la musique en cours
      mainThemeSong.play(); // Joue la musique
    }));   

    musicTimeline.setCycleCount(Timeline.INDEFINITE); // Répéte indéfiniment
    musicTimeline.play(); // Démarre le timeline
  }  

  public static void playBounceSound() {
    bounceSound.stop();  // Arrête son, si en cours
    bounceSound.play();  // Joue son
    bounceSound.setVolume(volume);
  }

  public static void playLoosSound() {
    loseSound.stop();  // Arrête son, si en cours
    loseSound.play();  // Joue son
    loseSound.setVolume(volume);
  }

  public static void increaseVolume() { 
      volume = Math.min(volume + 0.01, 1.0); // pour ne pas avoir de volume > 1
  }

  public static void decreaseVolume() {
      volume = Math.max(volume - 0.01, 0.0); // pour ne pas avoir de volume < 0
  }

  public static double getVolume() {
    return volume;
}

}
