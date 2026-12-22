package com.rental.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.BasicButtonUI;

public class LoginFrame extends JFrame {

    // Akun statis untuk keperluan tugas
    private static final String USERNAME = "admin";
    private static final char[] PASSWORD = "admin123".toCharArray();

    private final JTextField txtUsername = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);

    public LoginFrame() {
        super("Login - Rental Kamera");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Latar gradasi navy -> biru terang + gelombang halus
        JPanel background = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth();
                int h = getHeight();
                g2.setPaint(new GradientPaint(0, 0, new Color(10, 30, 68),
                        w, h, new Color(18, 112, 205)));
                g2.fillRect(0, 0, w, h);

                g2.setColor(new Color(255, 255, 255, 18));
                for (int i = 0; i < 2; i++) {
                    int y = h - 130 + (i * 45);
                    Path2D wave = new Path2D.Double();
                    wave.moveTo(0, y);
                    wave.curveTo(w * 0.3, y - 70, w * 0.6, y + 70, w, y - 30);
                    wave.lineTo(w, h);
                    wave.lineTo(0, h);
                    wave.closePath();
                    g2.fill(wave);
                }
                g2.dispose();
            }
        };

        // Kartu transparan seperti panel transaksi
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(12, 44, 96, 215));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.setColor(new Color(255, 255, 255, 45));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(28, 34, 30, 34));

        txtUsername.setBorder(BorderFactory.createEmptyBorder(9, 10, 9, 10));
        txtPassword.setBorder(BorderFactory.createEmptyBorder(9, 10, 9, 10));

        JButton btnLogin = new JButton("Masuk");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setBackground(new Color(37, 99, 235));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setUI(new BasicButtonUI());
        btnLogin.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        btnLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLogin.addActionListener(e -> login());

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;

        card.add(label("Rental Kamera", Font.BOLD, 24, Color.WHITE), c);
        c.insets = new Insets(0, 0, 20, 0);
        card.add(label("Studio Management", Font.PLAIN, 13, new Color(125, 205, 255)), c);
        c.insets = new Insets(6, 0, 4, 0);
        card.add(label("Username", Font.BOLD, 12, Color.WHITE), c);
        card.add(txtUsername, c);
        card.add(label("Password", Font.BOLD, 12, Color.WHITE), c);
        card.add(txtPassword, c);
        c.insets = new Insets(20, 0, 0, 0);
        card.add(btnLogin, c);

        background.add(card);
        setContentPane(background);
        getRootPane().setDefaultButton(btnLogin); // tombol Enter = Login
        setSize(760, 500);
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private static JLabel label(String text, int style, int size, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", style, size));
        l.setForeground(color);
        return l;
    }

    private void login() {
        String username = txtUsername.getText().trim();
        char[] password = txtPassword.getPassword();

        try {
            if (username.isEmpty() || password.length == 0) {
                JOptionPane.showMessageDialog(this, "Username dan password wajib diisi.",
                        "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (USERNAME.equals(username) && Arrays.equals(PASSWORD, password)) {
                new MainFrame().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Username atau password salah.",
                        "Login Gagal", JOptionPane.ERROR_MESSAGE);
                txtPassword.setText("");
                txtPassword.requestFocusInWindow();
            }
        } finally {
            Arrays.fill(password, '\0');
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}