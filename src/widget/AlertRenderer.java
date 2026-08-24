package widget;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class AlertRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        Component c = super.getTableCellRendererComponent(
                table,
                value,
                isSelected,
                hasFocus,
                row,
                column);

        if (isSelected) {
            return c;
        }

        // Default
        c.setBackground(Color.WHITE);
        c.setForeground(Color.BLACK);
        c.setFont(new Font("Tahoma", Font.PLAIN, 12));

        String level = table.getValueAt(row, 0).toString();

        switch (level) {

            case "HIGH":

                c.setBackground(new Color(255, 210, 210));
                c.setForeground(new Color(180, 0, 0));
                c.setFont(new Font("Tahoma", Font.BOLD, 12));

                break;

            case "MEDIUM":

                c.setBackground(new Color(255, 245, 200));
                c.setForeground(new Color(160, 90, 0));

                break;

            case "INFO":

                c.setBackground(new Color(220, 245, 220));
                c.setForeground(new Color(0, 120, 0));

                break;

            case "NORMAL":

                c.setBackground(new Color(230, 240, 255));
                c.setForeground(new Color(0, 60, 150));

                break;

        }

        return c;
    }

}