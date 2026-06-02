## Listeners and event interfaces.

### 1. Introduction to Events

In programming, an event is a signal that something has happened. This could be a button click, text input, data loading complete, a variable value changing—anything that can happen in your application and to which you, as a developer, want to respond.

To use an analogy, an event is like a doorbell ringing: someone has arrived, and you decide what to do next. You can open the door, ignore them, pretend you're not home, or even call everyone in the house to see who it is. In programming, an event is the "ringing," and your response is the event handler.

In Java, events are the foundation of reactive and graphical user interface (GUI) programming. Without them, there would be no buttons, drop-down lists, windowed applications, or even many server-side systems.

##### Listener: What is it and why is it needed?

A **Listener** is an object that subscribes to a specific event and waits for it to occur. Once the event occurs, the listener receives a signal and executes the specified response code.

In Java, listeners are typically implemented through interfaces. One of the most common examples is the ActionListener interface. It is implemented by classes that need to respond to user actions, such as clicking a button.

In practice, the interaction is structured like this: there is an **source** of an event, such as a **button**, and there is a **listener**—an object implementing the required interface. The source maintains a list of all listeners subscribed to it. When the user clicks the button, the event source calls a special method on each listener.

This scheme is similar to subscribing to a newsletter: as long as you subscribe, you will receive notifications. In the case of Java, this notification is a call to the listener's method, which performs predefined actions.

### 2. Event Interfaces: ActionListener, MouseListener, and Others

In Java, each event type has its own listener interface:

| **Event Type** | **Listener Interface** | **Where Used** |
| --- | --- | --- |
| Action | `ActionListener` | Buttons, Menus, Timers |
| Mouse | `MouseListener` | Mouse-Sensitive Components |
| Keyboard | `KeyListener` | Text Fields, Any Components |
| Change | `ChangeListener` | Sliders, Checkboxes, Data Models |
| Document | `DocumentListener` | Text Changes (e.g., JTextField) |

Each such interface defines one or more methods that must be implemented. For example, ActionListener requires implementing the actionPerformed(ActionEvent e) method.

#### Example: ActionListener

```java
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class MyActionListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("The button was pressed!");
    }
}
```

### 3. How the Event Model Works

The entire Java event model is built on a simple yet powerful mechanism:

1. An event source (e.g., a button) maintains a list of listeners.
2. When an action occurs (e.g., the user clicks the button), the source creates an event object (e.g., ActionEvent).
3. The source iterates through all registered listeners and calls the appropriate method (e.g., actionPerformed) on them, passing in the event object. 4. Each listener decides what to do with this event.

#### Event flow diagram:

![eventScheme_01](src/resources/images/eventScheme_01.png)

**Code example:**

```java
import javax.swing.*;

public class EventDemo {
    public static void main(String[] args) {
        JButton button = new JButton("Click me!");
        
        button.addActionListener(new MyActionListener());
        
        JFrame frame = new JFrame("Event example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(button);
        frame.setSize(200, 100);
        frame.setVisible(true);
    }
}
```

When the user clicks the button, the actionPerformed method is triggered for all listeners.

### 4. Example: Adding a Listener to a Button

Let's look at a classic example.

#### Step 1. Create a Button

```java
JButton button = new JButton("Say Hello");
```

#### Step 2. Create a Listener

```java
class HelloListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Hello, world!");
    }
}
```

#### Step 3. Register a Listener

```java
button.addActionListener(new HelloListener());
```

**Briefly: What it looks like in code**

```java
JButton button = new JButton("Say hello");
button.addActionListener(new HelloListener());
```

### 5. Anonymous classes and lambda expressions: short and sweet

#### Anonymous class

```java
button.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Anonymous listener: hello!");
    }
});
```

#### Lambda Expression (Java 8+)

```java
button.addActionListener(e -> System.out.println("Lambda! Hello!"));
```

Lambda is the most concise way to add a listener if your event response is one or two lines.

### 6. How does this relate to your application?

Let's integrate this mechanism into your sample application. For example, we have a simple window with an "Add Task" button. When the button is clicked, we want to add a new task to the list and display a message.

#### Code example:

```java
import javax.swing.*;
import java.awt.event.ActionListener;

public class TaskManagerGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Task Manager"); JButton addButton = new JButton("Add task");
        
        // Using a lambda as a listener
        addButton.addActionListener(e -> {
            System.out.println("Task added!");
            // The logic for adding a task to the list could go here
        });
        
        frame.add(addButton);
        frame.setSize(300, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
```

Now your application doesn't just execute instructions, it "responds" to user actions!

### 7. Common Mistakes When Working with Listeners and Events

**Mistake №1: Forgetting to Register a Listener.** If you create a listener but don't add it to the event source, your code will never be called. It's like subscribing to a log but not sending a request—the log won't arrive.

**Mistake №2: Registering the Same Listener Multiple Times.** If you accidentally add the same listener multiple times, the handler will be called as many times as you added it. This is sometimes useful, but more often than not, it's the source of strange bugs ("Why is my function being fired three times?!").

**Mistake №3: Forgetting to Remove a Listener.** If a listener is no longer needed but you haven't removed it, it continues to hang around in memory. In long-running applications, this can lead to memory leaks.

**Mistake №4: Long-running operations in an event handler.** If you do heavy lifting directly in the handler (for example, loading data from the internet), the interface freezes and the user becomes frustrated. It's better to run heavy lifting in a separate thread.

**Mistake №5: Unhandled exceptions in the listener.** If an exception occurs in your handler, it can kill the entire event chain. Log errors and handle exceptions to prevent your app from crashing.
