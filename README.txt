Name: Logan Lewis
Project Date: 3/23/25
Language: Java
Project Type: GUI-based Shape System

---

Project Description:
This is a Java GUI-based application that allows users to interact with various shapes on a screen, including moving, adding, removing, and changing directions of the shapes. The project involves a main window with buttons to manipulate the shapes/project and a sub-window displaying the shapes (BIRD, ROCKET, and UFO) that move and wrap around the screen.

The project is built using Java and follows Object-Oriented Programming guidelines, using the Swing library for the graphical user interface.

---

Features:
Add Shapes - Add selected shapes (Bird, Rocket, UFO) to the main window.
Shape Movement - Shapes continuously move in the window until paused.
Pause and Resume - Pause and resume the movement of shapes.
Reverse Direction - Reverse the movement direction of all shapes.
Sub-Window Display - Open a sub-window to view and animate the shapes.
Exit Button - Clicking the exit button in the sub-window removes all shapes and closes it.
Hide Sub-Window - Hide the sub-window without closing it.

---

Project Structure:
MultiShapeTest.java - Controls the main user interface, handles button interactions, and initializes the sub-window for shape display.
shape.java - A superclass that defines common properties and behaviors for all shapes (BIRD, ROCKET, UFO).
bird.java - Inherits from shape.java and defines properties and behaviors specific to the bird shape.
rocket.java - Inherits from shape.java and defines properties and behaviors specific to the rocket shape.
ufo.java - Inherits from shape.java and defines properties and behaviors specific to the UFO shape.

---

Image Sources and Relative Locations:
The ufo and the rocket images used in this project are from external sources and are included within a folder in this project. Here are the citations, in APA format, for these images:
ufo citation: PNGimg. (n.d.). UFO PNG transparent image download, size: 662x330px [PNG image]. PNGimg. https://pngimg.com/image/71606
rocket citation: PNGimg. (n.d.). Rocket PNG transparent image download, size: 1000x1500px [PNG image]. PNGimg. https://pngimg.com/image/101058

---

How to Use:
1 - Run the MultiShapeTest.java file.
2 - In the main window, select one or more of the shape checkboxes (Bird, Rocket, UFO).
3 - Click the "Add" button to add the selected shapes to the main display.
4 - Click the "Show" button to open a sub-window showing the shapes in motion.
5 - Use the "Pause" button to pause and resume the movement of the shapes.
6 - Click the "Change Direction" button to reverse the direction of all the shapes.
7 - Click the "Remove" button to remove the most recently added shape.
8 - Click the "Exit" button to close the main window and terminate the program.

Sub-Window Operations:
1 - Click the "Hide" button to minimize the sub-window.
2 - Click the "Exit" button to close the sub-window and delete all shapes on it.

---

Input Handling:
- Users must select shapes from checkboxes to add them to the display.
- No invalid input handling is required because all of the actions are handled with button clicks.
- If the sub-window is closed (via the "X" button at the top corner), the system will treat it like the "Exit" button, which will terminate the window and remove all shapes from it.
- If the sub-window is minimized (via the "-" button at the top corner), the system will treat it like the "Hide" button, which will minimize the window.
- If the user spams any of the buttons, especially the add and remove buttons, it will not break the program.
- When the shapes reach the end of the window, they will wrap around the window and appear at the opposite location again.