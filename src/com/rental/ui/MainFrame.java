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
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.awt.LinearGradientPaint;
import java.awt.RadialGradientPaint;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.awt.geom.RoundRectangle2D;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JViewport;
import javax.swing.RowFilter;
import javax.swing.Scrollable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.text.JTextComponent;

public class MainFrame extends JFrame {

    // ====================== DESIGN TOKENS (deep blue theme) ======================
    private static final Color BG_TOP = new Color(0x08, 0x24, 0x57);
    private static final Color BG_MID = new Color(0x0B, 0x4D, 0xB0);
    private static final Color BG_BOT = new Color(0x0E, 0x7F, 0xD0);

    private static final Color SIDEBAR_TOP = new Color(0x05, 0x13, 0x36);
    private static final Color SIDEBAR_BOT = new Color(0x0A, 0x2A, 0x6E);
    private static final Color SIDEBAR_HOVER = new Color(255, 255, 255, 20);
    private static final Color SIDEBAR_SELECTED = new Color(0x3B, 0x82, 0xF6, 80);

    private static final Color ACCENT = new Color(0x38, 0xBD, 0xF8);
    private static final Color ACCENT_DARK = new Color(0x25, 0x63, 0xEB);

    private static final Color CARD_BG = new Color(0x0E, 0x2A, 0x5C);
    private static final Color CARD_BORDER = new Color(0x2A, 0x4F, 0x94);
    private static final Color GLASS = new Color(255, 255, 255, 30);
    private static final Color GLASS_BORDER = new Color(255, 255, 255, 70);

    private static final Color TEXT_PRIMARY = new Color(0xF1, 0xF5, 0xFF);
    private static final Color TEXT_MUTED = new Color(0xA5, 0xBE, 0xEA);
    private static final Color TEXT_CODE = new Color(0x7D, 0xD3, 0xFC);
    private static final Color INPUT_TEXT = new Color(0x0F, 0x17, 0x2A);
    private static final Color INPUT_BORDER = new Color(0x9D, 0xB6, 0xE0);

    private static final Color ROW_A = new Color(0x0F, 0x2D, 0x61);
    private static final Color ROW_B = new Color(0x12, 0x37, 0x70);
    private static final Color ROW_SELECT = new Color(0x1F, 0x5F, 0xD6);
    private static final Color HEADER_BG = new Color(0x0A, 0x21, 0x50);

    private static final Color BTN_PRIMARY = new Color(0x25, 0x63, 0xEB);
    private static final Color BTN_SECONDARY = new Color(0x08, 0x91, 0xB2);
    private static final Color BTN_DANGER = new Color(0xDC, 0x26, 0x26);
    private static final Color BTN_NEUTRAL = new Color(255, 255, 255, 40);

    private static final String FF = "Segoe UI";
    private static final Font FONT_H1 = new Font(FF, Font.BOLD, 21);
    private static final Font FONT_H2 = new Font(FF, Font.BOLD, 16);
    private static final Font FONT_SUB = new Font(FF, Font.PLAIN, 12);
    private static final Font FONT_UI = new Font(FF, Font.PLAIN, 13);
    private static final Font FONT_BOLD = new Font(FF, Font.BOLD, 13);
    private static final Font FONT_SMALL_BOLD = new Font(FF, Font.BOLD, 11);
    private static final Font FONT_STAT = new Font(FF, Font.BOLD, 28);
    private static final Font FONT_MONO = new Font("Consolas", Font.PLAIN, 13);

    private static final Locale ID = Locale.forLanguageTag("id-ID");

    private static final int FORM_WIDTH = 380;

    // ====================== DAO ======================
    private final KameraDAO kameraDAO = new KameraDAO();
    private final PelangganDAO pelangganDAO = new PelangganDAO();
    private final AksesorisDAO aksesorisDAO = new AksesorisDAO();
    private final TransaksiSewaDAO transaksiDAO = new TransaksiSewaDAO();

    // ====================== NAVIGASI ======================
    private static final String[] PAGE_KEYS = {"kamera", "pelanggan", "aksesoris", "transaksi"};
    private static final String[] PAGE_TITLES = {"Data Kamera", "Data Pelanggan", "Data Aksesoris", "Transaksi Sewa"};
    private static final String[] PAGE_SUBS = {
        "Kelola inventaris unit kamera, tarif harian, dan statusnya.",
        "Kelola data penyewa beserta kontak dan identitasnya.",
        "Kelola perlengkapan tambahan seperti lensa, tripod, dan baterai.",
        "Buat transaksi sewa baru dan pantau riwayat penyewaan."
    };
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel content = new JPanel(cardLayout);
    private final List<NavButton> navButtons = new ArrayList<>();
    private final JLabel lblPageTitle = new JLabel();
    private final JLabel lblPageSub = new JLabel();

    // ====================== STAT CARDS ======================
    private final StatCard statKamera = new StatCard("Total Kamera", new Color(0x60, 0xA5, 0xFA));
    private final StatCard statTersedia = new StatCard("Tersedia", new Color(0x34, 0xD3, 0x99));
    private final StatCard statDisewa = new StatCard("Sedang Disewa", new Color(0xFB, 0xBF, 0x24));
    private final StatCard statPelanggan = new StatCard("Pelanggan", new Color(0xA7, 0x8B, 0xFA));
    private final StatCard statTransaksi = new StatCard("Total Transaksi", new Color(0x22, 0xD3, 0xEE));

    // ====================== TAB KAMERA ======================
    private final DefaultTableModel kameraModel = new DefaultTableModel(
        new Object[]{"ID", "Kode Unit", "Merek & Model", "Kategori", "Tarif/Hari", "Status"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int col) { return false; }
    };
    private final JTable kameraTable = new JTable(kameraModel);
    private final JTextField txtKodeCam = new HintField(12, "mis. KMR-001");
    private final JTextField txtModelCam = new HintField(22, "mis. Canon EOS R6");
    private final JComboBox<String> cmbKategori = new JComboBox<>(
        new String[]{"DSLR", "Mirrorless", "ActionCam", "Camcorder"}
    );
    private final JTextField txtTarifCam = new HintField(12, "mis. 250000");
    private final JComboBox<String> cmbStatusCam = new JComboBox<>(
        new String[]{"Tersedia", "Disewa", "Perawatan"}
    );
    private Integer selectedKameraId = null;

    // ====================== TAB PELANGGAN ======================
    private final DefaultTableModel pelangganModel = new DefaultTableModel(
        new Object[]{"ID", "Kode", "Nama", "No HP", "Alamat", "No Identitas"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int col) { return false; }
    };
    private final JTable pelangganTable = new JTable(pelangganModel);
    private final JTextField txtKodePel = new HintField(12, "mis. PLG-001");
    private final JTextField txtNamaPel = new HintField(18, "Nama lengkap");
    private final JTextField txtHpPel = new HintField(14, "08xxxxxxxxxx");
    private final JTextField txtAlamatPel = new HintField(24, "Alamat lengkap");
    private final JTextField txtIdPel = new HintField(18, "16 digit NIK");

    // ====================== TAB AKSESORIS ======================
    private final DefaultTableModel aksesorisModel = new DefaultTableModel(
        new Object[]{"ID", "Kode Item", "Nama Item", "Tarif/Hari", "Stok"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int col) { return false; }
    };
    private final JTable aksesorisTable = new JTable(aksesorisModel);
    private final JTextField txtKodeAks = new HintField(12, "mis. AKS-001");
    private final JTextField txtNamaAks = new HintField(22, "mis. Lensa 50mm f/1.8");
    private final JTextField txtTarifAks = new HintField(12, "mis. 50000");
    private final JTextField txtStokAks = new HintField(8, "0");

    // ====================== TAB TRANSAKSI ======================
    private final DefaultTableModel transaksiModel = new DefaultTableModel(
        new Object[]{"ID", "Kode", "Pelanggan", "Tgl Sewa", "Jatuh Tempo", "Status", "Total"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int col) { return false; }
    };
    private final JTable transaksiTable = new JTable(transaksiModel);
    private final JTextField txtKodeTrx = new HintField(16, "Kode transaksi");
    private final JComboBox<Choice> cmbTrxPelanggan = new JComboBox<>();
    private final JComboBox<Choice> cmbTrxKamera = new JComboBox<>();
    private final JComboBox<Choice> cmbTrxAks = new JComboBox<>();
    private final JSpinner spnHari = new JSpinner(new SpinnerNumberModel(1, 1, 365, 1));
    private final JLabel lblTempo = new JLabel("-");
    private final JLabel lblTotal = new JLabel("Rp 0");
    private final JLabel lblRincian = new JLabel(" ");
    private BigDecimal currentSubtotal = BigDecimal.ZERO;

    private final JLabel lblStatusBar = new JLabel("Siap • Terhubung ke database lokal");

    // ====================== KONSTRUKTOR ======================
    public MainFrame() {
        setTitle("Rental Kamera Studio — UAS PBO (JDBC + Swing)");
        setSize(1360, 820);
        setMinimumSize(new Dimension(1120, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_TOP);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);

        JPanel right = new GradientPanel(new BorderLayout(), BG_TOP, BG_MID, BG_BOT);
        right.add(buildTopBar(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(0, 14));
        body.setOpaque(false);
        body.setBorder(new EmptyBorder(16, 28, 10, 28));
        body.add(buildStatsRow(), BorderLayout.NORTH);

        content.setOpaque(false);
        content.add(buildKameraPanel(), PAGE_KEYS[0]);
        content.add(buildPelangganPanel(), PAGE_KEYS[1]);
        content.add(buildAksesorisPanel(), PAGE_KEYS[2]);
        content.add(buildTransaksiPanel(), PAGE_KEYS[3]);
        body.add(content, BorderLayout.CENTER);

        right.add(body, BorderLayout.CENTER);
        right.add(buildStatusBar(), BorderLayout.SOUTH);
        add(right, BorderLayout.CENTER);

        styleTable(kameraTable, 5, 4);
        styleTable(pelangganTable, -1);
        styleTable(aksesorisTable, -1, 3);
        styleTable(transaksiTable, 5, 6);

        muatKamera();
        muatPelanggan();
        muatAksesoris();
        muatTransaksi();
        reloadTrxChoices();
        generateKodeTransaksi();
        updateRingkasan();
        showPage(0);
        lblStatusBar.setText("Siap • Terhubung ke database lokal");
    }

    // ====================== LAYOUT UTAMA ======================
    private JPanel buildSidebar() {
        JPanel side = new GradientPanel(new BorderLayout(), SIDEBAR_TOP, new Color(0x08, 0x20, 0x55), SIDEBAR_BOT);
        side.setPreferredSize(new Dimension(240, 0));

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBorder(new EmptyBorder(24, 16, 14, 16));

        JPanel brand = new JPanel(new BorderLayout(12, 0));
        brand.setOpaque(false);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        brand.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        brand.setBorder(new EmptyBorder(0, 4, 0, 0));
        brand.add(new LogoMark(), BorderLayout.WEST);

        JPanel brandText = new JPanel();
        brandText.setOpaque(false);
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));
        JLabel name = new JLabel("Rental Kamera");
        name.setFont(new Font(FF, Font.BOLD, 16));
        name.setForeground(Color.WHITE);
        JLabel tag = new JLabel("Studio Management");
        tag.setFont(FONT_SUB);
        tag.setForeground(new Color(0x93, 0xC5, 0xFD));
        brandText.add(Box.createVerticalGlue());
        brandText.add(name);
        brandText.add(tag);
        brandText.add(Box.createVerticalGlue());
        brand.add(brandText, BorderLayout.CENTER);

        JLabel menuLabel = new JLabel("MENU UTAMA");
        menuLabel.setFont(FONT_SMALL_BOLD);
        menuLabel.setForeground(new Color(0x7C, 0x93, 0xC4));
        menuLabel.setBorder(new EmptyBorder(0, 12, 0, 0));
        menuLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        top.add(brand);
        top.add(Box.createVerticalStrut(34));
        top.add(menuLabel);
        top.add(Box.createVerticalStrut(10));

        String[] labels = {"Kamera", "Pelanggan", "Aksesoris", "Transaksi Sewa"};
        for (int i = 0; i < labels.length; i++) {
            final int idx = i;
            NavButton nb = new NavButton(labels[i], i);
            nb.addActionListener(e -> showPage(idx));
            navButtons.add(nb);
            top.add(nb);
            top.add(Box.createVerticalStrut(4));
        }
        side.add(top, BorderLayout.NORTH);

        JPanel footerWrap = new JPanel(new BorderLayout());
        footerWrap.setOpaque(false);
        footerWrap.setBorder(new EmptyBorder(0, 16, 20, 16));
        RoundPanel footer = new RoundPanel(new BorderLayout(), new Color(255, 255, 255, 24), 14);
        footer.setBorder(new EmptyBorder(12, 14, 12, 14));
        JLabel db = new JLabel("<html><font color='#22C55E'>●</font>&nbsp; MariaDB / XAMPP<br>"
            + "<font color='#93C5FD' size='2'>Java Swing + JDBC</font></html>");
        db.setFont(FONT_SUB);
        db.setForeground(new Color(0xE2, 0xE8, 0xF0));
        footer.add(db, BorderLayout.CENTER);
        footerWrap.add(footer, BorderLayout.CENTER);
        side.add(footerWrap, BorderLayout.SOUTH);
        return side;
    }

    private JPanel buildTopBar() {
        RoundPanel bar = new RoundPanel(new BorderLayout(), new Color(5, 20, 60, 150), 0);
        bar.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 1, 0, new Color(255, 255, 255, 40)),
            new EmptyBorder(18, 28, 18, 28)
        ));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        lblPageTitle.setFont(FONT_H1);
        lblPageTitle.setForeground(Color.WHITE);
        lblPageSub.setFont(FONT_SUB);
        lblPageSub.setForeground(new Color(0xBF, 0xDB, 0xFE));
        left.add(lblPageTitle);
        left.add(Box.createVerticalStrut(3));
        left.add(lblPageSub);

        JPanel chips = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        chips.setOpaque(false);
        chips.add(new Chip("●  Database terhubung", new Color(0x10, 0xB9, 0x81, 70), new Color(0x6E, 0xE7, 0xB7)));
        chips.add(new Chip(LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", ID)),
            new Color(255, 255, 255, 36), new Color(0xDB, 0xEA, 0xFE)));

        JPanel chipWrap = new JPanel(new BorderLayout());
        chipWrap.setOpaque(false);
        chipWrap.add(chips, BorderLayout.NORTH);

        bar.add(left, BorderLayout.WEST);
        bar.add(chipWrap, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildStatsRow() {
        JPanel row = new JPanel(new GridLayout(1, 5, 14, 0));
        row.setOpaque(false);
        row.add(statKamera);
        row.add(statTersedia);
        row.add(statDisewa);
        row.add(statPelanggan);
        row.add(statTransaksi);
        return row;
    }

    private JPanel buildStatusBar() {
        RoundPanel bar = new RoundPanel(new BorderLayout(), new Color(5, 20, 60, 150), 0);
        bar.setBorder(new CompoundBorder(
            new MatteBorder(1, 0, 0, 0, new Color(255, 255, 255, 40)),
            new EmptyBorder(8, 28, 8, 28)
        ));
        lblStatusBar.setFont(FONT_SUB);
        lblStatusBar.setForeground(new Color(0xBF, 0xDB, 0xFE));
        bar.add(lblStatusBar, BorderLayout.WEST);
        JLabel ver = new JLabel("UAS PBO • v5.2");
        ver.setFont(FONT_SUB);
        ver.setForeground(new Color(0x7C, 0x93, 0xC4));
        bar.add(ver, BorderLayout.EAST);
        return bar;
    }

    private void showPage(int idx) {
        cardLayout.show(content, PAGE_KEYS[idx]);
        for (int i = 0; i < navButtons.size(); i++) navButtons.get(i).setSelectedNav(i == idx);
        lblPageTitle.setText(PAGE_TITLES[idx]);
        lblPageSub.setText(PAGE_SUBS[idx]);
        if (idx == 3) reloadTrxChoices();
    }

    private void setStatus(String text) {
        lblStatusBar.setText(text);
    }

    // ====================== HELPER KOMPONEN ======================

    /** Tabel besar di kiri, form di panel kanan (master-detail). */
    private JPanel buildMasterDetail(JPanel tableCard, JPanel formCard) {
        JPanel page = new JPanel(new BorderLayout(16, 0));
        page.setOpaque(false);
        formCard.setPreferredSize(new Dimension(FORM_WIDTH, 0));
        page.add(tableCard, BorderLayout.CENTER);
        page.add(formCard, BorderLayout.EAST);
        return page;
    }

    private JPanel buildFormCard(String title, String subtitle, FormBuilder fb, JPanel actions) {
        WaterCard card = new WaterCard(new BorderLayout());

        JPanel head = new JPanel();
        head.setOpaque(false);
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.setBorder(new EmptyBorder(20, 22, 10, 22));
        JLabel t = new JLabel(title);
        t.setFont(FONT_H2);
        t.setForeground(Color.WHITE);
        JLabel s = new JLabel("<html><div style='width:290px'>" + subtitle + "</div></html>");
        s.setFont(FONT_SUB);
        s.setForeground(new Color(0xBF, 0xDB, 0xFE));
        head.add(t);
        head.add(Box.createVerticalStrut(4));
        head.add(s);

        fb.panel.setBorder(new EmptyBorder(6, 22, 12, 22));
        JScrollPane sp = new JScrollPane(fb.panel,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sp.setBorder(null);
        sp.setOpaque(false);
        sp.getViewport().setOpaque(false);
        styleScroll(sp);
        // scrollbar transparan agar gradasi tetap terlihat
        sp.getVerticalScrollBar().setUI(new ModernScrollBarUI() {
            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle r) { }
        });
        sp.getVerticalScrollBar().setOpaque(false);
        sp.getVerticalScrollBar().setPreferredSize(new Dimension(8, 0));

        actions.setOpaque(false);
        actions.setBorder(new CompoundBorder(
            new MatteBorder(1, 0, 0, 0, new Color(255, 255, 255, 50)),
            new EmptyBorder(14, 22, 18, 22)
        ));

        card.add(head, BorderLayout.NORTH);
        card.add(sp, BorderLayout.CENTER);
        card.add(actions, BorderLayout.SOUTH);
        return card;
    }

    private JPanel buildTableCard(String title, JTable table) {
        CardPanel card = new CardPanel(new BorderLayout(0, 14), 16);

        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.setOpaque(false);
        JLabel t = new JLabel(title);
        t.setFont(FONT_H2);
        t.setForeground(Color.WHITE);
        Chip count = new Chip("0 data", new Color(0x38, 0xBD, 0xF8, 60), new Color(0x7D, 0xD3, 0xFC));
        left.add(t);
        left.add(count);

        HintField search = new HintField(22, "Cari data...");
        bar.add(left, BorderLayout.WEST);
        bar.add(search, BorderLayout.EAST);

        Runnable refreshCount = () -> count.setText(table.getRowCount() + " data");
        table.getModel().addTableModelListener(e -> SwingUtilities.invokeLater(refreshCount));

        TableRowSorter<TableModel> sorter = new TableRowSorter<>(table.getModel());
        table.setRowSorter(sorter);
        onChange(search, () -> {
            String q = search.getText().trim();
            sorter.setRowFilter(q.isEmpty() ? null : RowFilter.regexFilter("(?i)" + Pattern.quote(q)));
            SwingUtilities.invokeLater(refreshCount);
        });

        JScrollPane sp = new JScrollPane(table,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        sp.setBorder(new LineBorder(CARD_BORDER, 1, false));
        sp.getViewport().setBackground(ROW_A);
        styleScroll(sp);
        sp.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 12));
        sp.getHorizontalScrollBar().setUnitIncrement(24);
        // hitung ulang lebar kolom setiap ukuran jendela berubah
        sp.getViewport().addComponentListener(new ComponentAdapter() {
            @Override public void componentResized(ComponentEvent e) { fitColumns(table); }
        });

        card.add(bar, BorderLayout.NORTH);
        card.add(sp, BorderLayout.CENTER);
        return card;
    }

    private static void onChange(JTextComponent c, Runnable r) {
        c.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { r.run(); }
            @Override public void removeUpdate(DocumentEvent e) { r.run(); }
            @Override public void changedUpdate(DocumentEvent e) { r.run(); }
        });
    }

    private void styleScroll(JScrollPane sp) {
        sp.getVerticalScrollBar().setUI(new ModernScrollBarUI());
        sp.getHorizontalScrollBar().setUI(new ModernScrollBarUI());
        sp.getVerticalScrollBar().setPreferredSize(new Dimension(11, 0));
        sp.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 11));
        sp.getVerticalScrollBar().setUnitIncrement(16);
    }

    private static JLabel makeLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_BOLD);
        l.setForeground(new Color(0xBF, 0xDB, 0xFE));
        return l;
    }

    @SuppressWarnings("unchecked")
    private void styleCombo(JComboBox<?> combo) {
        combo.setFont(FONT_UI);
        combo.setBackground(Color.WHITE);
        combo.setForeground(INPUT_TEXT);
        combo.setPreferredSize(new Dimension(combo.getPreferredSize().width, 38));
        ((JComboBox<Object>) combo).setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (c instanceof JComponent && value != null) {
                    ((JComponent) c).setToolTipText(value.toString());
                }
                return c;
            }
        });
    }

    private JPanel actionGrid(int cols, JComponent... buttons) {
        JPanel p = new JPanel(new GridLayout(0, cols, 8, 8));
        p.setOpaque(false);
        for (JComponent b : buttons) p.add(b);
        return p;
    }

    private void styleTable(JTable table, int statusCol, int... moneyCols) {
        table.setFont(FONT_UI);
        table.setForeground(TEXT_PRIMARY);
        table.setBackground(ROW_A);
        table.setRowHeight(42);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(ROW_SELECT);
        table.setSelectionForeground(Color.WHITE);
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(t, v == null ? "" : v.toString().toUpperCase(), false, false, r, c);
                setOpaque(true);
                setBackground(HEADER_BG);
                setForeground(new Color(0x93, 0xC5, 0xFD));
                setFont(FONT_SMALL_BOLD);
                setHorizontalAlignment(isMoney(c, moneyCols) ? SwingConstants.RIGHT : (c == 0 ? SwingConstants.CENTER : SwingConstants.LEFT));
                setBorder(new CompoundBorder(new MatteBorder(0, 0, 1, 0, CARD_BORDER), new EmptyBorder(0, 14, 0, 14)));
                return this;
            }
        });

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Object shown = value;
                boolean money = isMoney(column, moneyCols);
                if (money && value != null) {
                    try {
                        shown = rupiah(new BigDecimal(value.toString()));
                    } catch (NumberFormatException ignored) {
                        shown = value;
                    }
                }
                Component c = super.getTableCellRendererComponent(tbl, shown, isSelected, false, row, column);
                setBorder(new EmptyBorder(0, 14, 0, 14));
                setHorizontalAlignment(money ? SwingConstants.RIGHT : (column == 0 ? SwingConstants.CENTER : SwingConstants.LEFT));
                c.setBackground(isSelected ? ROW_SELECT : (row % 2 == 0 ? ROW_A : ROW_B));
                if (column == 1) {
                    setFont(FONT_MONO);
                    c.setForeground(isSelected ? Color.WHITE : TEXT_CODE);
                } else if (column == 0) {
                    setFont(FONT_UI);
                    c.setForeground(isSelected ? Color.WHITE : TEXT_MUTED);
                } else if (money) {
                    setFont(FONT_BOLD);
                    c.setForeground(isSelected ? Color.WHITE : TEXT_PRIMARY);
                } else {
                    setFont(FONT_UI);
                    c.setForeground(isSelected ? Color.WHITE : TEXT_PRIMARY);
                }
                setToolTipText(shown == null ? null : shown.toString());
                return c;
            }
        };

        PillRenderer pill = new PillRenderer();
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(i == statusCol ? pill : renderer);
        }
        if (table.getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setMaxWidth(60);
            table.getColumnModel().getColumn(0).setMinWidth(44);
        }
    }

    /**
     * Mengatur lebar kolom sesuai isi (header + data). Kalau total lebar melebihi
     * area tabel, tabel masuk mode geser (scroll horizontal). Kalau muat, kolom
     * melebar rata mengisi area.
     */
    private void fitColumns(JTable t) {
        TableColumnModel cm = t.getColumnModel();
        int n = cm.getColumnCount();
        int[] widths = new int[n];
        int total = 0;

        for (int c = 0; c < n; c++) {
            TableColumn col = cm.getColumn(c);
            Component hc = t.getTableHeader().getDefaultRenderer()
                .getTableCellRendererComponent(t, col.getHeaderValue(), false, false, -1, c);
            int w = hc.getPreferredSize().width;
            for (int r = 0; r < t.getRowCount(); r++) {
                Component cc = t.prepareRenderer(t.getCellRenderer(r, c), r, c);
                int cw = cc.getPreferredSize().width;
                if (cc instanceof PillRenderer) cw += 44;
                w = Math.max(w, cw);
            }
            int cap = Math.min(380, col.getMaxWidth());
            widths[c] = Math.max(40, Math.min(w + 12, cap));
            total += widths[c];
        }

        int avail = (t.getParent() instanceof JViewport) ? t.getParent().getWidth() : 0;
        t.setAutoResizeMode(total > avail ? JTable.AUTO_RESIZE_OFF : JTable.AUTO_RESIZE_ALL_COLUMNS);

        for (int c = 0; c < n; c++) {
            TableColumn col = cm.getColumn(c);
            col.setMinWidth(widths[c]);
            col.setPreferredWidth(widths[c]);
            if (total > avail) col.setWidth(widths[c]);
        }
        t.revalidate();
        t.repaint();
    }

    private static boolean isMoney(int col, int[] moneyCols) {
        for (int m : moneyCols) if (m == col) return true;
        return false;
    }

    private static String rupiah(BigDecimal v) {
        if (v == null) return "-";
        return "Rp " + NumberFormat.getInstance(ID).format(v);
    }

    // ====================== DIALOG HELPER ======================
    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Perhatian", JOptionPane.WARNING_MESSAGE);
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Terjadi Kesalahan", JOptionPane.ERROR_MESSAGE);
    }

    private boolean confirm(String msg) {
        return JOptionPane.showConfirmDialog(this, msg, "Konfirmasi",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    // ====================== VALIDASI ======================
    private void require(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " wajib diisi.");
        }
    }

    private BigDecimal parseTarif(String raw) {
        try {
            BigDecimal v = new BigDecimal(raw.trim());
            if (v.signum() < 0) throw new NumberFormatException();
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Tarif harus berupa angka yang valid (contoh: 150000).");
        }
    }

    private int parseInt(String raw, String label) {
        try {
            int v = Integer.parseInt(raw.trim());
            if (v < 0) throw new NumberFormatException();
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " harus berupa angka bulat.");
        }
    }

    // ====================== PAGE: KAMERA ======================
    private JPanel buildKameraPanel() {
        styleCombo(cmbKategori);
        styleCombo(cmbStatusCam);

        FormBuilder fb = new FormBuilder()
            .add("Kode Unit", txtKodeCam)
            .add("Merek & Model", txtModelCam)
            .addPair("Kategori", cmbKategori, "Status", cmbStatusCam)
            .add("Tarif / Hari (Rp)", txtTarifCam);

        RoundedButton btnSimpan = new RoundedButton("Simpan", BTN_PRIMARY, Color.WHITE);
        RoundedButton btnUpdate = new RoundedButton("Update", BTN_SECONDARY, Color.WHITE);
        RoundedButton btnHapus = new RoundedButton("Hapus", BTN_DANGER, Color.WHITE);
        RoundedButton btnRefresh = new RoundedButton("Reset", BTN_NEUTRAL, Color.WHITE);

        JPanel form = buildFormCard("Form Unit Kamera",
            "Isi data lalu klik Simpan. Pilih baris di tabel untuk mengubah atau menghapus.",
            fb, actionGrid(2, btnSimpan, btnUpdate, btnHapus, btnRefresh));

        kameraTable.getSelectionModel().addListSelectionListener(e -> {
            int viewRow = kameraTable.getSelectedRow();
            if (!e.getValueIsAdjusting() && viewRow != -1) {
                int row = kameraTable.convertRowIndexToModel(viewRow);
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
        return buildMasterDetail(buildTableCard("Daftar Unit Kamera", kameraTable), form);
    }

    private void muatKamera() {
        kameraModel.setRowCount(0);
        try {
            List<Kamera> list = kameraDAO.findAll();
            int tersedia = 0, disewa = 0;
            for (Kamera k : list) {
                kameraModel.addRow(new Object[]{
                    k.getId(), k.getKodeUnit(), k.getMerekModel(),
                    k.getKategori(), k.getTarifHarian(), k.getStatus()
                });
                if ("Tersedia".equalsIgnoreCase(k.getStatus())) tersedia++;
                else if ("Disewa".equalsIgnoreCase(k.getStatus())) disewa++;
            }
            statKamera.setValue(String.valueOf(list.size()));
            statTersedia.setValue(String.valueOf(tersedia));
            statDisewa.setValue(String.valueOf(disewa));
            fitColumns(kameraTable);
            setStatus("Kamera: " + list.size() + " unit • Terakhir diperbarui");
        } catch (Exception ex) {
            error("Gagal memuat kamera: " + ex.getMessage());
        }
    }

    private Kamera bacaFormKamera() {
        require(txtKodeCam.getText(), "Kode unit");
        require(txtModelCam.getText(), "Merek & model");
        Kamera k = new Kamera();
        k.setKodeUnit(txtKodeCam.getText().trim());
        k.setMerekModel(txtModelCam.getText().trim());
        k.setKategori((String) cmbKategori.getSelectedItem());
        k.setTarifHarian(parseTarif(txtTarifCam.getText()));
        k.setStatus((String) cmbStatusCam.getSelectedItem());
        return k;
    }

    private void simpanKamera() {
        try {
            if (kameraDAO.insert(bacaFormKamera())) {
                info("Kamera berhasil disimpan.");
                resetFormKamera();
                muatKamera();
            }
        } catch (IllegalArgumentException ex) {
            warn(ex.getMessage());
        } catch (Exception ex) {
            error("Gagal menyimpan kamera: " + ex.getMessage());
        }
    }

    private void updateKamera() {
        if (selectedKameraId == null) {
            warn("Klik baris kamera yang ingin di-update terlebih dahulu.");
            return;
        }
        try {
            Kamera k = bacaFormKamera();
            k.setId(selectedKameraId);
            if (kameraDAO.update(k)) {
                info("Kamera berhasil di-update.");
                resetFormKamera();
                muatKamera();
            }
        } catch (IllegalArgumentException ex) {
            warn(ex.getMessage());
        } catch (Exception ex) {
            error("Gagal update kamera: " + ex.getMessage());
        }
    }

    private void hapusKamera() {
        int viewRow = kameraTable.getSelectedRow();
        if (viewRow == -1) {
            warn("Pilih baris kamera yang ingin dihapus terlebih dahulu.");
            return;
        }
        int row = kameraTable.convertRowIndexToModel(viewRow);
        int id = (int) kameraModel.getValueAt(row, 0);
        if (!confirm("Hapus kamera \"" + kameraModel.getValueAt(row, 2) + "\"?\nTindakan ini tidak dapat dibatalkan.")) return;
        try {
            if (kameraDAO.deleteById(id)) {
                resetFormKamera();
                muatKamera();
            }
        } catch (Exception ex) {
            error("Gagal menghapus kamera: " + ex.getMessage());
        }
    }

    private void resetFormKamera() {
        selectedKameraId = null;
        txtKodeCam.setText("");
        txtModelCam.setText("");
        txtTarifCam.setText("");
        cmbKategori.setSelectedIndex(0);
        cmbStatusCam.setSelectedIndex(0);
        kameraTable.clearSelection();
    }

    // ====================== PAGE: PELANGGAN ======================
    private JPanel buildPelangganPanel() {
        FormBuilder fb = new FormBuilder()
            .add("Kode Pelanggan", txtKodePel)
            .add("Nama Lengkap", txtNamaPel)
            .add("No HP", txtHpPel)
            .add("NIK / KTP", txtIdPel)
            .add("Alamat", txtAlamatPel);

        RoundedButton btnSimpan = new RoundedButton("Simpan", BTN_PRIMARY, Color.WHITE);
        RoundedButton btnHapus = new RoundedButton("Hapus", BTN_DANGER, Color.WHITE);
        RoundedButton btnRefresh = new RoundedButton("Refresh", BTN_NEUTRAL, Color.WHITE);

        JPanel form = buildFormCard("Form Pelanggan",
            "Daftarkan penyewa baru agar bisa dipilih saat membuat transaksi.",
            fb, actionGrid(3, btnSimpan, btnHapus, btnRefresh));

        btnSimpan.addActionListener(e -> simpanPelanggan());
        btnHapus.addActionListener(e -> hapusPelanggan());
        btnRefresh.addActionListener(e -> muatPelanggan());
        return buildMasterDetail(buildTableCard("Daftar Pelanggan", pelangganTable), form);
    }

    private void muatPelanggan() {
        pelangganModel.setRowCount(0);
        try {
            int count = 0;
            for (Pelanggan p : pelangganDAO.findAll()) {
                pelangganModel.addRow(new Object[]{
                    p.getId(), p.getKodePelanggan(), p.getNama(),
                    p.getNoHp(), p.getAlamat(), p.getNoIdentitas()
                });
                count++;
            }
            statPelanggan.setValue(String.valueOf(count));
            fitColumns(pelangganTable);
            setStatus("Pelanggan: " + count + " data • Terakhir diperbarui");
        } catch (Exception ex) {
            error("Gagal memuat pelanggan: " + ex.getMessage());
        }
    }

    private void simpanPelanggan() {
        try {
            require(txtKodePel.getText(), "Kode pelanggan");
            require(txtNamaPel.getText(), "Nama");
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
                setStatus("Pelanggan \"" + p.getNama() + "\" berhasil disimpan");
            }
        } catch (IllegalArgumentException ex) {
            warn(ex.getMessage());
        } catch (Exception ex) {
            error("Gagal menyimpan pelanggan: " + ex.getMessage());
        }
    }

    private void hapusPelanggan() {
        int viewRow = pelangganTable.getSelectedRow();
        if (viewRow == -1) {
            warn("Pilih baris pelanggan yang ingin dihapus terlebih dahulu.");
            return;
        }
        int row = pelangganTable.convertRowIndexToModel(viewRow);
        int id = (int) pelangganModel.getValueAt(row, 0);
        if (!confirm("Hapus pelanggan \"" + pelangganModel.getValueAt(row, 2) + "\"?")) return;
        try {
            if (pelangganDAO.deleteById(id)) muatPelanggan();
        } catch (Exception ex) {
            error("Gagal menghapus pelanggan: " + ex.getMessage());
        }
    }

    // ====================== PAGE: AKSESORIS ======================
    private JPanel buildAksesorisPanel() {
        FormBuilder fb = new FormBuilder()
            .add("Kode Item", txtKodeAks)
            .add("Nama Item", txtNamaAks)
            .addPair("Tarif / Hari (Rp)", txtTarifAks, "Stok", txtStokAks);

        RoundedButton btnSimpan = new RoundedButton("Simpan", BTN_PRIMARY, Color.WHITE);
        RoundedButton btnHapus = new RoundedButton("Hapus", BTN_DANGER, Color.WHITE);
        RoundedButton btnRefresh = new RoundedButton("Refresh", BTN_NEUTRAL, Color.WHITE);

        JPanel form = buildFormCard("Form Aksesoris",
            "Tambahkan perlengkapan pendukung yang bisa disewa bersama kamera.",
            fb, actionGrid(3, btnSimpan, btnHapus, btnRefresh));

        btnSimpan.addActionListener(e -> simpanAksesoris());
        btnHapus.addActionListener(e -> hapusAksesoris());
        btnRefresh.addActionListener(e -> muatAksesoris());
        return buildMasterDetail(buildTableCard("Daftar Aksesoris", aksesorisTable), form);
    }

    private void muatAksesoris() {
        aksesorisModel.setRowCount(0);
        try {
            int count = 0;
            for (Aksesoris a : aksesorisDAO.findAll()) {
                aksesorisModel.addRow(new Object[]{
                    a.getId(), a.getKodeItem(), a.getNamaItem(),
                    a.getTarifHarian(), a.getStok()
                });
                count++;
            }
            fitColumns(aksesorisTable);
            setStatus("Aksesoris: " + count + " item • Terakhir diperbarui");
        } catch (Exception ex) {
            error("Gagal memuat aksesoris: " + ex.getMessage());
        }
    }

    private void simpanAksesoris() {
        try {
            require(txtKodeAks.getText(), "Kode item");
            require(txtNamaAks.getText(), "Nama item");
            Aksesoris a = new Aksesoris();
            a.setKodeItem(txtKodeAks.getText().trim());
            a.setNamaItem(txtNamaAks.getText().trim());
            a.setTarifHarian(parseTarif(txtTarifAks.getText()));
            a.setStok(parseInt(txtStokAks.getText(), "Stok"));

            if (aksesorisDAO.insert(a)) {
                txtKodeAks.setText("");
                txtNamaAks.setText("");
                txtTarifAks.setText("");
                txtStokAks.setText("");
                muatAksesoris();
            }
        } catch (IllegalArgumentException ex) {
            warn(ex.getMessage());
        } catch (Exception ex) {
            error("Gagal menyimpan aksesoris: " + ex.getMessage());
        }
    }

    private void hapusAksesoris() {
        int viewRow = aksesorisTable.getSelectedRow();
        if (viewRow == -1) {
            warn("Pilih baris aksesoris yang ingin dihapus terlebih dahulu.");
            return;
        }
        int row = aksesorisTable.convertRowIndexToModel(viewRow);
        int id = (int) aksesorisModel.getValueAt(row, 0);
        if (!confirm("Hapus aksesoris \"" + aksesorisModel.getValueAt(row, 2) + "\"?")) return;
        try {
            if (aksesorisDAO.deleteById(id)) muatAksesoris();
        } catch (Exception ex) {
            error("Gagal menghapus aksesoris: " + ex.getMessage());
        }
    }

    // ====================== PAGE: TRANSAKSI ======================
    private JPanel buildTransaksiPanel() {
        styleCombo(cmbTrxPelanggan);
        styleCombo(cmbTrxKamera);
        styleCombo(cmbTrxAks);

        spnHari.setFont(FONT_UI);
        spnHari.setPreferredSize(new Dimension(80, 38));
        ((JSpinner.DefaultEditor) spnHari.getEditor()).getTextField().setFont(FONT_UI);

        lblTempo.setFont(FONT_UI);
        lblTempo.setForeground(INPUT_TEXT);
        lblTempo.setOpaque(true);
        lblTempo.setBackground(new Color(0xEA, 0xF2, 0xFF));
        lblTempo.setBorder(new CompoundBorder(new LineBorder(INPUT_BORDER, 1, true), new EmptyBorder(9, 12, 9, 12)));

        FormBuilder fb = new FormBuilder()
            .add("Kode Transaksi", txtKodeTrx)
            .add("Pelanggan", cmbTrxPelanggan)
            .add("Kamera (Tersedia)", cmbTrxKamera)
            .add("Aksesoris", cmbTrxAks)
            .addPair("Lama Sewa (Hari)", spnHari, "Jatuh Tempo", lblTempo);

        RoundedButton btnBuat = new RoundedButton("Simpan Sewa", BTN_PRIMARY, Color.WHITE);
        RoundedButton btnRefresh = new RoundedButton("Refresh", BTN_NEUTRAL, Color.WHITE);

        RoundPanel totalBox = new RoundPanel(new BorderLayout(0, 2), new Color(255, 255, 255, 30), 14);
        totalBox.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel cap = new JLabel("TOTAL ESTIMASI");
        cap.setFont(FONT_SMALL_BOLD);
        cap.setForeground(new Color(0x7D, 0xD3, 0xFC));
        lblTotal.setFont(new Font(FF, Font.BOLD, 24));
        lblTotal.setForeground(Color.WHITE);
        totalBox.add(cap, BorderLayout.NORTH);
        totalBox.add(lblTotal, BorderLayout.CENTER);

        lblRincian.setFont(FONT_SUB);
        lblRincian.setForeground(new Color(0xBF, 0xDB, 0xFE));

        JPanel summary = new JPanel(new BorderLayout(0, 8));
        summary.setOpaque(false);
        summary.add(lblRincian, BorderLayout.NORTH);
        summary.add(totalBox, BorderLayout.CENTER);

        JPanel actions = new JPanel(new BorderLayout(0, 12));
        actions.setOpaque(false);
        actions.add(summary, BorderLayout.NORTH);
        actions.add(actionGrid(1, btnBuat, btnRefresh), BorderLayout.CENTER);

        JPanel form = buildFormCard("Buat Transaksi Sewa",
            "Pilih pelanggan, kamera yang tersedia, dan aksesoris opsional. Total dihitung otomatis.",
            fb, actions);

        cmbTrxKamera.addActionListener(e -> updateRingkasan());
        cmbTrxAks.addActionListener(e -> updateRingkasan());
        spnHari.addChangeListener(e -> updateRingkasan());

        btnBuat.addActionListener(e -> simpanTransaksi());
        btnRefresh.addActionListener(e -> {
            muatTransaksi();
            reloadTrxChoices();
        });
        return buildMasterDetail(buildTableCard("Riwayat Transaksi", transaksiTable), form);
    }

    private void updateRingkasan() {
        int hari = ((Number) spnHari.getValue()).intValue();
        Choice cam = (Choice) cmbTrxKamera.getSelectedItem();
        Choice aks = (Choice) cmbTrxAks.getSelectedItem();

        BigDecimal tarif = BigDecimal.ZERO;
        if (cam != null && cam.tarif != null) tarif = tarif.add(cam.tarif);
        if (aks != null && aks.id >= 0 && aks.tarif != null) tarif = tarif.add(aks.tarif);

        currentSubtotal = tarif.multiply(BigDecimal.valueOf(hari));
        lblTotal.setText(rupiah(currentSubtotal));
        lblTempo.setText(LocalDate.now().plusDays(hari)
            .format(DateTimeFormatter.ofPattern("d MMM yyyy", ID)));

        String camTxt = (cam != null && cam.tarif != null) ? rupiah(cam.tarif) + "/hari" : "-";
        String aksTxt = (aks != null && aks.id >= 0 && aks.tarif != null) ? rupiah(aks.tarif) + "/hari" : "-";
        lblRincian.setText("<html>Tarif kamera: " + camTxt + "<br>Tarif aksesoris: " + aksTxt + "</html>");
    }

    private void generateKodeTransaksi() {
        txtKodeTrx.setText("TRX-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
    }

    private void reloadTrxChoices() {
        try {
            cmbTrxPelanggan.removeAllItems();
            for (Pelanggan p : pelangganDAO.findAll()) {
                cmbTrxPelanggan.addItem(new Choice(p.getId(), p.getKodePelanggan() + " — " + p.getNama(), null));
            }

            cmbTrxKamera.removeAllItems();
            for (Kamera k : kameraDAO.findAll()) {
                if ("Tersedia".equalsIgnoreCase(k.getStatus())) {
                    cmbTrxKamera.addItem(new Choice(k.getId(),
                        k.getKodeUnit() + " — " + k.getMerekModel(),
                        k.getTarifHarian()));
                }
            }

            cmbTrxAks.removeAllItems();
            cmbTrxAks.addItem(new Choice(-1, "Tanpa aksesoris", null));
            for (Aksesoris a : aksesorisDAO.findAll()) {
                cmbTrxAks.addItem(new Choice(a.getId(), a.getNamaItem(), a.getTarifHarian()));
            }
            updateRingkasan();
        } catch (Exception ex) {
            error("Gagal memuat pilihan transaksi: " + ex.getMessage());
        }
    }

    private void simpanTransaksi() {
        try {
            require(txtKodeTrx.getText(), "Kode transaksi");
            Choice pel = (Choice) cmbTrxPelanggan.getSelectedItem();
            Choice cam = (Choice) cmbTrxKamera.getSelectedItem();
            Choice aks = (Choice) cmbTrxAks.getSelectedItem();
            if (pel == null) {
                throw new IllegalArgumentException("Belum ada pelanggan. Tambahkan dulu di menu Pelanggan.");
            }
            if (cam == null) {
                throw new IllegalArgumentException("Tidak ada kamera berstatus \"Tersedia\" untuk disewa.");
            }

            int hari = ((Number) spnHari.getValue()).intValue();
            LocalDate tglSewa = LocalDate.now();

            TransaksiSewa trx = new TransaksiSewa();
            trx.setKodeTransaksi(txtKodeTrx.getText().trim());
            trx.setPelangganId(pel.id);
            trx.setTglSewa(tglSewa);
            trx.setTglJatuhTempo(tglSewa.plusDays(hari));

            DetailSewa det = new DetailSewa();
            det.setKameraId(cam.id);
            det.setAksesorisId((aks == null || aks.id < 0) ? null : Integer.valueOf(aks.id));
            det.setJumlahHari(hari);
            det.setSubtotal(currentSubtotal);

            int idBaru = transaksiDAO.buatTransaksi(trx, det);
            info("Transaksi tersimpan (ID: " + idBaru + ")\nTotal: " + rupiah(currentSubtotal));

            spnHari.setValue(1);
            generateKodeTransaksi();
            muatTransaksi();
            muatKamera();
            muatAksesoris();
            reloadTrxChoices();
        } catch (IllegalArgumentException ex) {
            warn(ex.getMessage());
        } catch (Exception ex) {
            error("Gagal transaksi: " + ex.getMessage());
        }
    }

    private void muatTransaksi() {
        transaksiModel.setRowCount(0);
        try {
            int count = 0;
            for (String[] row : transaksiDAO.findRiwayat()) {
                transaksiModel.addRow(row);
                count++;
            }
            statTransaksi.setValue(String.valueOf(count));
            fitColumns(transaksiTable);
            setStatus("Transaksi: " + count + " riwayat • Terakhir diperbarui");
        } catch (Exception ex) {
            error("Gagal memuat transaksi: " + ex.getMessage());
        }
    }

    // ====================== MODEL PILIHAN COMBO ======================
    private static class Choice {
        final int id;
        final String label;
        final BigDecimal tarif;

        Choice(int id, String label, BigDecimal tarif) {
            this.id = id;
            this.label = label;
            this.tarif = tarif;
        }

        @Override public String toString() { return label; }
    }

    // ====================== FORM BUILDER (anti kepotong) ======================
    /**
     * Setiap baris memakai BorderLayout / GridLayout, jadi lebar field SELALU
     * mengikuti lebar kartu. Lebar minimum dipaksa 0 sehingga tidak bisa meluber.
     */
    private static class FormBuilder {
        final JPanel panel = new ScrollablePanel();
        private boolean first = true;

        FormBuilder() {
            panel.setOpaque(false);
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        }

        private static JPanel row(LayoutManager lm) {
            return new JPanel(lm) {
                {
                    setOpaque(false);
                    setAlignmentX(Component.LEFT_ALIGNMENT);
                }
                @Override public Dimension getMinimumSize() {
                    return new Dimension(0, getPreferredSize().height);
                }
                @Override public Dimension getMaximumSize() {
                    return new Dimension(Integer.MAX_VALUE, getPreferredSize().height);
                }
            };
        }

        private static JPanel field(String label, JComponent c) {
            JPanel p = row(new BorderLayout(0, 6));
            p.add(makeLabel(label), BorderLayout.NORTH);
            p.add(c, BorderLayout.CENTER);
            return p;
        }

        private void gap() {
            if (!first) panel.add(Box.createVerticalStrut(14));
            first = false;
        }

        FormBuilder add(String label, JComponent c) {
            gap();
            panel.add(field(label, c));
            return this;
        }

        FormBuilder addPair(String l1, JComponent c1, String l2, JComponent c2) {
            gap();
            JPanel r = row(new GridLayout(1, 2, 12, 0));
            r.add(field(l1, c1));
            r.add(field(l2, c2));
            panel.add(r);
            return this;
        }
    }

    /** Panel yang lebarnya selalu mengikuti viewport scroll. */
    private static class ScrollablePanel extends JPanel implements Scrollable {
        @Override public Dimension getMinimumSize() { return new Dimension(0, super.getMinimumSize().height); }
        @Override public Dimension getPreferredScrollableViewportSize() { return getPreferredSize(); }
        @Override public int getScrollableUnitIncrement(Rectangle r, int o, int d) { return 16; }
        @Override public int getScrollableBlockIncrement(Rectangle r, int o, int d) { return 64; }
        @Override public boolean getScrollableTracksViewportWidth() { return true; }
        @Override public boolean getScrollableTracksViewportHeight() { return false; }
    }

    // ====================== KOMPONEN GAMBAR KUSTOM ======================

    private static void glow(Graphics2D g2, int x, int y, int r, Color c) {
        Color clear = new Color(c.getRed(), c.getGreen(), c.getBlue(), 0);
        g2.setPaint(new RadialGradientPaint(new Point2D.Float(x, y), r,
            new float[]{0f, 1f}, new Color[]{c, clear}));
        g2.fillOval(x - r, y - r, r * 2, r * 2);
    }

    /** Panel latar gradasi biru dengan kilau cahaya. */
    private static class GradientPanel extends JPanel {
        private final Color c1, c2, c3;

        GradientPanel(LayoutManager lm, Color c1, Color c2, Color c3) {
            super(lm);
            this.c1 = c1;
            this.c2 = c2;
            this.c3 = c3;
            setOpaque(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            if (w > 0 && h > 0) {
                g2.setPaint(new LinearGradientPaint(
                    new Point2D.Float(0, 0), new Point2D.Float(w, h),
                    new float[]{0f, 0.55f, 1f}, new Color[]{c1, c2, c3}));
                g2.fillRect(0, 0, w, h);
                int r = Math.max(w, h) / 2;
                glow(g2, (int) (w * 0.85), (int) (h * 0.08), r, new Color(0x38, 0xBD, 0xF8, 60));
                glow(g2, (int) (w * 0.08), (int) (h * 0.95), r, new Color(0x63, 0x66, 0xF1, 55));
            }
            g2.dispose();
        }
    }

    /** Panel membulat dengan warna isi (boleh transparan). Radius 0 = persegi. */
    private static class RoundPanel extends JPanel {
        private final Color fill;
        private final int radius;

        RoundPanel(LayoutManager lm, Color fill, int radius) {
            super(lm);
            this.fill = fill;
            this.radius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Kartu konten biru tua dengan garis tepi. */
    private static class CardPanel extends JPanel {
        private Color fill = CARD_BG;
        private Color edge = CARD_BORDER;
        private final int radius;

        CardPanel(LayoutManager lm, int radius) {
            super(lm);
            this.radius = radius;
            setOpaque(false);
            setBorder(new EmptyBorder(18, 18, 18, 18));
        }

        void setColors(Color fill, Color edge) {
            this.fill = fill;
            this.edge = edge;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth() - 1, h = getHeight() - 1;
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, w, h, radius, radius);
            g2.setColor(edge);
            g2.drawRoundRect(0, 0, w, h, radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Label berbentuk pil (chip). */
    private static class Chip extends JLabel {
        private final Color bg;

        Chip(String text, Color bg, Color fg) {
            super(text);
            this.bg = bg;
            setForeground(fg);
            setFont(FONT_SMALL_BOLD);
            setBorder(new EmptyBorder(5, 12, 5, 12));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Kartu form dengan latar biru laut: gradasi, kilau, dan gelombang halus. */
    private static class WaterCard extends JPanel {
        WaterCard(LayoutManager lm) {
            super(lm);
            setOpaque(false);
            setBorder(new EmptyBorder(1, 3, 5, 3));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int cx = 3, cy = 1, cw = getWidth() - 6, ch = getHeight() - 6;

            for (int i = 1; i <= 3; i++) {
                g2.setColor(new Color(0, 0, 0, 22));
                g2.fillRoundRect(cx - i, cy - i + 2, cw + 2 * i, ch + 2 * i, 16 + i, 16 + i);
            }

            g2.setClip(new RoundRectangle2D.Float(cx, cy, cw, ch, 16, 16));

            g2.setPaint(new LinearGradientPaint(
                new Point2D.Float(cx, cy), new Point2D.Float(cx + cw * 0.7f, cy + ch),
                new float[]{0f, 0.5f, 1f},
                new Color[]{new Color(0x15, 0x4A, 0xA8), new Color(0x0E, 0x2F, 0x70), new Color(0x0A, 0x22, 0x55)}));
            g2.fillRect(cx, cy, cw, ch);

            glow(g2, cx + cw - 30, cy + 40, 170, new Color(255, 255, 255, 45));
            glow(g2, cx + 20, cy + ch - 60, 190, new Color(0x22, 0xD3, 0xEE, 70));
            glow(g2, cx + cw / 2, cy + ch / 2, 120, new Color(0x60, 0xA5, 0xFA, 40));

            for (int layer = 0; layer < 2; layer++) {
                Path2D.Float wave = new Path2D.Float();
                double base = cy + ch - 70 + layer * 26;
                wave.moveTo(cx, cy + ch);
                for (int x = 0; x <= cw; x += 6) {
                    double y = base + Math.sin((x + layer * 60) / 46.0) * 9;
                    wave.lineTo(cx + x, y);
                }
                wave.lineTo(cx + cw, cy + ch);
                wave.closePath();
                g2.setColor(new Color(255, 255, 255, layer == 0 ? 16 : 24));
                g2.fill(wave);
            }

            g2.setClip(null);
            g2.setColor(new Color(0x60, 0xA5, 0xFA, 120));
            g2.drawRoundRect(cx, cy, cw - 1, ch - 1, 16, 16);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Kartu statistik kaca (glass) dengan chip ikon di kanan. */
    private static class StatCard extends CardPanel {
        private final Color accent;
        private final JLabel value = new JLabel("0");

        StatCard(String title, Color accent) {
            super(new BorderLayout(0, 2), 14);
            this.accent = accent;
            setColors(GLASS, GLASS_BORDER);
            setBorder(new EmptyBorder(16, 20, 18, 60));
            JLabel t = new JLabel(title);
            t.setFont(FONT_SUB);
            t.setForeground(new Color(0xBF, 0xDB, 0xFE));
            value.setFont(FONT_STAT);
            value.setForeground(Color.WHITE);
            add(t, BorderLayout.NORTH);
            add(value, BorderLayout.CENTER);
        }

        void setValue(String v) { value.setText(v); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int size = 36;
            int x = getWidth() - 16 - size, y = 16;
            g2.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 55));
            g2.fillRoundRect(x, y, size, size, 12, 12);
            g2.setColor(accent);
            g2.fillRoundRect(x + 9, y + 18, 4, 9, 2, 2);
            g2.fillRoundRect(x + 16, y + 9, 4, 18, 2, 2);
            g2.fillRoundRect(x + 23, y + 14, 4, 13, 2, 2);
            g2.dispose();
        }
    }

    /** Text field dengan placeholder dan border biru terang saat fokus. */
    private static class HintField extends JTextField {
        private final String hint;

        HintField(int cols, String hint) {
            super(cols);
            this.hint = hint;
            setFont(FONT_UI);
            setForeground(INPUT_TEXT);
            setBackground(new Color(0xF4, 0xF8, 0xFF));
            setCaretColor(ACCENT_DARK);
            applyBorder(INPUT_BORDER);
            addFocusListener(new FocusAdapter() {
                @Override public void focusGained(FocusEvent e) { applyBorder(ACCENT); }
                @Override public void focusLost(FocusEvent e) { applyBorder(INPUT_BORDER); }
            });
        }

        private void applyBorder(Color c) {
            setBorder(new CompoundBorder(new LineBorder(c, 1, true), new EmptyBorder(9, 12, 9, 12)));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getText().isEmpty() && hint != null && !hint.isEmpty()) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setColor(new Color(0x7C, 0x8F, 0xB0));
                g2.setFont(FONT_UI);
                FontMetrics fm = g2.getFontMetrics();
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(hint, getInsets().left, y);
                g2.dispose();
            }
        }
    }

    /** Tombol sidebar dengan ikon vektor dan indikator aktif. */
    private static class NavButton extends JButton {
        private final int icon;
        private boolean selectedNav = false;
        private boolean hovered = false;

        NavButton(String text, int icon) {
            super(text);
            this.icon = icon;
            setFont(FONT_BOLD);
            setHorizontalAlignment(SwingConstants.LEFT);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(0, 52, 0, 12));
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setPreferredSize(new Dimension(200, 44));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { hovered = false; repaint(); }
            });
        }

        void setSelectedNav(boolean s) {
            selectedNav = s;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (selectedNav) {
                g2.setColor(SIDEBAR_SELECTED);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(ACCENT);
                g2.fillRoundRect(0, 11, 4, getHeight() - 22, 4, 4);
            } else if (hovered) {
                g2.setColor(SIDEBAR_HOVER);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            }
            Color fg = selectedNav ? Color.WHITE : (hovered ? new Color(0xE2, 0xE8, 0xF0) : new Color(0xA9, 0xBD, 0xE6));
            Color ic = selectedNav ? new Color(0x7D, 0xD3, 0xFC) : new Color(0x7C, 0x93, 0xC4);
            setForeground(fg);
            g2.setColor(ic);
            g2.setStroke(new BasicStroke(1.7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int x = 18, y = (getHeight() - 18) / 2;
            switch (icon) {
                case 0:
                    g2.drawRoundRect(x, y + 3, 18, 13, 4, 4);
                    g2.drawOval(x + 6, y + 6, 6, 6);
                    g2.drawLine(x + 5, y + 1, x + 12, y + 1);
                    break;
                case 1:
                    g2.drawOval(x + 5, y, 8, 8);
                    g2.drawArc(x + 1, y + 10, 16, 14, 0, 180);
                    break;
                case 2:
                    g2.drawRoundRect(x + 1, y + 2, 16, 14, 3, 3);
                    g2.drawLine(x + 1, y + 7, x + 17, y + 7);
                    g2.drawLine(x + 7, y + 10, x + 11, y + 10);
                    break;
                default:
                    g2.drawRoundRect(x + 2, y, 14, 18, 3, 3);
                    g2.drawLine(x + 5, y + 5, x + 13, y + 5);
                    g2.drawLine(x + 5, y + 9, x + 13, y + 9);
                    g2.drawLine(x + 5, y + 13, x + 10, y + 13);
                    break;
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Logo: lensa kamera di kotak gradien biru. */
    private static class LogoMark extends JComponent {
        LogoMark() {
            setPreferredSize(new Dimension(40, 40));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight(), cx = w / 2, cy = h / 2;

            g2.setPaint(new GradientPaint(0, 0, new Color(0x38, 0xBD, 0xF8), w, h, new Color(0x1D, 0x4E, 0xD8)));
            g2.fillRoundRect(0, 0, w, h, 12, 12);

            g2.setColor(new Color(255, 255, 255, 235));
            g2.setStroke(new BasicStroke(2.2f));
            g2.drawOval(cx - 12, cy - 12, 24, 24);

            g2.setColor(new Color(0x0B, 0x1B, 0x4D));
            g2.fillOval(cx - 8, cy - 8, 16, 16);

            g2.setColor(new Color(0x3B, 0x82, 0xF6));
            g2.setStroke(new BasicStroke(1.4f));
            g2.drawOval(cx - 5, cy - 5, 10, 10);

            g2.setColor(new Color(255, 255, 255, 225));
            g2.fillOval(cx - 5, cy - 6, 4, 4);
            g2.fillOval(w - 10, 6, 4, 4);
            g2.dispose();
        }
    }

    /** Renderer status berbentuk pill berwarna dengan titik indikator. */
    private static class PillRenderer extends DefaultTableCellRenderer {
        private Color rowBg = ROW_A;
        private Color pillBg = new Color(0x24, 0x40, 0x7A);
        private Color pillFg = new Color(0xBF, 0xDB, 0xFE);

        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
            super.getTableCellRendererComponent(t, v, sel, false, r, c);
            rowBg = sel ? ROW_SELECT : (r % 2 == 0 ? ROW_A : ROW_B);
            String s = v == null ? "" : v.toString().toLowerCase();
            if (s.equals("tersedia") || s.equals("selesai") || s.equals("kembali")) {
                pillBg = new Color(0x0F, 0x5E, 0x4A);
                pillFg = new Color(0x6E, 0xE7, 0xB7);
            } else if (s.equals("disewa") || s.equals("aktif")) {
                pillBg = new Color(0x6B, 0x4A, 0x0F);
                pillFg = new Color(0xFC, 0xD3, 0x4D);
            } else if (s.equals("perawatan") || s.equals("terlambat")) {
                pillBg = new Color(0x6B, 0x1F, 0x2A);
                pillFg = new Color(0xFC, 0xA5, 0xA5);
            } else {
                pillBg = new Color(0x24, 0x40, 0x7A);
                pillFg = new Color(0xBF, 0xDB, 0xFE);
            }
            setFont(FONT_SMALL_BOLD);
            setBorder(null);
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setColor(rowBg);
            g2.fillRect(0, 0, getWidth(), getHeight());

            String text = getText();
            if (text != null && !text.isEmpty()) {
                g2.setFont(FONT_SMALL_BOLD);
                FontMetrics fm = g2.getFontMetrics();
                int tw = fm.stringWidth(text);
                int pw = tw + 28, ph = 24;
                int px = 12, py = (getHeight() - ph) / 2;
                g2.setColor(pillBg);
                g2.fillRoundRect(px, py, pw, ph, ph, ph);
                g2.setColor(pillFg);
                g2.fillOval(px + 10, py + ph / 2 - 3, 6, 6);
                g2.drawString(text, px + 20, py + (ph - fm.getHeight()) / 2 + fm.getAscent());
            }
            g2.dispose();
        }
    }

    /** Scrollbar tipis modern. */
    private static class ModernScrollBarUI extends BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            thumbColor = new Color(0x3B, 0x63, 0xB0);
            trackColor = new Color(0x0B, 0x21, 0x50);
        }

        @Override protected JButton createDecreaseButton(int orientation) { return zeroButton(); }
        @Override protected JButton createIncreaseButton(int orientation) { return zeroButton(); }

        private JButton zeroButton() {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            b.setMinimumSize(new Dimension(0, 0));
            b.setMaximumSize(new Dimension(0, 0));
            return b;
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
            g.setColor(trackColor);
            g.fillRect(r.x, r.y, r.width, r.height);
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
            if (r.isEmpty() || !scrollbar.isEnabled()) return;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(isThumbRollover() ? new Color(0x5C, 0x86, 0xD6) : thumbColor);
            g2.fillRoundRect(r.x + 2, r.y + 2, r.width - 4, r.height - 4, 8, 8);
            g2.dispose();
        }
    }

    /** Tombol membulat dengan efek hover. */
    private static class RoundedButton extends JButton {
        private final Color baseBg;
        private final Color hoverBg;
        private boolean hovered = false;

        RoundedButton(String text, Color bg, Color fg) {
            super(text);
            this.baseBg = bg;
            this.hoverBg = bg.equals(BTN_NEUTRAL) ? new Color(255, 255, 255, 75) : bg.darker();
            setForeground(fg);
            setFont(FONT_BOLD);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(11, 18, 11, 18));

            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { hovered = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hovered ? hoverBg : baseBg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ====================== MAIN ======================
    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}