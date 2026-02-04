package unitFive;

// 5.9 Basic Graphics (Java Swing)

// A frame is a top‑level window on the screen.
// In Java Swing, the class that represents a window is JFrame.
// A frame provides:
// - A title bar
// - A close/minimize/maximize button set
// - A content area where components or drawings appear
// - A border and window decorations
// - The ability to host panels, buttons, labels, and custom graphics

// A JFrame is a container, meaning it can hold other components such as:
// - JPanel
// - JButton
// - JLabel
// - Custom drawing panels

// Key responsibilities of a JFrame
// - Create the window
// - Set its size
// - Decide what happens when the user closes it
// - Add components to it
// - Make it visible

import javax.swing.*;
import java.awt.*;

public class SimpleDrawing extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Set color and draw a rectangle
        g.setColor(Color.BLUE);
        g.fillRect(50, 50, 150, 100);

        // Draw a circle
        g.setColor(Color.RED);
        g.fillOval(100, 170, 80, 80);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Basic Graphics Example");

        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add our custom drawing panel
        frame.add(new SimpleDrawing());

        frame.setVisible(true);
    }
}

// Students see how to draw shapes using Swing’s paintComponent.
// 1. JFrame is the window
// It manages the window itself — size, title, closing behavior.
// 2. JPanel is the drawing surface
// Students should always draw on a panel, not the frame.
// 3. paintComponent is where drawing happens
// This method is automatically called when the window needs to be redrawn.
// 4. Graphics is the drawing tool
// It provides methods like:

// --------------------------------------------------------------------------------------------------------------------------------------------
