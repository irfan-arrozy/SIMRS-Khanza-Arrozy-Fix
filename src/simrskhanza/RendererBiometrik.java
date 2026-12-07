
package simrskhanza;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class RendererBiometrik extends JPanel
        implements TableCellRenderer {

    private final JLabel lblNoRawat = new JLabel();
    private final JLabel lblStatus = new JLabel();

    private final Map<String, String> statusBiometrik;

    public RendererBiometrik(Map<String, String> statusBiometrik) {
        this.statusBiometrik = statusBiometrik;

        setLayout(new BorderLayout(5, 0));
        setOpaque(true);

        lblNoRawat.setOpaque(false);

        lblStatus.setOpaque(true);
        lblStatus.setFont(
            lblStatus.getFont().deriveFont(Font.BOLD, 10f)
        );
        lblStatus.setBorder(
            BorderFactory.createEmptyBorder(3, 5, 3, 5)
        );

        JPanel panelStatus = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 0, 0)
        );
        panelStatus.setOpaque(false);
        panelStatus.add(lblStatus);

        add(lblNoRawat, BorderLayout.WEST);
        add(panelStatus, BorderLayout.CENTER);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        String noRawat = value == null
                ? ""
                : value.toString();

        lblNoRawat.setText(noRawat);

        String status = statusBiometrik == null
                ? null
                : statusBiometrik.get(noRawat);

        if ("SUDAH".equalsIgnoreCase(status)) {
            lblStatus.setText("Sudah Rekam Biometrik");
            lblStatus.setBackground(new Color(212, 237, 218));
            lblStatus.setForeground(new Color(21, 87, 36));

        } else if ("BELUM".equalsIgnoreCase(status)) {
            lblStatus.setText("Belum Rekam Biometrik");
            lblStatus.setBackground(new Color(248, 215, 218));
            lblStatus.setForeground(new Color(114, 28, 36));

        } else {
            lblStatus.setText("Belum Diperiksa");
            lblStatus.setBackground(new Color(230, 230, 230));
            lblStatus.setForeground(new Color(80, 80, 80));
        }

        if (isSelected) {
            setBackground(table.getSelectionBackground());
            lblNoRawat.setForeground(table.getSelectionForeground());
        } else {
            setBackground(table.getBackground());
            lblNoRawat.setForeground(table.getForeground());
        }

        return this;
    }
}
