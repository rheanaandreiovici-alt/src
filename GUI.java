import javax.swing.*;
import java.awt.*;

public class GUI {

    public Cookie logic;
    public JFrame frame;
    public JLabel label;
    public JButton cookieButton;
    public JButton upgradeButton;
    ImageIcon image = new ImageIcon("cookie.png");

    public GUI() {
        logic = new Cookie();

        frame = new JFrame("Cookie Crash");

        cookieButton = new JButton("Click Me, cookieIcon");
        cookieButton.addActionListener(e -> {
            logic.addCookie();
            updateDisplay();

        ImageIcon cookieIcon = new ImageIcon("cookie.png");
        ImageIcon upgradeIcon = new ImageIcon("upgrade.png");
        });

        label = new JLabel("0 clicks");

        JPanel panel = new JPanel(new GridLayout(4,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(Color.PINK);

        panel.add(label);
        panel.add(cookieButton);
        panel.add(upgradeButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.setIconImage(image.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);

    }

    public void updateDisplay() {
        label.setText("Cookie: " + logic.getCount());
        upgradeButton.setText("Upgrade Cost: " + logic.getUpgradeCost());
    }

}