package bai4;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class frmBalls extends JFrame {
    private static final long serialVersionUID = 1L;

    private JPanel canvas;

    public frmBalls() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Bài 4.2.2 - MultiThread Balls");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 360);
        setLocationRelativeTo(null);

        canvas = new JPanel();
        canvas.setBackground(Color.WHITE);
        canvas.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JButton btnStart = new JButton("Start");
        btnStart.addActionListener(e -> {
            Balls b = new Balls(canvas);
            b.start();
        });

        setLayout(new BorderLayout(6, 6));
        add(canvas, BorderLayout.CENTER);
        add(btnStart, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmBalls().setVisible(true));
    }
}
