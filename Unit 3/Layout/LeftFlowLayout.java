import javax.swing.*;
import java.awt.*;
public class LeftFlowLayout {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Left Alignment");
        FlowLayout flow = new FlowLayout(
                FlowLayout.LEFT,
                20, // horizontal gap
                15 // vertical gap
        );
        frame.setLayout(flow);
        frame.add(new JButton("Java"));
        frame.add(new JButton("Python"));
        frame.add(new JButton("C++"));
        frame.setSize(400,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}