package unitFive;

//5.10 Introduction to Graphical User Interfaces (GUI)

// Swing is a GUI toolkit included with Java. It provides:
// - Top‑level containers (windows)
// - Intermediate containers (panels)
// - Components (buttons, labels, text fields)
// - Event handling (responding to user actions)
// Swing is event‑driven, meaning the program waits for the user to do something (click, type, move the mouse) and then responds.

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleGUI {

    public static void main(String[] args) {
        // Create the main window
        JFrame frame = new JFrame("Simple Swing GUI");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel to hold components
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // Create components
        JLabel label = new JLabel("Enter your name:");
        JTextField textField = new JTextField(15);
        JButton button = new JButton("Submit");
        JLabel output = new JLabel("Waiting for input...");

        // Add event handling
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = textField.getText();
                output.setText("Hello, " + name + "!");
            }
        });

        // Add components to panel
        panel.add(label);
        panel.add(textField);
        panel.add(button);
        panel.add(output);

        // Add panel to frame
        frame.add(panel);

        // Show the window
        frame.setVisible(true);
    }
}

// 1. Swing is built from components
// Students should understand that GUIs are assembled like building blocks.
// 2. Layout managers matter
// FlowLayout, BorderLayout, and GridLayout are the most common for beginners.
// 3. Event listeners make GUIs interactive
// Buttons don’t “do” anything until you attach an ActionListener.
// 4. Components must be added to a container
// You can’t add components directly to a JFrame without a panel (best practice).
// 5. GUI code runs on the Event Dispatch Thread (EDT)
// This becomes important later, but for now, you should know Swing is event‑driven.
// Basic event handling and GUI components.