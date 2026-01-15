import java.awt.Graphics2D; // Imports Graphics2D for the drawing portion.
import java.awt.Image; // Imports the Image class to handle the external image.
import javax.imageio.ImageIO; // Imports ImageIO for reading the image from a file.
import java.io.File; // Imports the File class for accessing the file.
import java.io.IOException; // Imports IOException for handling file read errors.
import java.util.Random; //Imports Random to generate the random positions.

/**
 * The ufo class represents a UFO shape that moves within the subwindow.
 * It extends the shape class, inheriting position and direction properties.
 * The UFO is drawn using an image file and its movement can be reversed.
 */
public class ufo extends shape {
    private Image ufoImage; // Variable that stores the UFO image.

    /**
     * Constructor for initializing the UFO with a random position and movement direction.
     * 
     * @param windowWidth  The width of the window where the UFO is drawn.
     * @param windowHeight The height of the window where the UFO is drawn.
     */
    public ufo(int windowWidth, int windowHeight) {
        // Sets the dimensions of the UFO.
        int ufoWidth = 80;  // Sets the width of the UFO image.
        int ufoHeight = 40; // Sets the height of the UFO image.

        // Generates random coordinates considering the window size and image dimensions.
        Random rand = new Random();
        this.x = rand.nextInt(windowWidth - ufoWidth);    // Random horizontal position.
        this.y = rand.nextInt(windowHeight - ufoHeight);  // Random vertical position.

        this.dx = 1;  // Horizontal movement speed.
        this.dy = 1;  // Vertical movement speed.
        loadUfoImage(); // Calls the method that loads the UFO image from a file.
    }

    /**
     * Loads the UFO image from a file.
     * If the image is unavailable, an error message is printed to the command line.
     */
    private void loadUfoImage() {
        try {
            // Relative path for the UFO.
            ufoImage = ImageIO.read(new File("images/ufo.png"));  // Got the ufo image from https://pngimg.com/image/71606
        } catch (IOException e) {
            // If an error occurs, print the stack trace and the error message to the command line.
            e.printStackTrace();
            System.out.println("Failed to load UFO image.");
        }
    }

    /**
     * Draws the UFO on the screen using the image that was loaded in.
     * If the image fails to load, it draws a placeholder circle instead.
     * 
     * @param g The Graphics2D object used to draw the UFO.
     */
    @Override
    public void draw(Graphics2D g) {
        // If the image is loaded successfully, draw the image at the UFO's position.
        if (ufoImage != null) {
            g.drawImage(ufoImage, x, y, 80, 40, null);  // scales the image.
        } else {
            // Fallback plan in case the image does not load properly.
            g.setColor(color);
            g.fillOval(x, y, 80, 40);  // Draw a placeholder circle for the UFO until it can be resolved.
        }
    }

    /**
     * Reverses the UFO's movement direction.
     * This method is called when the "Change Direction" button is clicked.
     */
    public void reverseDirection() {
        this.dx = -this.dx; // Inverts the X-direction.
        this.dy = -this.dy; // Inverts the Y-direction.
    }
}
