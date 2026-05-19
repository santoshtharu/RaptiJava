import javax.swing.*;
import java.awt.*;

public class BorderGapExample {
    public static void main(String[] args) {

        JFrame frame = new JFrame("BorderLayout Gap");

        BorderLayout border = new BorderLayout(20,10);

        frame.setLayout(border);

        frame.add(new JButton("Top"), BorderLayout.NORTH);
        frame.add(new JButton("Bottom"), BorderLayout.SOUTH);
        frame.add(new JButton("Right"), BorderLayout.EAST);
        frame.add(new JButton("Left"), BorderLayout.WEST);
        frame.add(new JButton("Center"), BorderLayout.CENTER);

        frame.setSize(400,300);
        frame.setVisible(true);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}