package bai4;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Balls extends Thread {
    private JPanel box;
    private static final int XSIZE = 10;
    private static final int YSIZE = 10;
    private int x = 0;
    private int y = 0;
    private int dx = 2;
    private int dy = 2;

    public Balls(JPanel p) {
        box = p;
    }

    public void draw() {
        Graphics g = box.getGraphics();
        if (g == null) {
            return;
        }
        g.fillOval(x, y, XSIZE, YSIZE);
        g.dispose();
    }

    public void move() {
        Graphics g = box.getGraphics();
        if (g == null) {
            return;
        }
        g.setXORMode(Color.GREEN);
        g.fillOval(x, y, XSIZE, YSIZE);

        x += dx;
        y += dy;
        Dimension d = box.getSize();

        if (x < 0) {
            x = 0;
            dx = -dx;
        }
        if (x + XSIZE >= d.getWidth()) {
            x = Math.max(0, (int) d.getWidth() - XSIZE);
            dx = -dx;
        }
        if (y < 0) {
            y = 0;
            dy = -dy;
        }
        if (y + YSIZE >= d.getHeight()) {
            y = Math.max(0, (int) d.getHeight() - YSIZE);
            dy = -dy;
        }

        g.fillOval(x, y, XSIZE, YSIZE);
        g.dispose();
    }

    @Override
    public void run() {
        draw();
        for (int i = 0; i < 5000; i++) {
            move();
            try {
                sleep(5);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(null, ex.toString(), "Thong bao loi", JOptionPane.ERROR_MESSAGE);
                break;
            }
        }
    }
}
