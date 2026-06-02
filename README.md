# Component Event Interaction: Deterministic Launch Control Pipeline (JavaBasics_Task_528_V0.1)

## 📖 Description
In mission-critical industrial control automation frameworks—such as interplanetary rocket trajectory dispatch systems—event notification determinism is paramount. By default, Java Swing's internal event notification subsystem invokes attached `ActionListeners` in a reverse stack sequence. This project addresses this unpredictable architectural risk by implementing a custom **`OrderedButton`** matrix extending **`JButton`**. By maintaining an internal sequential tracking collection and intercepting the native lifecycle routine **`fireActionPerformed()`**, the engine overrides standard behaviors to guarantee a strict **FIFO (First In, First Out)** invocation flow. When the launch signal fires, subsystem agents execute their diagnostics tasks in a mathematically predictable order.

## 📋 Requirements Compliance
- **Deterministic Action Order**: Overrode the native `fireActionPerformed` method to isolate listener notifications into an indexed array stream.
- **Subsystem Diagnostic Masking**: Created dedicated independent action tracking agents representing the Fuel System and Navigation Complex departments.
- **Thread-Safe Desktop Deployment**: Orchestrated frame creation protocols directly within the bounds of Swing's Event Dispatch Thread (EDT).

## 🚀 Architectural Stack
- Java 17+ (Java AWT Event Delegation Architecture, Java Swing Layouts)

## 🏗️ Implementation Details
- **RocketLaunchApp**: Principal control post setup window initializing visual frame layouts.
- **OrderedButton**: Custom button extension implementing a sequential array caching loop to enforce linear listener routing.

## 📋 Expected result
*(Every single interaction click registered on the launch trigger logs diagnostic steps in a predictable, linear stream order)*
```text
Refueling System: Readiness Check Complete!
Navigation System: Course Calculation Successfully Initiated!
--------------------------------------------------
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_528/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── RocketLaunchApp.java
    │                 │   
    │                 └── ui/
    │                     └── OrderedButton.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.ui.OrderedButton;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RocketLaunchApp {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Rocket Launch Command Post");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            OrderedButton launchButton = new OrderedButton("Initiate Launch");
            launchButton.setFont(launchButton.getFont().deriveFont(Font.BOLD, 22f));

            launchButton.addActionListener(new FuelSystemAgent());
            launchButton.addActionListener(new NavigationSystemAgent());

            frame.add(launchButton, BorderLayout.CENTER);

            frame.setSize(550, 220);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

class FuelSystemAgent implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Refueling System: Readiness Check Complete!");
    }
}

class NavigationSystemAgent implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Navigation System: Course Calculation Successfully Initiated!");
        System.out.println("--------------------------------------------------");
    }
}
```
```java
package com.yurii.pavlenko.ui;

import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class OrderedButton extends JButton {

    private final List<ActionListener> orderedListeners = new ArrayList<>();

    public OrderedButton(String text) {
        super(text);
    }

    @Override
    public void addActionListener(ActionListener l) {
        super.addActionListener(l);

        if (l != null) {
            orderedListeners.add(l);
        }
    }

    @Override
    protected void fireActionPerformed(ActionEvent event) {
        for (ActionListener listener : orderedListeners) {
            listener.actionPerformed(event);
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
