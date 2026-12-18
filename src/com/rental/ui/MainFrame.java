package com.rental.ui;

import com.rental.dao.KameraDAO;
import com.rental.model.Kamera;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private final KameraDAO kameraDAO = new KameraDAO();
    private final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"ID", "Kode Unit", "Merek & Model", "Kategori", "Tarif/Hari", "Status"}, 0
    );
    private final JTable table = new JTable(tableModel);

    private final JTextField txtKode = new JTextField(8);
    private final JTextField txtModel = new JTextField(14);
    private final JComboBox<String> cmbKategori = new JComboBox<>(
        new String[]{"DSLR", "Mirrorless", "ActionCam", "Camcorder"}
    );
    private final JTextField txtTarif = new JTextField(9);
    private final JComboBox<String> cmbStatus = new JComboBox<>(
        new String[]{"Tersedia", "Disewa", "Perawatan"}
    );

    public MainFrame() {
        setTitle("UAS PBO - Rental Kamera (JDBC + Swing)");
        setSize(820, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        formPanel.add(new JLabel("Kode:"));
        formPanel.add(txtKode);
        formPanel.add(new JLabel("Model:"));
        formPanel.add(txtModel);
        formPanel.add(new JLabel("Kategori:"));
        formPanel.add(cmbKategori);
        formPanel.add(new JLabel("Tarif:"));
        formPanel.add(txtTarif);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(cmbStatus);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnHapus = new JButton("Hapus");
        formPanel.add(btnSimpan);
        formPanel.add(btnRefresh);
        formPanel.add(btnHapus);

        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpanKamera());
        btnRefresh.addActionListener(e -> muatData());
        btnHapus.addActionListener(e -> hapusKamera());

        muatData();
    }

    private void muatData() {
        tableModel.setRowCount(0);
        try {
            List<Kamera> list = kameraDAO.findAll();
            for (Kamera k : list) {
                tableModel.addRow(new Object[]{
                    k.getId(), k.getKodeUnit(), k.getMerekModel(),
                    k.getKategori(), k.getTarifHarian(), k.getStatus()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    private void simpanKamera() {
        try {
            Kamera k = new Kamera();
            k.setKodeUnit(txtKode.getText().trim());
            k.setMerekModel(txtModel.getText().trim());
            k.setKategori((String) cmbKategori.getSelectedItem());
            k.setTarifHarian(new BigDecimal(txtTarif.getText().trim()));
            k.setStatus((String) cmbStatus.getSelectedItem());

            if (kameraDAO.insert(k)) {
                JOptionPane.showMessageDialog(this, "Kamera tersimpan.");
                txtKode.setText("");
                txtModel.setText("");
                txtTarif.setText("");
                muatData();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + ex.getMessage());
        }
    }

    private void hapusKamera() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris kamera dulu.");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        try {
            if (kameraDAO.deleteById(id)) {
                muatData();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}