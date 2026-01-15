import java.awt.Color; // Imports the Color class for setting the shape's colors.
import java.awt.Graphics2D; // Imports Graphics2D for the drawing portion.

// Abstract class that represents a shape. Specific shapes, like the bird, rocket, and UFO, will extend this class.
public abstract class shape {
    protected int x, y; // Position of the shape on the screen in x,y coordinates.
    protected int dx, dy; // Movement direction for the shape (dx for horizontal and dy for vertical).
    protected int speed = 2; // Speed factor for the movement of the shape.
    protected Color color; // The color of the shape using the Color class to store color data.

    // Method to move the shape.
    public void move() {
        x += dx * speed;  // Moves the shape horizontally by dx * speed.
        y += dy * speed; // Moves the shape vertically by dy * speed.

        // Ensures the shapes wrap around the screen when they go off the edges.
        if (x < 0) x = 800;  // Wrap to the right side, assuming the screen width of 800.
        if (x > 800) x = 0; // Wrap to the left side.
        if (y < 0) y = 600;  // Wrap to the bottom side, assuming the screen height of 600.
        if (y > 600) y = 0; // Wrap to the top side
    }

    // Abstract draw method that will be implemented by the subclasses to show how to draw the shape.
    public abstract void draw(Graphics2D g);

    // Abstract method to reverse the movement direction for the shape.
    public abstract void reverseDirection();
    
    // Sets the color of the shape, which will allow a color to be assigned to a shape.
    public void setColor(Color color) {
        this.color = color;
    }
}
