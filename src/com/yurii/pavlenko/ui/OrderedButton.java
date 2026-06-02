package com.yurii.pavlenko.ui;

import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * Custom specialized button preserving explicit chronological registration sequencing for ActionListeners.
 */
public class OrderedButton extends JButton {

    // Internal sequential collection to archive the precise arrival registration chronology
    private final List<ActionListener> orderedListeners = new ArrayList<>();

    /**
     * Initializes the custom button container with title text coordinates.
     */
    public OrderedButton(String text) {
        super(text);
    }

    @Override
    public void addActionListener(ActionListener l) {
        super.addActionListener(l); // Maintain base compatibility with the primary Swing API

        if (l != null) {
            orderedListeners.add(l); // Intercept and cache the listener within our indexed pipeline
        }
    }

    @Override
    protected void fireActionPerformed(ActionEvent event) {
        // Enforce a strict FIFO loop sequence to dispatch telemetry signals in order
        for (ActionListener listener : orderedListeners) {
            listener.actionPerformed(event);
        }
    }
}