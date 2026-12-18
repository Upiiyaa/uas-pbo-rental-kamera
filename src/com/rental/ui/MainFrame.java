package com.rental.ui;

import com.rental.dao.AksesorisDAO;
import com.rental.dao.KameraDAO;
import com.rental.dao.PelangganDAO;
import com.rental.dao.TransaksiSewaDAO;
import com.rental.model.Aksesoris;
import com.rental.model.DetailSewa;
import com.rental.model.Kamera;
import com.rental.model.Pelanggan;
import com.rental.model.TransaksiSewa;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private final KameraDAO kameraDAO = new KameraDAO();
    private final PelangganDAO pelangganDAO = new PelangganDAO();
    private final AksesorisDAO aksesorisDAO = new AksesorisDAO();
    private final TransaksiSewaDAO transaksiDAO = new TransaksiSewaDAO();

    // Tab Kamera
    private final DefaultTableModel kameraModel = new DefaultTableModel(
        new Object[]{"ID", "Kode Unit", "Merek & Model", "Kategori", "Tarif/Hari", "Status"}, 0
    );
    private final JTable kameraTable = new JTable(kameraModel);
    private final JTextField txtKodeCam = new JTextField(8);
    private final JTextField txtModelCam = new JTextField(14);
    private final JComboBox<String> cmbKategori = new JComboBox<>(
        new String[]{"DSLR", "Mirrorless", "ActionCam", "Camcorder"}
    );
    private final JTextField txtTarifCam = new JTextField(9);
    private final JComboBox<String> cmbStatusCam = new JComboBox<>(
        new String[]{"Tersedia", "Disewa", "Perawatan"}
    );
    private Integer selectedKameraId = null;

    // Tab Pelanggan
    private final DefaultTableModel pelangganModel = new DefaultTableModel(
        new Object[]{"ID", "Kode", "Nama", "No HP", "Alamat", "No Identitas"}, 0
    );
    private final JTable pelangganTable = new JTable(pelangganModel);
    private final JTextField txtKodePel = new JTextField(7);
    private final JTextField txtNamaPel = new JTextField(12);
    private final JTextField txtHpPel = new JTextField(10);
    private final JTextField txtAlamatPel = new JTextField(12);
    private final JTextField txtIdPel = new JTextField(10);

    // Tab Aksesoris
    private final DefaultTableModel aksesorisModel = new DefaultTableModel(
        new Object[]{"ID", "Kode Item", "Nama Item", "Tarif/Hari", "Stok"}, 0
    );
    private final JTable aksesorisTable = new JTable(aksesorisModel);
    private final JTextField txtKodeAks = new JTextField(8);
    private final JTextField txtNamaAks = new JTextField(14);
    private final JTextField txtTarifAks = new JTextField(9);
    private final JTextField txtStokAks = new JTextField(5);

    // Tab Transaksi Sewa
    private final DefaultTableModel transaksiModel = new DefaultTableModel(
        new Object[]{"ID", "Kode", "Pelanggan", "Tgl Sewa", "Jatuh Tempo", "Status", "Total"}, 0
    );
    private final JTable transaksiTable = new JTable(transaksiModel);

    public MainFrame() {
        setTitle("UAS PBO - Rental Kamera (JDBC + Swing)");
        setSize(980, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Kamera", buildKameraPanel());
        tabs.addTab("Pelanggan", buildPelangganPanel());
        tabs.addTab("Aksesoris", buildAksesorisPanel());
        tabs.addTab("Transaksi Sewa", buildTransaksiPanel());

        add(tabs, BorderLayout.CENTER);

        muatKamera();
        muatPelanggan();
        muatAksesoris();
        muatTransaksi();
    }

    private JPanel buildKameraPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));

        form.add(new JLabel("Kode:"));
        form.add(txtKodeCam);
        form.add(new JLabel("Model:"));
        form.add(txtModelCam);
        form.add(new JLabel("Kategori:"));
        form.add(cmbKategori);
        form.add(new JLabel("Tarif:"));
        form.add(txtTarifCam);
        form.add(new JLabel("Status:"));
        form.add(cmbStatusCam);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnUpdate = new JButton("Update");
        JButton btnHapus = new JButton("Hapus");
        JButton btnRefresh = new JButton("Refresh");
        form.add(btnSimpan);
        form.add(btnUpdate);
        form.add(btnHapus);
        form.add(btnRefresh);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(kameraTable), BorderLayout.CENTER);

        kameraTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && kameraTable.getSelectedRow() != -1) {
                int row = kameraTable.getSelectedRow();
                selectedKameraId = (int) kameraModel.getValueAt(row, 0);
                txtKodeCam.setText(String.valueOf(kameraModel.getValueAt(row, 1)));
                txtModelCam.setText(String.valueOf(kameraModel.getValueAt(row, 2)));
                cmbKategori.setSelectedItem(String.valueOf(kameraModel.getValueAt(row, 3)));
                txtTarifCam.setText(String.valueOf(kameraModel.getValueAt(row, 4)));
                cmbStatusCam.setSelectedItem(String.valueOf(kameraModel.getValueAt(row, 5)));
            }
        });

        btnSimpan.addActionListener(e -> simpanKamera());
        btnUpdate.addActionListener(e -> updateKamera());
        btnHapus.addActionListener(e -> hapusKamera());
        btnRefresh.addActionListener(e -> {
            resetFormKamera();
            muatKamera();
        });

        return panel;
    }

    private JPanel buildPelangganPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));

        form.add(new JLabel("Kode:"));
        form.add(txtKodePel);
        form.add(new JLabel("Nama:"));
        form.add(txtNamaPel);
        form.add(new JLabel("No HP:"));
        form.add(txtHpPel);
        form.add(new JLabel("Alamat:"));
        form.add(txtAlamatPel);
        form.add(new JLabel("NIK/KTP:"));
        form.add(txtIdPel);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnHapus = new JButton("Hapus");
        JButton btnRefresh = new JButton("Refresh");
        form.add(btnSimpan);
        form.add(btnHapus);
        form.add(btnRefresh);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(pelangganTable), BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpanPelanggan());
        btnHapus.addActionListener(e -> hapusPelanggan());
        btnRefresh.addActionListener(e -> muatPelanggan());

        return panel;
    }

    private JPanel buildAksesorisPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));

        form.add(new JLabel("Kode:"));
        form.add(txtKodeAks);
        form.add(new JLabel("Nama:"));
        form.add(txtNamaAks);
        form.add(new JLabel("Tarif:"));
        form.add(txtTarifAks);
        form.add(new JLabel("Stok:"));
        form.add(txtStokAks);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnHapus = new JButton("Hapus");
        JButton btnRefresh = new JButton("Refresh");
        form.add(btnSimpan);
        form.add(btnHapus);
        form.add(btnRefresh);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(aksesorisTable), BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpanAksesoris());
        btnHapus.addActionListener(e -> hapusAksesoris());
        btnRefresh.addActionListener(e -> muatAksesoris());

        return panel;
    }

    private JPanel buildTransaksiPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JTextField txtKodeTrx = new JTextField(9);
        JTextField txtPelangganId = new JTextField(4);
        JTextField txtKameraId = new JTextField(4);
        JTextField txtAksId = new JTextField(4);
        JTextField txtHari = new JTextField(3);
        JTextField txtSubtotal = new JTextField(8);

        form.add(new JLabel("Kode:"));
        form.add(txtKodeTrx);
        form.add(new JLabel("ID Pelanggan:"));
        form.add(txtPelangganId);
        form.add(new JLabel("ID Kamera:"));
        form.add(txtKameraId);
        form.add(new JLabel("ID Aks:"));
        form.add(txtAksId);
        form.add(new JLabel("Hari:"));
        form.add(txtHari);
        form.add(new JLabel("Subtotal:"));
        form.add(txtSubtotal);

        JButton btnBuat = new JButton("Simpan Sewa");
        JButton btnRefresh = new JButton("Refresh");
        form.add(btnBuat);
        form.add(btnRefresh);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(transaksiTable), BorderLayout.CENTER);

        btnBuat.addActionListener(e -> {
            try {
                int hari = Integer.parseInt(txtHari.getText().trim());
                LocalDate tglSewa = LocalDate.now();

                TransaksiSewa trx = new TransaksiSewa();
                trx.setKodeTransaksi(txtKodeTrx.getText().trim());
                trx.setPelangganId(Integer.parseInt(txtPelangganId.getText().trim()));
                trx.setTglSewa(tglSewa);
                trx.setTglJatuhTempo(tglSewa.plusDays(hari));

                DetailSewa det = new DetailSewa();
                det.setKameraId(Integer.parseInt(txtKameraId.getText().trim()));
                String aksRaw = txtAksId.getText().trim();
                det.setAksesorisId(aksRaw.isEmpty() ? null : Integer.parseInt(aksRaw));
                det.setJumlahHari(hari);
                det.setSubtotal(new BigDecimal(txtSubtotal.getText().trim()));

                int idBaru = transaksiDAO.buatTransaksi(trx, det);
                JOptionPane.showMessageDialog(this, "Transaksi tersimpan (ID: " + idBaru + ").");
                txtKodeTrx.setText("");
                txtPelangganId.setText("");
                txtKameraId.setText("");
                txtAksId.setText("");
                txtHari.setText("");
                txtSubtotal.setText("");
                muatTransaksi();
                muatKamera();
                muatAksesoris();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Gagal transaksi: " + ex.getMessage());
            }
        });

        btnRefresh.addActionListener(e -> muatTransaksi());
        return panel;
    }

    private void muatKamera() {
        kameraModel.setRowCount(0);
        try {
            List<Kamera> list = kameraDAO.findAll();
            for (Kamera k : list) {
                kameraModel.addRow(new Object[]{
                    k.getId(), k.getKodeUnit(), k.getMerekModel(),
                    k.getKategori(), k.getTarifHarian(), k.getStatus()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat kamera: " + ex.getMessage());
        }
    }

    private void simpanKamera() {
        try {
            Kamera k = new Kamera();
            k.setKodeUnit(txtKodeCam.getText().trim());
            k.setMerekModel(txtModelCam.getText().trim());
            k.setKategori((String) cmbKategori.getSelectedItem());
            k.setTarifHarian(new BigDecimal(txtTarifCam.getText().trim()));
            k.setStatus((String) cmbStatusCam.getSelectedItem());

            if (kameraDAO.insert(k)) {
                JOptionPane.showMessageDialog(this, "Kamera tersimpan.");
                resetFormKamera();
                muatKamera();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan kamera: " + ex.getMessage());
        }
    }

    private void updateKamera() {
        if (selectedKameraId == null) {
            JOptionPane.showMessageDialog(this, "Klik baris kamera yang mau di-update dulu.");
            return;
        }
        try {
            Kamera k = new Kamera();
            k.setId(selectedKameraId);
            k.setKodeUnit(txtKodeCam.getText().trim());
            k.setMerekModel(txtModelCam.getText().trim());
            k.setKategori((String) cmbKategori.getSelectedItem());
            k.setTarifHarian(new BigDecimal(txtTarifCam.getText().trim()));
            k.setStatus((String) cmbStatusCam.getSelectedItem());

            if (kameraDAO.update(k)) {
                JOptionPane.showMessageDialog(this, "Kamera berhasil di-update.");
                resetFormKamera();
                muatKamera();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal update kamera: " + ex.getMessage());
        }
    }

    private void hapusKamera() {
        int row = kameraTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris kamera dulu.");
            return;
        }
        int id = (int) kameraModel.getValueAt(row, 0);
        try {
            if (kameraDAO.deleteById(id)) {
                resetFormKamera();
                muatKamera();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus kamera: " + ex.getMessage());
        }
    }

    private void resetFormKamera() {
        selectedKameraId = null;
        txtKodeCam.setText("");
        txtModelCam.setText("");
        txtTarifCam.setText("");
        cmbStatusCam.setSelectedIndex(0);
        kameraTable.clearSelection();
    }

    private void muatPelanggan() {
        pelangganModel.setRowCount(0);
        try {
            for (Pelanggan p : pelangganDAO.findAll()) {
                pelangganModel.addRow(new Object[]{
                    p.getId(), p.getKodePelanggan(), p.getNama(),
                    p.getNoHp(), p.getAlamat(), p.getNoIdentitas()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat pelanggan: " + ex.getMessage());
        }
    }

    private void simpanPelanggan() {
        try {
            Pelanggan p = new Pelanggan();
            p.setKodePelanggan(txtKodePel.getText().trim());
            p.setNama(txtNamaPel.getText().trim());
            p.setNoHp(txtHpPel.getText().trim());
            p.setAlamat(txtAlamatPel.getText().trim());
            p.setNoIdentitas(txtIdPel.getText().trim());

            if (pelangganDAO.insert(p)) {
                txtKodePel.setText("");
                txtNamaPel.setText("");
                txtHpPel.setText("");
                txtAlamatPel.setText("");
                txtIdPel.setText("");
                muatPelanggan();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan pelanggan: " + ex.getMessage());
        }
    }

    private void hapusPelanggan() {
        int row = pelangganTable.getSelectedRow();
        if (row == -1) return;
        int id = (int) pelangganModel.getValueAt(row, 0);
        try {
            if (pelangganDAO.deleteById(id)) muatPelanggan();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus pelanggan: " + ex.getMessage());
        }
    }

    private void muatAksesoris() {
        aksesorisModel.setRowCount(0);
        try {
            for (Aksesoris a : aksesorisDAO.findAll()) {
                aksesorisModel.addRow(new Object[]{
                    a.getId(), a.getKodeItem(), a.getNamaItem(),
                    a.getTarifHarian(), a.getStok()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat aksesoris: " + ex.getMessage());
        }
    }

    private void simpanAksesoris() {
        try {
            Aksesoris a = new Aksesoris();
            a.setKodeItem(txtKodeAks.getText().trim());
            a.setNamaItem(txtNamaAks.getText().trim());
            a.setTarifHarian(new BigDecimal(txtTarifAks.getText().trim()));
            a.setStok(Integer.parseInt(txtStokAks.getText().trim()));

            if (aksesorisDAO.insert(a)) {
                txtKodeAks.setText("");
                txtNamaAks.setText("");
                txtTarifAks.setText("");
                txtStokAks.setText("");
                muatAksesoris();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan aksesoris: " + ex.getMessage());
        }
    }

    private void hapusAksesoris() {
        int row = aksesorisTable.getSelectedRow();
        if (row == -1) return;
        int id = (int) aksesorisModel.getValueAt(row, 0);
        try {
            if (aksesorisDAO.deleteById(id)) muatAksesoris();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus aksesoris: " + ex.getMessage());
        }
    }

    private void muatTransaksi() {
        transaksiModel.setRowCount(0);
        try {
            for (String[] row : transaksiDAO.findRiwayat()) {
                transaksiModel.addRow(row);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat transaksi: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}