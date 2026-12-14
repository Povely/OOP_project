package oop_project;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// شاشة الأدمن: عرض العصاير وإضافة وتعديل وحذف
public class MenuManagement extends JFrame {

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Name", "Category", "Price (EGP)", "Available"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    public MenuManagement() {
        setTitle("Menu Management");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(new Color(255, 204, 153));

        JLabel title = new JLabel("Menu Management", JLabel.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 30));
        root.add(title, BorderLayout.NORTH);
        table.setRowHeight(26);
        root.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.add(button("Add", new Color(0, 153, 51), () -> openForm(-1)));
        buttons.add(button("Edit", new Color(255, 102, 0), () -> {
            int row = selected();
            if (row != -1) {
                openForm(row);
            }
        }));
        buttons.add(button("Delete", new Color(238, 16, 60), () -> {
            int row = selected();
            if (row != -1 && JOptionPane.showConfirmDialog(this, "Delete " + Main.menuJuiceNames.get(row) + "?",
                    "Delete", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                Main.removeJuice(row);
                DataStore.save();
                refresh();
            }
        }));
        buttons.add(button("Dashboard", new Color(255, 102, 0), () -> Main.go(this, Main.dashboard)));
        root.add(buttons, BorderLayout.SOUTH);

        setContentPane(root);
        setSize(700, 500);
    }

    private JButton button(String text, Color color, Runnable action) {
        JButton b = new JButton(text);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.addActionListener(e -> action.run());
        return b;
    }

    private int selected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a juice first");
        }
        return row;
    }

    private void openForm(int index) {
        Main.addEditJuice.open(index);
        Main.go(this, Main.addEditJuice);
    }

    private void refresh() {
        model.setRowCount(0);
        for (int i = 0; i < Main.menuJuiceNames.size(); i++) {
            model.addRow(new Object[]{Main.menuJuiceNames.get(i), Main.menuJuiceCategories.get(i),
                Main.menuJuicePrices.get(i), Main.menuJuiceAvailable.get(i) ? "Yes" : "No"});
        }
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            refresh();
        }
        super.setVisible(visible);
    }
}
