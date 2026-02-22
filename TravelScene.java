import org.code.theater.*;
import org.code.media.*;

public class TravelScene extends Scene {

  private ImageFilter[][] travelPics;
  private String[] places = {
    "Paris",
    "Tokyo",
    "Hawaii"
  };

  // constructor
  public TravelScene(ImageFilter[][] pics) {
    travelPics = pics;
  }

  public void drawScene() {

    for (int row = 0; row < travelPics.length; row++) {

      clear("white");
      drawText("Places I Want To Travel", 50, 50);
      drawText(places[row], 50, 80);

      for (int col = 0; col < travelPics[row].length; col++) {

        ImageFilter img = travelPics[row][col];

        drawImage(img, 50, 120, 300);
        pause(1);

        // apply a filter for effect
        if (row % 2 == 0) {
          img.increaseBrightness();
        } else {
          img.grayscale();
        }

        drawImage(img, 50, 120, 300);
        pause(1);
      }

      pause(1);
    }
  }
}