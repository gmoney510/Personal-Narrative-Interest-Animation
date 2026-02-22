import org.code.theater.*;
import org.code.media.*;

/*
 * ImageFilter class
 * Lets me apply different filters to images
 */
public class ImageFilter extends ImagePlus {

  // constructor
  public ImageFilter(String filename) {
    super(filename);
  }

  // flips image vertically
  public void mirrorVertical() {

    Pixel[][] pixels = getImagePixels();

    for (int row = 0; row < pixels.length; row++) {
      for (int col = 0; col < pixels[0].length / 2; col++) {

        Pixel left = pixels[row][col];
        Pixel right = pixels[row][pixels[0].length - col - 1];

        left.setColor(right.getColor());
      }
    }
  }

  // makes image black and white
  public void grayscale() {

    Pixel[][] pixels = getImagePixels();

    for (int row = 0; row < pixels.length; row++) {
      for (int col = 0; col < pixels[0].length; col++) {

        Pixel p = pixels[row][col];

        int avg = (p.getRed() + p.getGreen() + p.getBlue()) / 3;

        p.setColor(new Color(avg, avg, avg));
      }
    }
  }

  // gives old vintage look
  public void sepia() {

    Pixel[][] pixels = getImagePixels();

    for (int row = 0; row < pixels.length; row++) {
      for (int col = 0; col < pixels[0].length; col++) {

        Pixel p = pixels[row][col];

        int red = (int)(0.393 * p.getRed() + 0.769 * p.getGreen() + 0.189 * p.getBlue());
        int green = (int)(0.349 * p.getRed() + 0.686 * p.getGreen() + 0.168 * p.getBlue());
        int blue = (int)(0.272 * p.getRed() + 0.534 * p.getGreen() + 0.131 * p.getBlue());

        red = Math.min(255, red);
        green = Math.min(255, green);
        blue = Math.min(255, blue);

        p.setColor(new Color(red, green, blue));
      }
    }
  }

  // makes image brighter
  public void increaseBrightness() {

    Pixel[][] pixels = getImagePixels();

    for (int row = 0; row < pixels.length; row++) {
      for (int col = 0; col < pixels[0].length; col++) {

        Pixel p = pixels[row][col];

        int red = Math.min(255, p.getRed() + 30);
        int green = Math.min(255, p.getGreen() + 30);
        int blue = Math.min(255, p.getBlue() + 30);

        p.setColor(new Color(red, green, blue));
      }
    }
  }

  // adds a blue tint (custom filter)
  public void blueTint() {

    Pixel[][] pixels = getImagePixels();

    for (int row = 0; row < pixels.length; row++) {
      for (int col = 0; col < pixels[0].length; col++) {

        Pixel p = pixels[row][col];

        int blue = Math.min(255, p.getBlue() + 50);

        p.setColor(new Color(p.getRed(), p.getGreen(), blue));
      }
    }
  }
}