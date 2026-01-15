import java.awt.Graphics2D; // Imports Graphics2D for the drawing portion.
import java.awt.Image; // Imports the Image class to handle the external image.
import javax.imageio.ImageIO; // Imports ImageIO for reading the image from a file.
import java.io.File; // Imports the File class for accessing the file.
import java.io.IOException; // Imports IOException for handling file read errors.
import java.util.Random; //Imports Random to generate the random positions.

/**
 * The rocket class represents a rocket shape that moves around the subwindow.
 * It extends the shape class, inheriting position and direction properties.
 * The rocket is drawn using an image file and its movement can be reversed.
 */
public class rocket extends shape {
    private Image rocketImage; // Variable that stores the rocket image.

    /**
     * Constructor for initializing the rocket with a random position and movement direction.
     * 
     * @param windowWidth  The width of the window where the rocket is drawn.
     * @param windowHeight The height of the window where the rocket is drawn.
     */
    public rocket(int windowWidth, int windowHeight) {
        // Sets the dimensions of the rocket.
        int rocketWidth = 60;  // Sets the width of the rocket image.
        int rocketHeight = 60; // Sets the height of the rocket image.

        // Generates random coordinates considering the window size and image dimensions.
        Random rand = new Random();
        this.x = rand.nextInt(windowWidth - rocketWidth);    // Random horizontal position.
        this.y = rand.nextInt(windowHeight - rocketHeight);  // Random vertical position.

        this.dx = 1;  // Horizontal movement speed.
        this.dy = 1;  // Vertical movement speed.
        loadRocketImage(); // Calls the method that loads the rocket image from a file.
    }

    /**
     * Loads the rocket image from a file.
     * If the image is unavailable, an error message is printed to the command line.
     */
    private void loadRocketImage() {
        try {
            // Relative path for the rocket.
            rocketImage = ImageIO.read(new File("images/rocket.png"));  // Got the rocket image from https://pngimg.com/image/101058
        } catch (IOException e) {
            // If an error occurs, print the stack trace and the error message to the command line.
            e.printStackTrace();
            System.out.println("Failed to load rocket image.");
        }
    }

    /**
     * Draws the rocket on the screen using the image that was loaded in.
     * If the image is not loaded, it draws a placeholder rectangle instead.
     * 
     * @param g The Graphics2D object used to draw the rocket.
     */
    @Override
    public void draw(Graphics2D g) {
        // If the image is loaded successfully, draw the image at the rocket's position.
        if (rocketImage != null) {
            g.drawImage(rocketImage, x, y, 60, 60, null);  // scales the image.
        } else {
            // Fallback plan in case the image does not load properly.
            g.setColor(color);
            g.fillRect(x, y, 60, 60);  // Draw a placeholder rectangle for the rocket until it can be resolved.
        }
    }

     /**
     * Reverses the rocket's movement direction.
     * This method is called when the "Change Direction" button is clicked.
     */
    public void reverseDirection() {
        this.dx = -this.dx; // Inverts the X-direction.
        this.dy = -this.dy; // Inverts the Y-direction.
    }
}
