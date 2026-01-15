import java.awt.Color; // Imports the Color class for setting the shape's colors.
import java.awt.Graphics2D; // Imports Graphics2D for the drawing portion.
import java.awt.Polygon; // Imports the Polygon class to create custom shapes.
import java.util.Random; //Imports Random to generate the random positions.

/**
 * The bird class represents a bird-like shape made from a draw library (Graphics2D) that moves around the sub-window.
 */
public class bird extends shape {

    /**
     * Constructor for initializing the bird with a random position and movement direction.
     *
     * @param windowWidth  The width of the window where the bird is drawn.
     * @param windowHeight The height of the window where the bird is drawn.
     */
    public bird(int windowWidth, int windowHeight) {
        Random rand = new Random();
        this.x = rand.nextInt(windowWidth - 40);  // Creates the size of the bird based on the window's size.
        this.y = rand.nextInt(windowHeight - 40);

        this.dx = 1; // Horizontal movement speed.
        this.dy = 1; // Vertical movement speed.
        this.setColor(new Color(100, 149, 237));  //Sets the color of bird's body.
    }

    /**
     * Draws a bird-like object using ovals and polygons.
     */
    public void draw(Graphics2D g) {
        // Section for drawing the bird's body.
        g.setColor(color);  // this part makes the body blue.
        g.fillOval(x, y + 8, 28, 20);

        // Section for drawing the bird's head.
        g.setColor(Color.LIGHT_GRAY);
        g.fillOval(x + 22, y, 14, 14);

        // Section for drawing the bird's beak.
        g.setColor(Color.ORANGE);
        Polygon beak = new Polygon();
        beak.addPoint(x + 36, y + 7);  // Tip of the bird's beak.
        beak.addPoint(x + 34, y + 6);  // Top of the bird's beak.
        beak.addPoint(x + 34, y + 10); // Bottom of the bird's beak.
        g.fillPolygon(beak);

        // Section for drawing the bird's wing.
        g.setColor(new Color(70, 130, 180));  // Different blue color for the wing.
        g.fillOval(x + 4, y + 10, 14, 12);

        // Section for drawing the bird's eye.
        g.setColor(Color.BLACK);
        g.fillOval(x + 30, y + 3, 4, 4);

        // Section for drawing the bird's feet.
        g.drawLine(x + 8, y + 28, x + 8, y + 32);   // Makes the bird's left foot.
        g.drawLine(x + 18, y + 28, x + 18, y + 32); // Makes the bird's right foot.
    }

    /**
     * Reverses the bird's movement direction.
     * This method is called when the "Change Direction" button is clicked.
     */
    public void reverseDirection() {
        this.dx = -this.dx; // Inverts the X-direction.
        this.dy = -this.dy; // Inverts the Y-direction.
    }
}
