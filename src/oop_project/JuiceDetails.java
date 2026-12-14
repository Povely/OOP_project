package oop_project;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

// صفحة التفاصيل لأي عصير جديد، بنفس ألوان وأزرار صفحات العصاير الأصلية
public class JuiceDetails extends JFrame {

    private final JLabel title = new JLabel("", JLabel.CENTER);
    private final JTextArea description = new JTextArea();
    private String key = "";

    public JuiceDetails() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(new Color(252, 252, 237));
        title.setFont(new Font("Tahoma", Font.BOLD, 36));
        description.setFont(new Font("Monospaced", Font.ITALIC, 24));
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setEditable(false);

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.add(button("Customize", () -> Main.openCustomize(this, Main.menuJuiceKeys.indexOf(key))));
        buttons.add(button("Back to Menu", () -> Main.go(this, Main.menuPage)));
        buttons.add(button("Add to favorites", () -> Main.addToFavorites(this, key)));
        buttons.add(button("Home", () -> Main.go(this, Main.homePage)));

        root.add(title, BorderLayout.NORTH);
        root.add(new JScrollPane(description), BorderLayout.CENTER);
        root.add(buttons, BorderLayout.SOUTH);
        setContentPane(root);
        setSize(700, 500);
    }

    void open(String juiceKey) {
        key = juiceKey;
        int i = Main.menuJuiceKeys.indexOf(juiceKey);
        title.setText(Main.menuJuiceNames.get(i));
        description.setText(Main.menuJuiceDescriptions.get(i));
    }

    private JButton button(String text, Runnable action) {
        JButton b = new JButton(text);
        b.setBackground(new Color(0, 153, 153));
        b.setFont(new Font("SansSerif", Font.BOLD, 18));
        b.addActionListener(e -> action.run());
        return b;
    }
}
