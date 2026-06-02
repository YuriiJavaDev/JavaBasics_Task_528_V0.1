### You are the lead developer of a complex interplanetary rocket launch control system. The main control panel has a single, yet critically important, "Launch" button. When this button is pressed, it must instantly notify several key departments, and their systems must respond in a strictly defined order to avoid chaos.

#### - Start by building the central element of your panel—the main window (JFrame)—and place a large, bright JButton labeled "Initiate Launch" on it.

#### - Now, begin creating the notification mechanisms. You will need two separate Notification Agents (aka ActionListeners). The first agent, representing the Fuel System department, should display the following message in the console upon receiving a signal: "Refueling System: Readiness Check Complete!" The second agent, responsible for the Navigation Complex, should report: "Navigation System: Course Calculation Successfully Initiated!"

#### - Most important: Attach both of these notification agents to your "Initiate Launch" button. Make sure you add them sequentially: first the Fuel System, then the Navigation System. Each time you click the "Initiate Launch" button, both messages should be printed to the console, and their output order should exactly match the order in which you added them to the button. This ensures that the launch sequence is always predictable and safe.

```java
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class RocketLaunchApp {
    public static void main(String[] args) {
        // Create the UI in the Swing event thread (EDT)
        SwingUtilities.invokeLater(() -> {
            // Main application window
            JFrame frame = new JFrame("Rocket Launch Command Post");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            // Large "Initiate Launch" button
            OrderedButton launchButton = new OrderedButton("Initiate Launch");
            launchButton.setFont(launchButton.getFont().deriveFont(Font.BOLD, 20f)); // Make the button more visually expressive
            
            // Two separate "notification agents" (ActionListener)
            
            // Add listeners in strict order - first Fuel, then Navigation
            
            // Center the button in the window
            frame.add(launchButton, BorderLayout.CENTER);
            
            frame.setSize(500, 200);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
    
    // A button that guarantees that action listeners are called in the order they are added.
    // In Swing, by default, ActionListeners can be called in reverse order,
    // so we override fireActionPerformed and notify the listeners ourselves—in the desired order.
    static class OrderedButton extends JButton {
        private final List<ActionListener> orderedListeners = new ArrayList<>();
        
        public OrderedButton(String text) {
            super(text);
        }
        
        @Override
        public void addActionListener(ActionListener l) {
            super.addActionListener(l); // Preserve standard behavior and compatibility
            orderedListeners.add(l); // Additionally, remember the order of addition
        }
        
        @Override
        protected void fireActionPerformed(ActionEvent event) {
            // Notify listeners in the exact order they were added
            for (ActionListener l : orderedListeners) {
                l.actionPerformed(event);
            }
        }
    }
}
```
