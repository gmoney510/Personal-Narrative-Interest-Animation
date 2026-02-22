import org.code.theater.*;
import org.code.media.*;

public class SoccerScene extends Scene {

  private ImageFilter[][] soccerPics;
  private String[] players = {
    "Lionel Messi",
    "Cristiano Ronaldo",
    "Kylian Mbappe"
  };

  // constructor
  public SoccerScene(ImageFilter[][] pics) {
    soccerPics = pics;
  }

  // main method that runs the scene
  public void drawScene() {

    for (int row = 0; row < soccerPics.length; row++) {

      clear("white");
      drawText("My Favorite Soccer Players", 50, 50);
      drawText(players[row], 50, 80);

      for (int col = 0; col < soccerPics[row].length; col++) {

        ImageFilter img = soccerPics[row][col];

        drawImage(img, 50, 120, 300);
        pause(1);

        // apply different filter depending on player
        changeMood(img, row);

        drawImage(img, 50, 120, 300);
        pause(1);
      }
    }
  }

  // changes filter depending on row number
  private void changeMood(ImageFilter img, int row) {

    if (row == 0) {
      img.grayscale();
    }
    else if (row == 1) {
      img.mirrorVertical();
    }
    else {
      img.sepia();
      img.increaseBrightness();
    }
  }

  
}