
package simrskhanza;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.TableCellRenderer;

public class RendererJenisBayar extends JPanel
        implements TableCellRenderer {

    private static final long serialVersionUID = 1L;

    private final Connection koneksi;
    private final TableCellRenderer rendererWarna;
    private final int kolomNoRawat;
    private final String jenisPelayanan;

    private final Map<String, Boolean> cacheSEP = new HashMap<>();

    private final JLabel lblJenisBayar = new JLabel();
    private final JLabel lblBadge = new JLabel();

    public RendererJenisBayar(
            Connection koneksi,
            TableCellRenderer rendererWarna,
            int kolomNoRawat,
            String jenisPelayanan) {

        this.koneksi = koneksi;
        this.rendererWarna = rendererWarna;
        this.kolomNoRawat = kolomNoRawat;
        this.jenisPelayanan = jenisPelayanan;

        setLayout(new BorderLayout(6, 0));
        setOpaque(true);

        add(lblJenisBayar, BorderLayout.CENTER);
        add(lblBadge, BorderLayout.EAST);
    }

    private Boolean cekSEP(String noRawat) {
        if (noRawat == null || noRawat.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT 1 FROM bridging_sep "
                   + "WHERE no_rawat = ? "
                   + "AND jnspelayanan = ? "
                   + "LIMIT 1";

        try (PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, noRawat);
            ps.setString(2, jenisPelayanan);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.err.println(
                    "Gagal cek SEP untuk No.Rawat "
                    + noRawat + ": " + e.getMessage()
            );

            return null;
        }
    }

    public void bersihkanCacheSEP() {
        cacheSEP.clear();
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        Component dasar =
                rendererWarna.getTableCellRendererComponent(
                        table,
                        value,
                        isSelected,
                        hasFocus,
                        row,
                        column
                );

        setBackground(dasar.getBackground());
        setForeground(dasar.getForeground());

        lblJenisBayar.setText(
                value == null ? "" : value.toString()
        );
        lblJenisBayar.setFont(table.getFont());
        lblJenisBayar.setForeground(dasar.getForeground());
        lblJenisBayar.setOpaque(false);

        lblBadge.setOpaque(true);
        lblBadge.setForeground(Color.WHITE);
        lblBadge.setFont(new Font("Tahoma", Font.BOLD, 9));
        lblBadge.setHorizontalAlignment(SwingConstants.CENTER);
        lblBadge.setBorder(
                BorderFactory.createEmptyBorder(3, 6, 3, 6)
        );

        int modelRow = table.convertRowIndexToModel(row);

        Object obj = table.getModel().getValueAt(
                modelRow,
                kolomNoRawat
        );

        String noRawat = obj == null ? "" : obj.toString();

        Boolean ada = cacheSEP.get(noRawat);

        if (ada == null && !cacheSEP.containsKey(noRawat)) {
            ada = cekSEP(noRawat);

            // Hanya simpan hasil valid ke cache.
            // Error query tidak dianggap SEP belum.
            if (ada != null) {
                cacheSEP.put(noRawat, ada);
            }
        }

        if (ada == null) {
            lblBadge.setText("SEP ?");
            lblBadge.setBackground(Color.GRAY);

        } else if (ada) {
            lblBadge.setText("SEP Sudah");
            lblBadge.setBackground(new Color(0, 170, 35));

        } else {
            lblBadge.setText("SEP Belum");
            lblBadge.setBackground(Color.RED);
        }

        return this;
    }
}
