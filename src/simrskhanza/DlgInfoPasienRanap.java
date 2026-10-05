/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package simrskhanza;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import permintaan.DlgPermintaanKonsultasiMedik;

/**
 *
 * @author user x
 */
public class DlgInfoPasienRanap extends javax.swing.JFrame {

    /** Creates new form DlgInfoPasienRanap */
        private String noRawat = "";
        private Connection koneksi = koneksiDB.condb();
        private sekuel Sequel = new sekuel();
private validasi Valid = new validasi();

private PreparedStatement ps;
private ResultSet rs;

    // ============================================================
    // LABEL IDENTITAS
    // ============================================================
private DlgInfoPasienRanap infoPasienRanap;
//private javax.swing.JButton btnKonsultasiMedik;
    private JLabel lblNoRM;
    private JLabel lblNama;
    private JLabel lblUmur;
    private JLabel lblJK;
    private JLabel lblNoRawat;
    private JLabel lblKamar;
    private JLabel lblPenjamin;
    private JLabel lblTanggalMasuk;
    private JLabel lblLamaDirawat;
    private JLabel lblStatusPasien;

    // ============================================================
    // LABEL DPJP & KLINIS
    // ============================================================

    private JLabel lblDPJPUtama;
    private JLabel lblDPJPKedua;
    private JLabel lblDiagnosaUtama;
    private JLabel lblAlergi;
    private JLabel lblResumePasien;
    private JLabel lblRencanaOperasi;
    private JLabel lblRencanaRujuk;

    // ============================================================
    // LABEL PENGINGAT
    // ============================================================

    private JLabel lblKonsultasiMedik;
    private JLabel lblKonsultasiPPA;
    private JLabel lblAsesmen;
    private JLabel lblVerifikasiSOAPIE;
    private JLabel lblSOAPIEDPJP;
    private JLabel lblVisite;
   // private javax.swing.JButton btnKonsultasiMedik;
private javax.swing.JPanel panelKonsultasiMedik;
    
    

    // ============================================================
    // BILLING
    // ============================================================

    private JLabel lblTotalBilling;
    

    // ============================================================
    // WARNA STATUS
    // ============================================================

    private final Color WARNA_SUDAH = new Color(0, 128, 0);
    private final Color WARNA_BELUM = new Color(200, 0, 0);
    private final Color WARNA_ADA = new Color(0, 102, 204);
    private final Color WARNA_TIDAK_ADA = new Color(100, 100, 100);
    private final Color WARNA_JUDUL = new Color(40, 40, 40);

    public DlgInfoPasienRanap() {
        initComponents();
         initInfoPasien();
             setDefaultCloseOperation(
        javax.swing.WindowConstants.DISPOSE_ON_CLOSE
    );
    }

        /**
     * Inisialisasi tampilan tambahan.
     */
    private void initInfoPasien() {

        setTitle("Informasi Pasien Rawat Inap");

        setSize(650, 700);

        setMinimumSize(new Dimension(600, 600));

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                WindowConstants.DISPOSE_ON_CLOSE
        );

        /*
         * Agar form tidak muncul di taskbar sebagai aplikasi utama.
         * Bila ingin tetap muncul di taskbar, bagian ini boleh dihapus.
         */
        setAlwaysOnTop(false);

        buatKomponenInformasi();

        kosongkanInformasi();
    }
    
  /*  private void btnKonsultasiMedikActionPerformed(
        java.awt.event.ActionEvent evt) {

    try {
        DlgPermintaanKonsultasiMedik form =
                new DlgPermintaanKonsultasiMedik(this, false);

        form.isCek();

        // Atur ukuran Form Konsultasi Medik
        form.setSize(1100, 700);

        // Tampilkan di tengah popup informasi pasien
        form.setLocationRelativeTo(this);

        form.setVisible(true);

    } catch (Exception e) {
        System.out.println(
            "Gagal membuka Form Konsultasi Medik : " + e
        );
    }
} */
    private void buatKomponenInformasi() {

        JPanel panelUtama = new JPanel(new BorderLayout(5, 5));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel panelHeader = new JPanel(new BorderLayout());

      //  JLabel lblJudul = new JLabel("INFORMASI PASIEN RAWAT INAP");
     //   lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
      //  lblJudul.setForeground(WARNA_JUDUL);

      //  JLabel lblSubJudul = new JLabel("Ringkasan pelayanan dan pengingat DPJP");
      //  lblSubJudul.setFont(new Font("Arial", Font.PLAIN, 11));

       // panelHeader.add(lblJudul, BorderLayout.NORTH);
       // panelHeader.add(lblSubJudul, BorderLayout.SOUTH);
        panelUtama.add(panelHeader, BorderLayout.NORTH);

        // BoxLayout membuat setiap bagian mengikuti tinggi isinya.
        JPanel panelIsi = new JPanel();
        panelIsi.setLayout(new BoxLayout(panelIsi, BoxLayout.Y_AXIS));

        // ========================================================
        // IDENTITAS PASIEN
        // ========================================================
        JPanel pnlIdentitas = buatPanelBagian("IDENTITAS PASIEN");
        JPanel gridIdentitas = new JPanel(new GridBagLayout());

        lblNoRM = new JLabel("-");
        lblNama = new JLabel("-");
        lblUmur = new JLabel("-");
        lblJK = new JLabel("-");
        lblNoRawat = new JLabel("-");
        lblKamar = new JLabel("-");
        lblPenjamin = new JLabel("-");
        lblTanggalMasuk = new JLabel("-");
        lblLamaDirawat = new JLabel("-");
        lblStatusPasien = new JLabel("-");

        int rowIdentitas = 0;
        tambahBaris(gridIdentitas, rowIdentitas++, "No. RM", lblNoRM);
        tambahBaris(gridIdentitas, rowIdentitas++, "Nama", lblNama);
        tambahBaris(gridIdentitas, rowIdentitas++, "Umur", lblUmur);
        tambahBaris(gridIdentitas, rowIdentitas++, "Jenis Kelamin", lblJK);
        tambahBaris(gridIdentitas, rowIdentitas++, "No. Rawat", lblNoRawat);
        tambahBaris(gridIdentitas, rowIdentitas++, "Kamar", lblKamar);
        tambahBaris(gridIdentitas, rowIdentitas++, "Penjamin", lblPenjamin);
        tambahBaris(gridIdentitas, rowIdentitas++, "Tanggal Masuk", lblTanggalMasuk);
        tambahBaris(gridIdentitas, rowIdentitas++, "Lama Dirawat", lblLamaDirawat);
        tambahBaris(gridIdentitas, rowIdentitas++, "Status Pasien", lblStatusPasien);

        pnlIdentitas.add(gridIdentitas, BorderLayout.NORTH);
        pnlIdentitas.setAlignmentX(LEFT_ALIGNMENT);
        panelIsi.add(pnlIdentitas);

        // ========================================================
        // DPJP & INFORMASI KLINIS
        // ========================================================
        JPanel pnlKlinis = buatPanelBagian("DPJP & INFORMASI KLINIS");
        JPanel gridKlinis = new JPanel(new GridBagLayout());

        lblDPJPUtama = new JLabel("-");
        lblDPJPKedua = new JLabel("-");
        lblDiagnosaUtama = new JLabel("-");
        lblAlergi = new JLabel("-");
        lblResumePasien = new JLabel("-");
        lblRencanaOperasi = new JLabel("-");
        lblRencanaRujuk = new JLabel("-");

        int rowKlinis = 0;
        tambahBaris(gridKlinis, rowKlinis++, "DPJP Utama", lblDPJPUtama);
        tambahBaris(gridKlinis, rowKlinis++, "DPJP ke-2", lblDPJPKedua);
        tambahBaris(gridKlinis, rowKlinis++, "Diagnosa Utama", lblDiagnosaUtama);
        tambahBaris(gridKlinis, rowKlinis++, "Alergi", lblAlergi);
        tambahBaris(gridKlinis, rowKlinis++, "Resume Pasien", lblResumePasien);
        tambahBaris(gridKlinis, rowKlinis++, "Rencana Operasi", lblRencanaOperasi);
        tambahBaris(gridKlinis, rowKlinis++, "Rencana Rujuk", lblRencanaRujuk);

        pnlKlinis.add(gridKlinis, BorderLayout.NORTH);
        pnlKlinis.setAlignmentX(LEFT_ALIGNMENT);
        panelIsi.add(pnlKlinis);

        // ========================================================
        // PENGINGAT PELAYANAN
        // ========================================================
        JPanel pnlPengingat = buatPanelBagian("REMINDER");
        JPanel gridPengingat = new JPanel(new GridBagLayout());

        lblKonsultasiMedik = new JLabel("-");
        panelKonsultasiMedik = new JPanel(new BorderLayout(8, 0));
        panelKonsultasiMedik.setOpaque(false);
        panelKonsultasiMedik.add(lblKonsultasiMedik, BorderLayout.CENTER);

        lblKonsultasiPPA = new JLabel("Tidak ada konsul PPA");
        lblKonsultasiPPA.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        
        lblAsesmen = new JLabel("-");
        lblVerifikasiSOAPIE = new JLabel("-");
        lblSOAPIEDPJP = new JLabel("-");
        lblVisite = new JLabel("-");

        int rowPengingat = 0;
        tambahBarisStatus(gridPengingat, rowPengingat++, "Konsultasi Medik", panelKonsultasiMedik);
        tambahBarisStatus(gridPengingat, rowPengingat++, "Konsultasi PPA", lblKonsultasiPPA);
        tambahBarisStatus(gridPengingat, rowPengingat++, "Asesmen Awal Medis", lblAsesmen);
        tambahBarisStatus(gridPengingat, rowPengingat++, "Verifikasi SOAPIE", lblVerifikasiSOAPIE);
        tambahBarisStatus(gridPengingat, rowPengingat++, "SOAPIE DPJP Hari Ini", lblSOAPIEDPJP);
        tambahBarisStatus(gridPengingat, rowPengingat++, "Visite Hari Ini", lblVisite);

        pnlPengingat.add(gridPengingat, BorderLayout.NORTH);
        pnlPengingat.setAlignmentX(LEFT_ALIGNMENT);
        panelIsi.add(pnlPengingat);

        // ========================================================
        // BILLING
        // ========================================================
        JPanel pnlBilling = buatPanelBagian("BILLING RAWAT INAP SEMENTARA");
        JPanel gridBilling = new JPanel(new GridBagLayout());

        lblTotalBilling = new JLabel("Rp 0");
        lblTotalBilling.setFont(new Font("Arial", Font.BOLD, 16));

        int rowBilling = 0;
        tambahBaris(gridBilling, rowBilling++, "Total Billing s/d Hari Ini", lblTotalBilling);

        pnlBilling.add(gridBilling, BorderLayout.NORTH);
        pnlBilling.setAlignmentX(LEFT_ALIGNMENT);
        panelIsi.add(pnlBilling);

        // --------------------------------------------------------
        // SCROLL
        // --------------------------------------------------------
        JScrollPane scrollPane = new JScrollPane(panelIsi);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        panelUtama.add(scrollPane, BorderLayout.CENTER);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panelUtama, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    /**
     * Membuat panel bagian.
     */
    private JPanel buatPanelBagian(String judul) {

        JPanel panel = new JPanel(
                new BorderLayout(5, 5)
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createTitledBorder(
                                BorderFactory.createLineBorder(
                                        new Color(190, 190, 190)
                                ),
                                judul
                        ),
                        BorderFactory.createEmptyBorder(
                                5, 5, 5, 5
                        )
                )
        );

        return panel;
    }

    /**
     * Menambahkan baris label biasa.
     */
    private void tambahBaris(
            JPanel panel,
            int row,
            String nama,
            JLabel nilai) {

        GridBagConstraints gbcLabel =
                new GridBagConstraints();

        gbcLabel.gridx = 0;
        gbcLabel.gridy = row;
        gbcLabel.weightx = 0;
        gbcLabel.fill =
                GridBagConstraints.HORIZONTAL;
        gbcLabel.anchor =
                GridBagConstraints.WEST;
        gbcLabel.insets =
                new Insets(4, 3, 4, 10);

        JLabel label = new JLabel(
                nama
        );

        label.setFont(
                new Font("Arial", Font.BOLD, 11)
        );

        panel.add(
                label,
                gbcLabel
        );

        GridBagConstraints gbcNilai =
                new GridBagConstraints();

        gbcNilai.gridx = 1;
        gbcNilai.gridy = row;
        gbcNilai.weightx = 1;
        gbcNilai.fill =
                GridBagConstraints.HORIZONTAL;
        gbcNilai.anchor =
                GridBagConstraints.WEST;
        gbcNilai.insets =
                new Insets(3, 3, 3, 3);

        nilai.setFont(
                new Font("Arial", Font.PLAIN, 11)
        );

        panel.add(
                nilai,
                gbcNilai
        );
    }

    /**
     * Menambahkan baris status.
     */
    private void tambahBarisStatus(
        JPanel panel,
        int row,
        String judul,
        javax.swing.JComponent nilai) {

        GridBagConstraints gbcLabel =
                new GridBagConstraints();

        gbcLabel.gridx = 0;
        gbcLabel.gridy = row;
        gbcLabel.weightx = 0;
        gbcLabel.fill =
                GridBagConstraints.HORIZONTAL;
        gbcLabel.anchor =
                GridBagConstraints.WEST;
        gbcLabel.insets =
                new Insets(4, 3, 4, 10);

        JLabel label = new JLabel(
                judul
        );

        label.setFont(
                new Font("Arial", Font.BOLD, 11)
        );

        panel.add(
                label,
                gbcLabel
        );

        GridBagConstraints gbcNilai =
                new GridBagConstraints();

        gbcNilai.gridx = 1;
        gbcNilai.gridy = row;
        gbcNilai.weightx = 1;
        gbcNilai.fill =
                GridBagConstraints.HORIZONTAL;
        gbcNilai.anchor =
                GridBagConstraints.WEST;
        gbcNilai.insets =
                new Insets(4, 3, 4, 3);

        nilai.setFont(
                new Font("Arial", Font.BOLD, 11)
        );

        panel.add(
                nilai,
                gbcNilai
        );
    }

    // ============================================================
    // SET NO RAWAT
    // ============================================================

    /**
     * Dipanggil dari DlgRawatInap.
     *
     * Contoh:
     *
     * infoPasien.setNoRawat(TNoRw.getText());
     */
    public void setNoRawat(String noRawat) {

        if (noRawat == null) {
            return;
        }

        this.noRawat = noRawat.trim();

        if (this.noRawat.equals("")) {
            return;
        }

        // --------------------------------------------------------
        // Untuk sementara kita kosongkan dahulu.
        // Query akan kita masukkan bertahap.
        // --------------------------------------------------------

        lblNoRawat.setText(this.noRawat);

        tampilIdentitas();
        tampilDPJP();
        tampilKlinis();
        tampilAlergi();
        tampilKonsultasi();
        tampilKonsultasiPPA();
        tampilAsesmen();
        tampilSOAPIE();
        cekSOAPIEDPJP();
        tampilVisite();
        tampilBilling();
        tampilResume();
        tampilRencana();
    }

    // ============================================================
    // DATA IDENTITAS
    // ============================================================
private void tampilIdentitas() {

    if (noRawat == null || noRawat.trim().equals("")) {
        return;
    }

    PreparedStatement ps = null;
    ResultSet rs = null;

    try {

        ps = koneksi.prepareStatement(
            "select "
            + "reg_periksa.no_rkm_medis, "
            + "pasien.nm_pasien, "
            + "pasien.jk, "
            + "reg_periksa.umurdaftar, "
            + "reg_periksa.sttsumur, "
            + "reg_periksa.tgl_registrasi, "
            + "reg_periksa.jam_reg, "
            + "penjab.png_jawab "
            + "from reg_periksa "
            + "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "
            + "inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "
            + "where reg_periksa.no_rawat=?"
        );

        ps.setString(1, noRawat);

        rs = ps.executeQuery();

        if (rs.next()) {

            // ---------------------------------------------
            // NO RM
            // ---------------------------------------------

            lblNoRM.setText(
                rs.getString("no_rkm_medis")
            );

            // ---------------------------------------------
            // NAMA
            // ---------------------------------------------

            lblNama.setText(
                rs.getString("nm_pasien")
            );

            // ---------------------------------------------
            // UMUR
            // ---------------------------------------------

            lblUmur.setText(
                rs.getString("umurdaftar")
                + " "
                + rs.getString("sttsumur")
            );

            // ---------------------------------------------
            // JENIS KELAMIN
            // ---------------------------------------------

            String jk = rs.getString("jk");

            if ("L".equalsIgnoreCase(jk)) {
                lblJK.setText("Laki-laki");
            } else if ("P".equalsIgnoreCase(jk)) {
                lblJK.setText("Perempuan");
            } else {
                lblJK.setText(jk == null ? "-" : jk);
            }

            // ---------------------------------------------
            // NO RAWAT
            // ---------------------------------------------

            lblNoRawat.setText(noRawat);

            // ---------------------------------------------
            // PENJAMIN
            // ---------------------------------------------

            lblPenjamin.setText(
                rs.getString("png_jawab")
            );

            // ---------------------------------------------
            // TANGGAL MASUK
            // ---------------------------------------------

            lblTanggalMasuk.setText(
                rs.getString("tgl_registrasi")
                + " "
                + rs.getString("jam_reg")
            );
        }

    } catch (Exception e) {

        System.out.println(
            "Notif tampilIdentitas : " + e
        );

    } finally {

        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
        }

        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
        }
    }

    // =========================================================
    // KAMAR RAWAT INAP AKTIF
    // =========================================================

    ps = null;
    rs = null;

    try {

        ps = koneksi.prepareStatement(
            "select "
            + "kamar_inap.kd_kamar, "
            + "kamar_inap.tgl_masuk, "
            + "kamar_inap.jam_masuk, "
            + "kamar.kd_kamar, "
            + "kamar.kd_bangsal, "
            + "kamar_inap.stts_pulang "
            + "from kamar_inap "
            + "inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "
            + "where kamar_inap.no_rawat=? "
            + "order by kamar_inap.tgl_masuk desc, "
            + "kamar_inap.jam_masuk desc "
            + "limit 1"
        );

        ps.setString(1, noRawat);

        rs = ps.executeQuery();

        if (rs.next()) {

            String kdKamar =
                    rs.getString("kd_kamar");

            String namaBangsal =
                    rs.getString("kd_bangsal");

            if (namaBangsal == null) {
                namaBangsal = "";
            }

            lblKamar.setText(
                kdKamar + " - " + namaBangsal
            );

            // ---------------------------------------------
            // TANGGAL MASUK RAWAT INAP
            // ---------------------------------------------

            String tglMasuk =
                    rs.getString("tgl_masuk");

            String jamMasuk =
                    rs.getString("jam_masuk");

            if (tglMasuk != null) {

                lblTanggalMasuk.setText(
                    tglMasuk
                    + " "
                    + (jamMasuk == null ? "" : jamMasuk)
                );
            }

            // ---------------------------------------------
            // STATUS PASIEN
            // ---------------------------------------------

            String sttsPulang =
                    rs.getString("stts_pulang");

            if ("-".equals(sttsPulang)) {

                lblStatusPasien.setText(
                    "DIRAWAT"
                );

                lblStatusPasien.setForeground(
                    WARNA_ADA
                );

            } else {

                lblStatusPasien.setText(
                    "SUDAH PULANG"
                );

                lblStatusPasien.setForeground(
                    WARNA_TIDAK_ADA
                );
            }

            // ---------------------------------------------
            // LAMA DIRAWAT
            // ---------------------------------------------

            hitungLamaDirawat(
                tglMasuk
            );

        } else {

            lblKamar.setText("-");
            lblStatusPasien.setText("-");
            lblLamaDirawat.setText("-");
        }

    } catch (Exception e) {

        System.out.println(
            "Notif kamar pasien : " + e
        );

    } finally {

        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
        }

        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
        }
    }
}
private void hitungLamaDirawat(String tanggalMasuk) {

    if (tanggalMasuk == null ||
            tanggalMasuk.trim().equals("")) {

        lblLamaDirawat.setText("-");
        return;
    }

    try {

        java.text.SimpleDateFormat sdf =
                new java.text.SimpleDateFormat(
                        "yyyy-MM-dd"
                );

        java.util.Date tanggal =
                sdf.parse(tanggalMasuk);

        java.util.Date sekarang =
                new java.util.Date();

        long selisih =
                sekarang.getTime()
                - tanggal.getTime();

        long hari =
                selisih
                / (1000L * 60L * 60L * 24L);

        /*
         * Hari pertama dihitung sebagai hari ke-1.
         *
         * Contoh:
         * masuk hari ini = 1 hari
         */

        hari++;

        if (hari < 1) {
            hari = 1;
        }

        lblLamaDirawat.setText(
                hari + " hari"
        );

    } catch (Exception e) {

        lblLamaDirawat.setText(
                "-"
        );

        System.out.println(
                "Notif lama dirawat : " + e
        );
    }
}

    // ============================================================
    // DPJP
    // ============================================================

private void tampilDPJP() {

    if (noRawat == null ||
            noRawat.trim().equals("")) {

        return;
    }

    PreparedStatement ps = null;
    ResultSet rs = null;

    try {

        ps = koneksi.prepareStatement(
            "select dpjp_ranap.kd_dokter "
            + "from dpjp_ranap "
            + "where dpjp_ranap.no_rawat=? "
            + "order by dpjp_ranap.kd_dokter "
            + "limit 1"
        );

        ps.setString(1, noRawat);

        rs = ps.executeQuery();

        String kdDokter = "";

        if (rs.next()) {
            kdDokter =
                    rs.getString("kd_dokter");
        }

        // -----------------------------------------------------
        // JIKA TIDAK ADA DPJP_RANAP
        // GUNAKAN DOKTER DI REG_PERIKSA
        // -----------------------------------------------------

        if (kdDokter == null ||
                kdDokter.trim().equals("")) {

            kdDokter = "";

            try {
                rs.close();
            } catch (Exception e) {
            }

            try {
                ps.close();
            } catch (Exception e) {
            }

            ps = koneksi.prepareStatement(
                "select reg_periksa.kd_dokter "
                + "from reg_periksa "
                + "where reg_periksa.no_rawat=?"
            );

            ps.setString(1, noRawat);

            rs = ps.executeQuery();

            if (rs.next()) {

                kdDokter =
                        rs.getString("kd_dokter");
            }
        }

        // -----------------------------------------------------
        // NAMA DPJP UTAMA
        // -----------------------------------------------------

        if (kdDokter != null &&
                !kdDokter.trim().equals("")) {

            String namaDokter =
                    Sequel.CariDokter(kdDokter);

            if (namaDokter == null ||
                    namaDokter.trim().equals("")) {

                namaDokter = kdDokter;
            }

            lblDPJPUtama.setText(
                    namaDokter
            );

        } else {

            lblDPJPUtama.setText(
                    "-"
            );
        }

    } catch (Exception e) {

        System.out.println(
                "Notif DPJP utama : " + e
        );

        lblDPJPUtama.setText("-");

    } finally {

        try {
            if (rs != null) {
                rs.close();
            }
        } catch (Exception e) {
        }

        try {
            if (ps != null) {
                ps.close();
            }
        } catch (Exception e) {
        }
    }

    // =========================================================
    // DPJP KE-2
    // =========================================================

    ps = null;
    rs = null;

    try {

        ps = koneksi.prepareStatement(
            "select dpjp_ranap.kd_dokter "
            + "from dpjp_ranap "
            + "where dpjp_ranap.no_rawat=? "
            + "order by dpjp_ranap.kd_dokter "
            + "limit 1 offset 1"
        );

        ps.setString(1, noRawat);

        rs = ps.executeQuery();

        if (rs.next()) {

            String kdDokter2 =
                    rs.getString("kd_dokter");

            if (kdDokter2 != null &&
                    !kdDokter2.trim().equals("")) {

                String namaDokter2 =
                        Sequel.CariDokter(
                                kdDokter2
                        );

                if (namaDokter2 == null ||
                        namaDokter2.trim().equals("")) {

                    namaDokter2 =
                            kdDokter2;
                }

                lblDPJPKedua.setText(
                        namaDokter2
                );

            } else {

                lblDPJPKedua.setText(
                        "-"
                );
            }

        } else {

            lblDPJPKedua.setText(
                    "-"
            );
        }

    } catch (Exception e) {

        System.out.println(
                "Notif DPJP kedua : " + e
        );

        lblDPJPKedua.setText("-");

    } finally {

        try {
            if (rs != null) {
                rs.close();
            }
        } catch (Exception e) {
        }

        try {
            if (ps != null) {
                ps.close();
            }
        } catch (Exception e) {
        }
    }
}

    // ============================================================
    // INFORMASI KLINIS
    // ============================================================

    private void tampilKlinis() {

    // =========================================================
    // DIAGNOSA UTAMA
    // =========================================================

    try {

        String diagnosa =
                Sequel.cariIsi(
                    "select concat(diagnosa_pasien.kd_penyakit,' - ',"
                    + "penyakit.nm_penyakit) "
                    + "from diagnosa_pasien "
                    + "inner join penyakit on "
                    + "diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit "
                    + "where diagnosa_pasien.no_rawat=? "
                    + "order by diagnosa_pasien.prioritas "
                    + "limit 1",
                    noRawat
                );

        if (diagnosa == null ||
                diagnosa.trim().equals("")) {

            lblDiagnosaUtama.setText(
                    "Belum ada diagnosa"
            );

        } else {

            lblDiagnosaUtama.setText(
                    diagnosa
            );
        }

    } catch (Exception e) {

        lblDiagnosaUtama.setText("-");

        System.out.println(
                "Notif diagnosa utama : " + e
        );
    }

    // =========================================================
    // ALERGI
    // =========================================================

    /*
     * Untuk alergi kita belum isi dulu.
     *
     * Kita akan mengambil sumber alergi yang memang digunakan
     * oleh modul pemeriksaan pasien Anda agar tidak salah
     * menentukan apakah alergi berasal dari tabel pasien,
     * riwayat alergi, atau tabel lain.
     */

    //lblAlergi.setText("-");
}
    private void tampilAlergi() {
    try {
        String alergi = Sequel.cariIsi(
            "select pasien.alergi " +
            "from pasien " +
            "inner join reg_periksa on pasien.no_rkm_medis=reg_periksa.no_rkm_medis " +
            "where reg_periksa.no_rawat=?",
            noRawat
        );

        if (alergi == null || alergi.trim().equals("")) {
            lblAlergi.setText("BELUM ADA DATA");
        } else {
            lblAlergi.setText(alergi);
        }

    } catch (Exception e) {
        lblAlergi.setText("Gagal membaca alergi");
        System.out.println("Notif alergi : " + e);
    }
}

    // ============================================================
    // KONSULTASI
    // ============================================================
private void cekSOAPIEDPJP() {
    try {

        String hariIni = new java.text.SimpleDateFormat("yyyy-MM-dd")
                .format(new java.util.Date());

        /*
         * Ambil kode dokter DPJP pasien
         */
        String kdDokterDPJP = Sequel.cariIsi(
            "select dpjp_ranap.kd_dokter " +
            "from dpjp_ranap " +
            "where dpjp_ranap.no_rawat=? " +
            "limit 1",
            noRawat
        );

        /*
         * Jika tidak ada di dpjp_ranap,
         * gunakan dokter dari reg_periksa.
         */
        if (kdDokterDPJP == null ||
                kdDokterDPJP.trim().equals("")) {

            kdDokterDPJP = Sequel.cariIsi(
                "select reg_periksa.kd_dokter " +
                "from reg_periksa " +
                "where reg_periksa.no_rawat=? " +
                "limit 1",
                noRawat
            );
        }

        /*
         * Jika DPJP tidak ditemukan
         */
        if (kdDokterDPJP == null ||
                kdDokterDPJP.trim().equals("")) {

            lblSOAPIEDPJP.setText("Belum Ada");
            return;
        }

        /*
         * Cek apakah DPJP sudah input SOAPIE hari ini.
         *
         * pemeriksaan_ranap.nip = kode dokter DPJP
         */
        ps = koneksi.prepareStatement(
            "select count(*) as jumlah " +
            "from pemeriksaan_ranap " +
            "where no_rawat=? " +
            "and tgl_perawatan=? " +
            "and nip=?"
        );

        ps.setString(1, noRawat);
        ps.setString(2, hariIni);
        ps.setString(3, kdDokterDPJP);

        rs = ps.executeQuery();

        int jumlah = 0;

        if (rs.next()) {
            jumlah = rs.getInt("jumlah");
        }

        rs.close();
        ps.close();

        if (jumlah > 0) {
            lblSOAPIEDPJP.setText("Sudah Ada");
        } else {
            lblSOAPIEDPJP.setText("Belum Ada");
        }

    } catch (Exception e) {

        lblSOAPIEDPJP.setText("Belum Ada");

        System.out.println(
            "Gagal cek SOAPIE DPJP : " + e
        );
    }
}

private void cekVerifikasiSOAPIE() {

    try {

        String hariIni =
                new java.text.SimpleDateFormat("yyyy-MM-dd")
                .format(new java.util.Date());

        String kdDokterDPJP = Sequel.cariIsi(
            "select dpjp_ranap.kd_dokter " +
            "from dpjp_ranap " +
            "where dpjp_ranap.no_rawat=? " +
            "limit 1",
            noRawat
        );

        if (kdDokterDPJP == null ||
                kdDokterDPJP.trim().equals("")) {

            kdDokterDPJP = Sequel.cariIsi(
                "select reg_periksa.kd_dokter " +
                "from reg_periksa " +
                "where reg_periksa.no_rawat=?",
                noRawat
            );
        }

        if (kdDokterDPJP == null ||
                kdDokterDPJP.trim().equals("")) {

            lblVerifikasiSOAPIE.setText(
                "DPJP tidak ditemukan"
            );

            return;
        }


        /*
         * ========================================================
         * 1. APAKAH DPJP SUDAH VERIFIKASI SOAPIE HARI INI?
         * ========================================================
         */

        int verifikasiHariIni = 0;

        ps = koneksi.prepareStatement(
            "select count(*) as jumlah " +
            "from pemeriksaan_ranap " +
            "where no_rawat=? " +
            "and tgl_perawatan=? " +
            "and nip<>? " +
            "and status_verifikasi='Terverifikasi'"
        );

        ps.setString(1, noRawat);
        ps.setString(2, hariIni);
        ps.setString(3, kdDokterDPJP);

        rs = ps.executeQuery();

        if (rs.next()) {
            verifikasiHariIni =
                    rs.getInt("jumlah");
        }

        rs.close();
        ps.close();


        /*
         * ========================================================
         * 2. APAKAH ADA SOAPIE LAMA YANG BELUM DIVERIFIKASI?
         * ========================================================
         */

        int belumVerifikasiLama = 0;

        ps = koneksi.prepareStatement(
            "select count(*) as jumlah " +
            "from pemeriksaan_ranap " +
            "where no_rawat=? " +
            "and tgl_perawatan<? " +
            "and nip<>? " +
            "and (status_verifikasi is null " +
            "or trim(status_verifikasi)='' " +
            "or status_verifikasi<>'Terverifikasi')"
        );

        ps.setString(1, noRawat);
        ps.setString(2, hariIni);
        ps.setString(3, kdDokterDPJP);

        rs = ps.executeQuery();

        if (rs.next()) {
            belumVerifikasiLama =
                    rs.getInt("jumlah");
        }

        rs.close();
        ps.close();


        /*
         * ========================================================
         * HASIL
         * ========================================================
         */

        String hasil;

        if (verifikasiHariIni > 0) {

            hasil =
                "Hari ini Sudah Verifikasi SOAPIE";

        } else {

            hasil =
                "Ada SOAPIE yang Belum Diverifikasi";
        }


        if (belumVerifikasiLama > 0) {

            hasil +=
                " - Ada: (" +
                belumVerifikasiLama +
                ") SOAPIE lama yang belum diverifikasi";
        }


        lblVerifikasiSOAPIE.setText(
            hasil
        );


    } catch (Exception e) {

        lblVerifikasiSOAPIE.setText(
            "Gagal Cek Verifikasi SOAPIE"
        );

        System.out.println(
            "Notif verifikasi SOAPIE : " + e
        );
    }
}
private String getNipDPJP() {
   try {

        String kdDokter = Sequel.cariIsi(
            "select dpjp_ranap.kd_dokter " +
            "from dpjp_ranap " +
            "where dpjp_ranap.no_rawat=? " +
            "limit 1",
            noRawat
        );

        // Jika DPJP tidak ditemukan di dpjp_ranap,
        // ambil dari reg_periksa
        if (kdDokter == null || kdDokter.trim().equals("")) {

            kdDokter = Sequel.cariIsi(
                "select reg_periksa.kd_dokter " +
                "from reg_periksa " +
                "where reg_periksa.no_rawat=?",
                noRawat
            );
        }

        if (kdDokter == null || kdDokter.trim().equals("")) {
            return "";
        }

        /*
         * Pada database ini:
         *
         * dokter.kd_dokter = pegawai.nik
         *
         * Jadi NIP/NIK DPJP yang digunakan pada
         * pemeriksaan_ranap adalah pegawai.nik.
         */
        String nipDPJP = Sequel.cariIsi(
            "select pegawai.nik " +
            "from pegawai " +
            "where pegawai.nik=?",
            kdDokter
        );

        if (nipDPJP == null) {
            return "";
        }

        return nipDPJP.trim();

    } catch (Exception e) {

        System.out.println(
            "Gagal mencari NIP DPJP : " + e
        );

        return "";
}
}
private void cekVerifikasiSOAPIELama() {
    try {
        String nipDPJP = getNipDPJP();

        ps = koneksi.prepareStatement(
            "select tgl_perawatan, count(*) as jumlah " +
            "from pemeriksaan_ranap " +
            "where no_rawat=? " +
            "and nip<>? " +
            "and (status_verifikasi is null " +
            "or status_verifikasi<>'Terverifikasi') " +
            "group by tgl_perawatan " +
            "order by tgl_perawatan desc"
        );

        ps.setString(1, noRawat);
        ps.setString(2, nipDPJP);

        rs = ps.executeQuery();

        StringBuilder hasil = new StringBuilder();

        while (rs.next()) {
            hasil.append(rs.getString("tgl_perawatan"))
                 .append(" : ")
                 .append(rs.getInt("jumlah"))
                 .append(" catatan<br>");
        }

        if (hasil.length() == 0) {

            lblVerifikasiSOAPIE.setText(
                "<html><b>SUDAH</b> - Semua SOAPIE sudah terverifikasi</html>"
            );

        } else {

            lblVerifikasiSOAPIE.setText(
                "<html><b>BELUM</b> - SOAPIE belum diverifikasi:<br>" +
                hasil.toString() +
                "</html>"
            );
        }

    } catch (Exception e) {

        lblVerifikasiSOAPIE.setText(
            "GAGAL CEK VERIFIKASI"
        );

        System.out.println(
            "Notif verifikasi SOAPIE lama : " + e
        );
    }
}
private void tampilKonsultasi() {
    try {
        String login = akses.getkode();

        System.out.println("======================================");
        System.out.println("CEK KONSULTASI MEDIK DOKTER LOGIN");
        System.out.println("Login          : " + login);
        System.out.println("No Rawat       : " + noRawat);

        // Bukan login dokter
        if (login == null || login.trim().equals("")
                || login.equals("Admin Utama")) {

            System.out.println("Login bukan dokter");

            lblKonsultasiMedik.setText(
                "<html><b>INFO</b> - Login bukan dokter</html>"
            );

            return;
        }

        // Kode dokter yang sedang login
        String kdDokterLogin = getKodeDokterLogin();

        System.out.println(
            "Kode Dokter    : " + kdDokterLogin
        );

        if (kdDokterLogin == null ||
            kdDokterLogin.trim().equals("")) {

            lblKonsultasiMedik.setText(
                "<html><b>INFO</b> - Dokter login tidak ditemukan</html>"
            );

            return;
        }

        /*
         * Konsultasi:
         *
         * 1. Untuk pasien/no rawat ini
         * 2. Ditujukan kepada dokter login
         * 3. Belum mempunyai jawaban
         */
        String sql =
            "select " +
            "konsultasi_medik.no_permintaan, " +
            "konsultasi_medik.tanggal, " +
            "konsultasi_medik.jenis_permintaan, " +
            "konsultasi_medik.kd_dokter, " +
            "dokter.nm_dokter, " +
            "konsultasi_medik.diagnosa_kerja, " +
            "konsultasi_medik.uraian_konsultasi " +

            "from konsultasi_medik " +

            "inner join dokter " +
            "on konsultasi_medik.kd_dokter=dokter.kd_dokter " +

            "where konsultasi_medik.no_rawat=? " +

            "and konsultasi_medik.kd_dokter_dikonsuli=? " +

            "and not exists ( " +
                "select 1 " +
                "from jawaban_konsultasi_medik " +
                "where jawaban_konsultasi_medik.no_permintaan=" +
                "konsultasi_medik.no_permintaan " +
            ") " +

            "order by konsultasi_medik.tanggal desc";

        ps = koneksi.prepareStatement(sql);

        ps.setString(1, noRawat);
        ps.setString(2, kdDokterLogin);

        rs = ps.executeQuery();

        StringBuilder hasil = new StringBuilder();

        int jumlah = 0;

        java.text.SimpleDateFormat sdf =
            new java.text.SimpleDateFormat(
                "dd-MM-yyyy HH:mm"
            );

        while (rs.next()) {

            jumlah++;

            String noPermintaan =
                rs.getString("no_permintaan");

            String tanggal =
                sdf.format(rs.getTimestamp("tanggal"));

            String namaDokter =
                rs.getString("nm_dokter");

            //String jenis =
               // rs.getString("jenis_permintaan");

           // String diagnosa =
               // rs.getString("diagnosa_kerja");

            //String uraian =
             //   rs.getString("uraian_konsultasi");

            if (namaDokter == null ||
                namaDokter.trim().equals("")) {
                namaDokter = "-";
            }

          //  if (jenis == null ||
          //      jenis.trim().equals("")) {
          //      jenis = "-";
           // }

          //  if (diagnosa == null ||
          //      diagnosa.trim().equals("")) {
          //      diagnosa = "-";
           // }

           // if (uraian == null ||
           //     uraian.trim().equals("")) {
           //     uraian = "-";
           // }

            /*
             * Escape HTML
             */
            namaDokter = namaDokter
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");

        //    jenis = jenis
        //        .replace("&", "&amp;")
         //       .replace("<", "&lt;")
         //       .replace(">", "&gt;");

          //  diagnosa = diagnosa
          //      .replace("&", "&amp;")
           //     .replace("<", "&lt;")
           //     .replace(">", "&gt;");

          //  uraian = uraian
           //     .replace("&", "&amp;")
            //    .replace("<", "&lt;")
            //    .replace(">", "&gt;");

            hasil.append(
                "<b>"
            )
            .append(tanggal)
            .append("</b> dari <b>")
            .append(namaDokter)
            .append("</b><br>");

           // .append("Jenis : ")
          //  .append(jenis)
           // .append("<br>")

           // .append("Diagnosa : ")
            //.append(diagnosa)
            //.append("<br>")

            //.append("Konsultasi : ")
            //.append(uraian)
            //.append("<br><br>");
        }

        if (jumlah == 0) {

            lblKonsultasiMedik.setText(
                "<html>" +
                "Tidak ada konsul medik" +
                "</html>"
            );

            System.out.println(
                "Hasil         : Tidak ada konsul"
            );

        } else {

            lblKonsultasiMedik.setText(
                "<html>" +
                "<b>Ada Konsultasi Medik Belum Dijawab Untuk Pasien Ini :</b>" +
                "<br>" +
                hasil.toString() +
                "</html>"
            );

            System.out.println(
                "Jumlah Konsul : " + jumlah
            );
        }

        System.out.println("======================================");

    } catch (Exception e) {

        System.out.println(
            "Notifikasi Konsultasi Medik : " + e
        );

        lblKonsultasiMedik.setText(
            "<html>" +
            "<b>GAGAL</b> membaca konsultasi medik" +
            "</html>"
        );
    }
}

private String getKodeDokterLogin() {
    try {
        String nikLogin = akses.getkode();

        if (nikLogin == null || nikLogin.trim().equals("")
                || nikLogin.equals("Admin Utama")) {
            return "";
        }

        String kdDokter = Sequel.cariIsi(
            "select dokter.kd_dokter " +
            "from dokter " +
            "where dokter.kd_dokter=?",
            nikLogin
        );

        if (kdDokter == null) {
            return "";
        }

        return kdDokter.trim();

    } catch (Exception e) {
        System.out.println(
            "Gagal mencari kode dokter login : " + e
        );
        return "";
    }
}
    // ============================================================
    // ASESMEN
    // ============================================================

private void tampilAsesmen() {

    if (noRawat == null || noRawat.trim().equals("")) {
        lblAsesmen.setText("Belum Ada");
        return;
    }

    PreparedStatement psAsesmen = null;
    ResultSet rsAsesmen = null;

    try {

        /*
         * =========================================================
         * AMBIL DPJP UTAMA
         *
         * DPJP utama = data pertama pada dpjp_ranap
         * =========================================================
         */

        String kdDokterDPJP = Sequel.cariIsi(
            "select dpjp_ranap.kd_dokter " +
            "from dpjp_ranap " +
            "where dpjp_ranap.no_rawat=? " +
            "order by dpjp_ranap.kd_dokter " +
            "limit 1",
            noRawat
        );

        /*
         * Jika tidak ada data DPJP di dpjp_ranap,
         * gunakan dokter dari reg_periksa.
         */
        if (kdDokterDPJP == null ||
                kdDokterDPJP.trim().equals("")) {

            kdDokterDPJP = Sequel.cariIsi(
                "select reg_periksa.kd_dokter " +
                "from reg_periksa " +
                "where reg_periksa.no_rawat=? " +
                "limit 1",
                noRawat
            );
        }

        /*
         * DPJP tidak ditemukan
         */
        if (kdDokterDPJP == null ||
                kdDokterDPJP.trim().equals("")) {

            lblAsesmen.setText("Belum Ada");
            return;
        }

        /*
         * =========================================================
         * CEK ASESMEN AWAL MEDIS MILIK DPJP UTAMA
         *
         * Harus memenuhi:
         *
         * no_rawat     = pasien
         * kd_dokter    = DPJP utama
         * =========================================================
         */

        psAsesmen = koneksi.prepareStatement(
            "select count(*) as jumlah " +
            "from penilaian_medis_ranap " +
            "where no_rawat=? " +
            "and kd_dokter=?"
        );

        psAsesmen.setString(1, noRawat);
        psAsesmen.setString(2, kdDokterDPJP);

        rsAsesmen = psAsesmen.executeQuery();

        int jumlah = 0;

        if (rsAsesmen.next()) {
            jumlah = rsAsesmen.getInt("jumlah");
        }

        /*
         * HASIL
         */
        if (jumlah > 0) {
            lblAsesmen.setText("Sudah Ada");
        } else {
            lblAsesmen.setText("Belum Ada");
        }

    } catch (Exception e) {

        lblAsesmen.setText("Belum Ada");

        System.out.println(
            "Gagal mengecek asesmen awal medis DPJP utama : "
            + e
        );

    } finally {

        try {
            if (rsAsesmen != null) {
                rsAsesmen.close();
            }
        } catch (Exception e) {
        }

        try {
            if (psAsesmen != null) {
                psAsesmen.close();
            }
        } catch (Exception e) {
        }
    }
}

    // ============================================================
    // SOAPIE
    // ============================================================

private void tampilSOAPIE() {
    try {

        String hariIni = new java.text.SimpleDateFormat("yyyy-MM-dd")
                .format(new java.util.Date());

        String nipDPJP = getNipDPJP();

        if (nipDPJP == null || nipDPJP.trim().equals("")) {
            lblVerifikasiSOAPIE.setText(
                "DPJP tidak ditemukan"
            );
            return;
        }

        int belumVerifikasi = 0;

        /*
         * Cek SOAPIE hari ini yang BELUM diverifikasi DPJP.
         *
         * SOAPIE milik DPJP sendiri tidak ikut dihitung,
         * karena DPJP tidak perlu memverifikasi SOAPIE miliknya sendiri.
         *
         * Status dianggap BELUM diverifikasi apabila:
         * - NULL
         * - kosong
         * - bukan "Terverifikasi"
         */
        ps = koneksi.prepareStatement(
            "select count(*) as jumlah " +
            "from pemeriksaan_ranap " +
            "where no_rawat=? " +
            "and tgl_perawatan=? " +
            "and nip<>? " +
            "and ( " +
                "status_verifikasi is null " +
                "or trim(status_verifikasi)='' " +
                "or status_verifikasi<>'Terverifikasi' " +
            ")"
        );

        ps.setString(1, noRawat);
        ps.setString(2, hariIni);
        ps.setString(3, nipDPJP);

        rs = ps.executeQuery();

        if (rs.next()) {
            belumVerifikasi = rs.getInt("jumlah");
        }

        rs.close();
        ps.close();

        /*
         * LOGIKA UTAMA:
         *
         * Masih ada SOAPIE belum diverifikasi
         *     -> Hari ini Belum Verifikasi SOAPIE
         *
         * Tidak ada SOAPIE yang belum diverifikasi
         *     -> Hari ini Sudah Verifikasi SOAPIE
         */
        if (belumVerifikasi > 0) {

            lblVerifikasiSOAPIE.setText(
                "Ada "
                + belumVerifikasi
                + " SOAPIE yang belum diverifikasi"
            );

        } else {

            lblVerifikasiSOAPIE.setText(
                "Hari ini Sudah Verifikasi SOAPIE"
            );
        }

    } catch (Exception e) {

        lblVerifikasiSOAPIE.setText(
            "Gagal Cek Verifikasi SOAPIE"
        );

        System.out.println(
            "Notif verifikasi SOAPIE : " + e
        );
    }
}

    // ============================================================
    // VISITE
    // ============================================================

private void tampilVisite() {

    if (noRawat == null || noRawat.trim().equals("")) {
        lblVisite.setText("DPJP belum visite");
        return;
    }

    PreparedStatement psVisite = null;
    ResultSet rsVisite = null;

    try {

        /*
         * =========================================================
         * AMBIL DPJP UTAMA
         * =========================================================
         *
         * Sama dengan logika DPJP utama yang kita gunakan
         * pada informasi pasien dan asesmen.
         */

        String kdDokterDPJP = Sequel.cariIsi(
            "select dpjp_ranap.kd_dokter " +
            "from dpjp_ranap " +
            "where dpjp_ranap.no_rawat=? " +
            "order by dpjp_ranap.kd_dokter " +
            "limit 1",
            noRawat
        );

        /*
         * Jika tidak ada data dpjp_ranap,
         * gunakan dokter pada reg_periksa.
         */
        if (kdDokterDPJP == null ||
                kdDokterDPJP.trim().equals("")) {

            kdDokterDPJP = Sequel.cariIsi(
                "select reg_periksa.kd_dokter " +
                "from reg_periksa " +
                "where reg_periksa.no_rawat=? " +
                "limit 1",
                noRawat
            );
        }

        /*
         * DPJP tidak ditemukan
         */
        if (kdDokterDPJP == null ||
                kdDokterDPJP.trim().equals("")) {

            lblVisite.setText("DPJP belum visite");
            return;
        }

        /*
         * =========================================================
         * CEK TINDAKAN VISITE HARI INI
         * =========================================================
         *
         * Tindakan yang dianggap sebagai VISITE:
         *
         * RI01121
         * RI01126
         * RI01065
         * RI01124
         *
         * Dan tindakan tersebut harus dilakukan oleh DPJP.
         */

        psVisite = koneksi.prepareStatement(
            "select count(*) as jumlah " +
            "from rawat_inap_dr " +
            "where no_rawat=? " +
            "and kd_dokter=? " +
            "and tgl_perawatan=? " +
            "and kd_jenis_prw in (" +
                "'RI01121'," +
                "'RI01126'," +
                "'RI01065'," +
                "'RI01124'" +
            ")"
        );

        String hariIni =
            new java.text.SimpleDateFormat("yyyy-MM-dd")
                .format(new java.util.Date());

        psVisite.setString(1, noRawat);
        psVisite.setString(2, kdDokterDPJP);
        psVisite.setString(3, hariIni);

        rsVisite = psVisite.executeQuery();

        int jumlahVisite = 0;

        if (rsVisite.next()) {
            jumlahVisite = rsVisite.getInt("jumlah");
        }

        /*
         * =========================================================
         * HASIL
         * =========================================================
         */

        if (jumlahVisite > 0) {

            lblVisite.setText(
                "Sudah visite Hari Ini"
            );

        } else {

            lblVisite.setText(
                "DPJP belum visite"
            );
        }

    } catch (Exception e) {

        lblVisite.setText(
            "DPJP belum visite"
        );

        System.out.println(
            "Gagal mengecek visite DPJP : " + e
        );

    } finally {

        try {
            if (rsVisite != null) {
                rsVisite.close();
            }
        } catch (Exception e) {
        }

        try {
            if (psVisite != null) {
                psVisite.close();
            }
        } catch (Exception e) {
        }
    }
}

    // ============================================================
    // BILLING
    // ============================================================

    private void tampilBilling() {

        /*
         * Billing akan kita ambil dari mekanisme
         * billing rawat inap yang sudah digunakan
         * oleh DlgRawatInap/Khanza.
         */

        lblTotalBilling.setText(
                "Rp 0"
        );
    }

    // ============================================================
    // RESUME
    // ============================================================

    private void tampilResume() {

        /*
         * Akan dicek apakah resume pasien sudah ada.
         */

        lblResumePasien.setText("-");
    }

    // ============================================================
    // RENCANA OPERASI / RUJUK
    // ============================================================

    private void tampilRencana() {

        lblRencanaOperasi.setText("-");
        lblRencanaRujuk.setText("-");
    }

    // ============================================================
    // STATUS HELPER
    // ============================================================

    private void setStatus(
            JLabel label,
            String status) {

        label.setText(status);

        if (status == null) {
            label.setForeground(
                    WARNA_TIDAK_ADA
            );
            return;
        }

        if (status.equalsIgnoreCase("SUDAH")) {

            label.setForeground(
                    WARNA_SUDAH
            );

        } else if (
                status.equalsIgnoreCase("ADA")) {

            label.setForeground(
                    WARNA_ADA
            );

        } else if (
                status.equalsIgnoreCase("BELUM")) {

            label.setForeground(
                    WARNA_BELUM
            );

        } else {

            label.setForeground(
                    WARNA_TIDAK_ADA
            );
        }
    }

    // ============================================================
    // KOSONGKAN
    // ============================================================

    private void kosongkanInformasi() {

        lblNoRM.setText("-");
        lblNama.setText("-");
        lblUmur.setText("-");
        lblJK.setText("-");
        lblNoRawat.setText("-");
        lblKamar.setText("-");
        lblPenjamin.setText("-");
        lblTanggalMasuk.setText("-");
        lblLamaDirawat.setText("-");
        lblStatusPasien.setText("-");

        lblDPJPUtama.setText("-");
        lblDPJPKedua.setText("-");
        lblDiagnosaUtama.setText("-");
        lblAlergi.setText("-");
        lblResumePasien.setText("-");
        lblRencanaOperasi.setText("-");
        lblRencanaRujuk.setText("-");

        lblKonsultasiMedik.setText("-");
        lblKonsultasiPPA.setText("-");
        lblAsesmen.setText("-");
        lblVerifikasiSOAPIE.setText("-");
        lblSOAPIEDPJP.setText("-");
        lblVisite.setText("-");

        lblTotalBilling.setText(
                "Rp 0"
        );
    }

    // ============================================================
    // NETBEANS INIT COMPONENT
    // ============================================================
private void tampilKonsultasiPPA() {
    if (noRawat == null || noRawat.trim().equals("")) {
        lblKonsultasiPPA.setText("Tidak ada konsul PPA");
        return;
    }

    String kdDokterLogin = getKodeDokterLogin();

    if (kdDokterLogin == null || kdDokterLogin.trim().equals("")) {
        lblKonsultasiPPA.setText("Tidak ada konsul PPA");
        return;
    }

    StringBuilder html = new StringBuilder();
    boolean adaData = false;

    try {
        PreparedStatement ps = koneksi.prepareStatement(
            "select " +
            "konsultasi_perawat.no_permintaan, " +
            "konsultasi_perawat.tanggal, " +
            "konsultasi_perawat.nip, " +
            "pegawai.nama " +
            "from konsultasi_perawat " +
            "inner join pegawai " +
            "on konsultasi_perawat.nip=pegawai.nik " +
            "where konsultasi_perawat.no_rawat=? " +
            "and konsultasi_perawat.kd_dokter_dikonsuli=? " +
            "and not exists ( " +
                "select 1 " +
                "from jawaban_konsultasi_perawat " +
                "where jawaban_konsultasi_perawat.no_permintaan=" +
                "konsultasi_perawat.no_permintaan " +
            ") " +
            "order by konsultasi_perawat.tanggal desc"
        );

        ps.setString(1, noRawat);
        ps.setString(2, kdDokterLogin);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            adaData = true;

            String tanggal = rs.getString("tanggal");
            String namaPerawat = rs.getString("nama");

            if (namaPerawat == null || namaPerawat.trim().equals("")) {
                namaPerawat = rs.getString("nip");
            }

            if (html.length() == 0) {
                html.append("<html>");
                html.append("<b>Ada Konsultasi PPA Belum Dijawab Untuk Pasien Ini :</b><br>");
            }

            html.append(tanggal)
                .append(" dari : ")
                .append(namaPerawat)
                .append("<br>");
        }

        rs.close();
        ps.close();

        if (adaData) {
            html.append("</html>");
            lblKonsultasiPPA.setText(html.toString());
        } else {
            lblKonsultasiPPA.setText("Tidak ada konsul PPA");
        }

    } catch (Exception e) {
        System.out.println(
            "Gagal menampilkan konsultasi PPA : " + e
        );

        lblKonsultasiPPA.setText(
            "Gagal mengambil data konsul PPA"
        );
    }
}

       
    
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">                          
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
        pack();
    }
    // </editor-fold>                        

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DlgInfoPasienRanap.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DlgInfoPasienRanap.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DlgInfoPasienRanap.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DlgInfoPasienRanap.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DlgInfoPasienRanap().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                     
    // End of variables declaration                   

}


    // </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables


