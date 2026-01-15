import javax.swing.*; // Provides classes like JFrame, JButton, JCheckBox, JPanel for building a GUI.
import java.awt.*;  // Provides basic GUI elements like Color, Font, and Graphics.
import java.awt.event.ActionEvent; // Provides classes for handling events like button clicks and window actions.
import java.awt.event.ActionListener; 
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList; // Allows us to use the ArrayList class.
import java.util.List; // Provides the List interface, which is implemented by ArrayList for storing shapes.
import java.util.Stack; // Allows the use of the Stack class, which stores our objects.

// Main class that manages shape movements and interactions in a GUI.
public class MultiShapeTest {
    // These are the GUI components.
    private JFrame frame; // Main window to display shapes and the control panel.
    private JPanel controlPanel; // Panel containing control buttons and checkboxes.
    private JButton addButton, removeButton, showButton, pauseButton, changeDirectionButton, exitButton;
    private JCheckBox birdCheckBox, rocketCheckBox, ufoCheckBox; // Checkboxes to select the shapes to add.

    private List<shape> shapes; // List to store all shapes that are currently in the main window.
    private Stack<List<shape>> addedShapes; // Stack to manage shapes that are added.
    private boolean paused = false; // Tracks whether the simulation is paused or running.
    private Timer timer; // Timer to update shape positions.
    private JFrame subWindow = null; // A separate window to show the moving shapes.

    // Constructor that sets up the frame and control panel.
    public MultiShapeTest() {
        frame = new JFrame("Shape Movement");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close the application when the "X" is pressed on the window.
        frame.setSize(800, 600); // Sets the size of the main window.

        shapes = new ArrayList<>(); // Initializes the list to store shapes.
        addedShapes = new Stack<>(); // Initializes the stack to store added shapes.

        // Initializes the buttons and checkboxes.
        addButton = new JButton("Add");
        removeButton = new JButton("Remove");
        showButton = new JButton("Show");
        pauseButton = new JButton("Pause");
        changeDirectionButton = new JButton("Change Direction");
        exitButton = new JButton("Exit");

        birdCheckBox = new JCheckBox("Bird");
        rocketCheckBox = new JCheckBox("Rocket");
        ufoCheckBox = new JCheckBox("UFO");

        // ActionListener for adding the selected shapes.
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addShapes(); // Calls the method that adds the selected shapes when the "Add" button is clicked.
            }
        });

        // ActionListener for removing the last set of shapes that were added.
        removeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeLastShapes(); // Calls the method that removes the last shapes added when the "Remove" button is clicked.
            }
        });

        // ActionListener for showing the sub-window with the shapes.
        showButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showSubWindow(); // Calls the method that shows the sub-window when the "Show" button is clicked.
            }
        });

        // ActionListener for toggling the pause state.
        pauseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                togglePause(); // Calls the method that toggles the pause/resume features when the "Pause" button is clicked.
            }
        });

        // ActionListener for reversing the direction of all shapes in the sub-window.
        changeDirectionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reverseAllShapes(); // Calls the method that reverses the direction of all shapes when the "Change Direction" button is clicked.
            }
        });

        // ActionListener for exiting the application and terminating the program.
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Closes the program when the "Exit" button is clicked.
            }
        });

        // Timer that updates the position of shapes every 20 milliseconds.
        timer = new Timer(20, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!paused) { // Only move the shapes if the simulation is not in the paused state.
                    for (shape s : shapes) {
                        s.move(); // Updates the position of each shape.
                    }
                }
                frame.repaint();  // Repaints the frame to show the updated positions of the shapes.
            }
        });
        timer.start(); // Starts the timer to begin the shape updates.

        // Control panel setup
        controlPanel = new JPanel(); // Creates a panel to hold the control buttons and checkboxes.
        controlPanel.add(birdCheckBox); // Adds the Bird checkbox.
        controlPanel.add(rocketCheckBox); // Adds the Rocket checkbox.
        controlPanel.add(ufoCheckBox); // Adds the UFO checkbox.
        controlPanel.add(addButton); // Adds the "Add" button.
        controlPanel.add(removeButton); // Adds the "Remove" button.
        controlPanel.add(showButton); // Adds the "Show" button.
        controlPanel.add(pauseButton); // Adds the "Pause" button.
        controlPanel.add(changeDirectionButton); // Adds the "Change Direction" button.
        controlPanel.add(exitButton); // Adds the "Exit" button.

        // Adds the control panel to the main frame.
        frame.add(controlPanel, BorderLayout.CENTER);
        frame.pack(); // Adjusts the size of the frame.
        frame.setVisible(true); // Makes the frame visible.
    }

    // Method to add the selected shapes to the list.
    private void addShapes() {
        int windowWidth = frame.getWidth(); // Gets the width of the main window.
        int windowHeight = frame.getHeight(); // Gets the height of the main window.

        List<shape> newShapes = new ArrayList<>(); // Creates a new list to store newly added shapes.

        // Adds shapes based on the user's checkbox selection.
        if (birdCheckBox.isSelected()) {
            bird b = new bird(windowWidth, windowHeight); // Creates a new bird shape.
            shapes.add(b); // Adds the bird to the list of shapes.
            newShapes.add(b); // Adds the bird to the list of new shapes.
        }
        if (rocketCheckBox.isSelected()) {
            rocket r = new rocket(windowWidth, windowHeight); // Creates a new rocket shape.
            shapes.add(r); // Adds the rocket to the list of shapes.
            newShapes.add(r); // Adds the rocket to the list of new shapes.
        }
        if (ufoCheckBox.isSelected()) {
            ufo u = new ufo(windowWidth, windowHeight); // Creates a new UFO shape.
            shapes.add(u); // Adds the UFO to the list of shapes.
            newShapes.add(u); // Adds the UFO to the list of new shapes.
        }

        if (!newShapes.isEmpty()) {
            addedShapes.push(newShapes); // Push the newly added shapes onto the stack.
        }

        frame.repaint(); // Repaints the window to display the newly added shapes.
    }

    // Method that removes the last group of shapes added, even when it is paused.
    private void removeLastShapes() {
        if (!addedShapes.isEmpty()) {
            List<shape> lastBatch = addedShapes.pop(); // Pop the last group of shapes from the stack.
            shapes.removeAll(lastBatch); // Remove these shapes from the list
            frame.repaint();  // Repaint the window to show the removal of the shape(s).
        }
    }

    // Method to toggle the paused state.
    private void togglePause() {
        paused = !paused;
    }

    // Method to reverse the direction of all shapes in the sub-window.
    private void reverseAllShapes() {
        for (shape s : shapes) {
            s.reverseDirection(); // Calls the method that reverses the direction of each shape.
        }
    }

    // Method that shows the sub-window with moving shapes and resumes movement if paused.
private void showSubWindow() {
    if (subWindow == null) { // If the sub-window doesn't exist, then create one.
        subWindow = new JFrame("Shape Viewer"); // Creates a new JFrame for the sub-window.
        subWindow.setSize(800, 600); // Sets the size of the sub-window.
        subWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Disposes of the sub-window when it is closed.

        // Adds a window listener to handle the window closing feature.
        subWindow.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                closeSubWindow(); // Calls the method that closes the sub-window and clears the shapes when it is closed.
            }
        });

        subWindow.addWindowStateListener(e -> {
            if (e.getNewState() == Frame.NORMAL) {
                paused = false; // Resume when the application icon is clicked on from the taskbar.
            } else if (e.getNewState() == Frame.ICONIFIED) {
                paused = true; // Pause the shapes when the application is minimized.
            }
        });

        // Creates and adds the panel to draw the shapes in the sub-window.
        DrawPanel subPanel = new DrawPanel();
        subWindow.add(subPanel);

        // Panel that creates the "Hide" and "Exit" buttons.
        JPanel subPanelControl = new JPanel();
        JButton hideButton = new JButton("Hide");
        JButton exitButton = new JButton("Exit");

        hideButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                hideSubWindow(); // Minimizes the sub-window when the "Hide" button is clicked.
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                closeSubWindow(); // Closes the sub-window when the "Exit" button is clicked.
            }
        });

        subPanelControl.add(hideButton); // Adds the "Hide" button to the control panel at the bottom of the sub-window.
        subPanelControl.add(exitButton); // Adds the "Exit" button to the control panel at the bottom of the sub-window.
        subWindow.add(subPanelControl, BorderLayout.SOUTH); // Adds the control panel to the bottom of the sub-window.

        subWindow.setVisible(true); // Makes the sub-window visible.

        Timer subTimer = new Timer(20, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                subPanel.repaint();
            }
        });
        subTimer.start();  // Starts the timer to update the sub-window.

    } else {
        // If the sub-window is minimized, restore it to its normal state.
        if (subWindow.getState() == JFrame.ICONIFIED) {
            subWindow.setState(JFrame.NORMAL);
        }
        subWindow.toFront();  // Brings the sub-window to the front if it is already open.
    }

    paused = false; // Resume shape movement when the sub-window is shown.
}


    // Method to minimize the sub-window.
    private void hideSubWindow() {
        if (subWindow != null) {
            subWindow.setState(JFrame.ICONIFIED); // Minimizes the sub-window.
            paused = true; // Pause shape movement when the sub-window is hidden.
        }
    }

    // Method to close the sub-window and clear all shapes from it.
    private void closeSubWindow() {
        if (subWindow != null) {
            shapes.clear(); // Clears all the shapes from the main list.
            addedShapes.clear(); // Clears the stack of added shapes.
            subWindow.dispose(); // Closes the sub-window.
            subWindow = null; // Sets the subWindow reference to null to indicate that it is closed.
        }
    }

    // Panel class to handle the drawing of the shapes in the sub-window.
    private class DrawPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) { 
            super.paintComponent(g); // Calls the superclass method to ensure it all gets set up properly.
            Graphics2D g2d = (Graphics2D) g;

            // Iterates over all the shapes and draws them on the panel.
            for (shape s : shapes) {
                s.draw(g2d);
            }
        }
    }

    // Main method to start the application
    public static void main(String[] args) {
        new MultiShapeTest(); // Creates an instance of MultiShapeTest, which sets up the GUI and starts the application.
    }
}
