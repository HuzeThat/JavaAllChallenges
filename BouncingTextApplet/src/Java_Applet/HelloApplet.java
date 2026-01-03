
import java.applet.Applet;
import java.awt.Graphics;
   // The class must extend Applet

public class HelloApplet extends Applet {
    String message;
    public void init() {
 message = "Hello World! I am an applet.";
 setBackground(java.awt.Color.CYAN); // Set the background color
    }
    
       // Override the paint() method to draw on the screen
       // The browser provides a 'Graphics' object, which is like a paintbrush.
    
    public void paint(Graphics g) {
        g.drawString(message, 20, 50);  // Draw text at coordinates (20, 50)
        g.drawRect(10, 10, 150, 100);   // Draw a rectangle (x, y, width, height)
    }
}