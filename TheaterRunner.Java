import org.code.theater.*;
import org.code.media.*;

public class TheaterRunner {
  public static void main(String[] args) {

    // Soccer images (2D array)
    ImageFilter[][] soccerPics = {
      { new ImageFilter("messi1.jpg"), new ImageFilter("messi2.jpg") },
      { new ImageFilter("ronaldo1.jpg"), new ImageFilter("ronaldo2.jpg") },
      { new ImageFilter("mbappe1.jpg"), new ImageFilter("mbappe2.jpg") }
    };

    // Travel images (2D array)
    ImageFilter[][] travelPics = {
      { new ImageFilter("paris1.jpg"), new ImageFilter("paris2.jpg") },
      { new ImageFilter("tokyo1.jpg"), new ImageFilter("tokyo2.jpg") },
      { new ImageFilter("hawaii1.jpg"), new ImageFilter("hawaii2.jpg") }
    };

    SoccerScene scene1 = new SoccerScene(soccerPics);
    TravelScene scene2 = new TravelScene(travelPics);

    scene1.drawScene();
    scene2.drawScene();

    Theater.playScenes(scene1, scene2);
  }
}