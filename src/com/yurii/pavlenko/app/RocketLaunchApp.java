package com.yurii.pavlenko.app;

import com.yurii.pavlenko.ui.OrderedButton;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main application dashboard orchestrating the simulated space launch sequence operations.
 */
public class RocketLaunchApp {

    public static void main(String[] args) {
        // Safe UI construction within the Swing Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Rocket Launch Command Post");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Specialized button imported from our dedicated UI package
            OrderedButton launchButton = new OrderedButton("Initiate Launch");
            launchButton.setFont(launchButton.getFont().deriveFont(Font.BOLD, 22f));

            // Channel 1: Add the Fuel System agent first
            launchButton.addActionListener(new FuelSystemAgent());

            // Channel 2: Add the Navigation Complex agent second
            launchButton.addActionListener(new NavigationSystemAgent());

            frame.add(launchButton, BorderLayout.CENTER);

            frame.setSize(550, 220);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

/**
 * Implementation of the Action Listener profile managing the fuel operations checks.
 */
class FuelSystemAgent implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Refueling System: Readiness Check Complete!");
    }
}

/**
 * Implementation of the Action Listener profile managing flight calculations checks.
 */
class NavigationSystemAgent implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Navigation System: Course Calculation Successfully Initiated!");
        System.out.println("--------------------------------------------------");
    }
}