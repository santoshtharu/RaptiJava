import java.applet.Applet;
import java.awt.*;

public class HelloApplet extends Applet {

    public void init() {
        setBackground(Color.yellow);
    }

    public void paint(Graphics g) {
        g.drawString("Colored Applet", 40, 40);
    }
}