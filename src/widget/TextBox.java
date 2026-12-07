package widget;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author usu
 */
public class TextBox extends usu.widget.TextBox {

    private static final long serialVersionUID = 1L;

    /**
     * Radius sudut TextBox.
     * Semakin kecil semakin kotak.
     */
    private static final int CORNER_RADIUS = 10;

    public TextBox() {
        super();

        setFont(new java.awt.Font("Tahoma", 0, 11));

        setSelectionColor(new Color(255, 252, 252));
        setSelectedTextColor(new Color(255, 0, 0));

        setForeground(new Color(50, 50, 50));
        setBackground(new Color(255, 255, 255));

        setHorizontalAlignment(LEFT);

        setOpaque(false);

        /*
         * Padding:
         * atas    = 5
         * kiri    = 10
         * bawah   = 5
         * kanan   = 10
         */
        setBorder(new EmptyBorder(5, 10, 5, 10));

        setSize(WIDTH, 23);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        try {

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            /*
             * ======================================================
             * BACKGROUND
             * ======================================================
             */

            if (isEnabled()) {

                Color transparentWhite =
                    new Color(255, 255, 255, 0);

                Color white =
                    new Color(255, 255, 255, 255);

                GradientPaint gradient = new GradientPaint(
                    0,
                    0,
                    transparentWhite,
                    0,
                    getHeight() / 2,
                    white
                );

                g2.setPaint(gradient);

                g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    CORNER_RADIUS,
                    CORNER_RADIUS
                );

            } else {

                Color disabled =
                    new Color(255, 255, 255, 77);

                g2.setColor(disabled);

                g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    CORNER_RADIUS,
                    CORNER_RADIUS
                );
            }

            /*
             * ======================================================
             * BORDER
             * ======================================================
             */

            g2.setColor(new Color(180, 100, 100));

            g2.drawRoundRect(
                0,
                0,
                getWidth() - 1,
                getHeight() - 1,
                CORNER_RADIUS,
                CORNER_RADIUS
            );

        } finally {
            g2.dispose();
        }

        /*
         * Menggambar teks, cursor, selection, dll.
         */
        super.paintComponent(g);
    }
}
