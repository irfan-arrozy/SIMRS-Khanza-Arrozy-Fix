package simrskhanza;

import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.Period;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import java.time.temporal.ChronoUnit;
import java.awt.*;
import java.awt.Color;
import javax.swing.JTextArea;
import java.sql.Date;
import java.text.SimpleDateFormat;

public class DlgInfoPasien extends JDialog {

    //==========================================================
    // DATABASE
    //==========================================================

    private final Connection koneksi = koneksiDB.condb();

    private PreparedStatement ps;
    private ResultSet rs;

    private final sekuel Sequel = new sekuel();
    private final validasi Valid = new validasi();

    //==========================================================
    // PARAMETER
    //==========================================================

    private String noRawat = "";
    private String noRM = "";
    private String kdPenjab = "";

    //==========================================================
    // IDENTITAS PASIEN
    //==========================================================

    private JLabel lblRM;
    private JLabel lblNama;
    private JLabel lblJK;
    private JLabel lblUmur;
    private JLabel lblAlamat;
    private JLabel lblGolDarah;
    private JLabel lblPenjamin;

    //==========================================================
    // KUNJUNGAN TERAKHIR
    //==========================================================

    //private JLabel lblTanggal;
   // private JLabel lblPoli;
    //private JLabel lblDokter;
    //private JLabel lblStatus;

    //==========================================================
    // STATISTIK
    //==========================================================

    private JLabel lblTotalRalan;
    private JLabel lblTotalRanap;
    private JLabel lblTotalKunjungan;

    //==========================================================
    // INFORMASI PENTING
    //==========================================================

    private JPanel panelAlert;

    private JTextArea txtDiagnosa;
    private JTextArea txtRanap;
    //private JLabel lblPenjaminInfo;
    //private JLabel lblGolDarahInfo;

    //==========================================================
    // RIWAYAT KUNJUNGAN
    //==========================================================

    private JTable tbRiwayat;
    private DefaultTableModel tabMode;

    //==========================================================
    // BUTTON
    //==========================================================

    private JButton btnRefresh;
    private JButton btnTutup;

private String riwayatRanap = "-";
//private String diagnosaTerakhir = "-";

//==========================================================
// DATA ALERT
//==========================================================

//private String diagnosaTerakhir = "-";

// Rawat Jalan
private String ralanTanggal = "-";
private String ralanPoli = "-";
private String ralanDokter = "-";

// Rawat Inap
private long ranapHari = -1;
//private String ranapTanggal = "-";
//private String ranapRuangan = "-";

    //==========================================================
    // FONT
    //==========================================================

    private final Font FONT_TITLE =
            new Font("Tahoma", Font.BOLD, 13);

    private final Font FONT_NORMAL =
            new Font("Tahoma", Font.PLAIN, 12);

    private final Font FONT_BOLD =
            new Font("Tahoma", Font.BOLD, 12);
   // private JLabel lblDiagnosa;
//private JLabel lblRanap;
private JTextArea txtRalan;
private String diagnosaTerakhir = "-";

// Rawat Jalan
private String tglRalan = "-";
private String poliRalan = "-";
private String dokterRalan = "-";

// Rawat Inap
private String hariRanap = "-";
private String tglPulang = "-";
private String ruangRanap = "-";
//private long ranapHari = -1;

private String ranapMasuk = "-";
private String ranapTanggal = "-";
private String ranapRuangan = "-";
private String ranapCaraPulang = "-";
private String ranapLama = "-";
private String ralanStatusKontrol = "-";
private String ralanKdDokter = "";
private String resepTerakhir = "-";
private String resepTanggal = "-";

private String labTerakhir = "-";
private String labTanggal = "-";
private JLabel lblStatusPRB;
private JLabel lblPersetujuan;
private JLabel lblHbA1c;
private JLabel lblTiroid;
private String operasiTanggal = "-";
private String operasiJenis = "-";
private String operasiOperator = "-";

private JTextArea txtOperasi;


    //==========================================================
    // CONSTRUCTOR
    //==========================================================

    public DlgInfoPasien(Frame parent, boolean modal) {

        super(parent, modal);

        initUI();

    }

    //==========================================================
    // BUILD USER INTERFACE
    //==========================================================

    private void initUI() {

        
 
        
      
    setTitle("Informasi Pasien");
    setModal(true);
    setResizable(false);
    setSize(1000,820);
    setLocationRelativeTo(getParent());
    setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    setLayout(new BorderLayout(8,8));

    
    
JPanel panelTop = new JPanel(new GridLayout(1,2,8,0));

JPanel panelKiri = new JPanel(new GridLayout(2,1,5,5));

panelKiri.add(createHeader());
panelKiri.add(createAdministrasiPanel());



panelTop.add(panelKiri);
panelTop.add(createAlertPanel());


panelTop.setPreferredSize(new Dimension(1000,330));
add(panelTop, BorderLayout.NORTH);


    //----------------------------------------
    // PANEL TENGAH
    //----------------------------------------

JPanel panelCenter = new JPanel();
panelCenter.setLayout(new BoxLayout(panelCenter, BoxLayout.Y_AXIS));

panelCenter.add(createInfoLainPanel());
panelCenter.add(Box.createVerticalStrut(8));

panelCenter.add(createStatistikPanel());
panelCenter.add(Box.createVerticalStrut(8));

panelCenter.add(createRiwayatPanel());

add(panelCenter, BorderLayout.CENTER);

    //----------------------------------------
    // BUTTON
    //----------------------------------------

    add(createButtonPanel(), BorderLayout.SOUTH);

    initShortcut();
}    
    private void loadIdentitas(String noRM){

        

    clearIdentitas();

    String sql =
            "SELECT " +
            "p.no_rkm_medis," +
            "p.nm_pasien," +
            "p.jk," +
            "p.tgl_lahir," +
            "p.alamat," +
            "p.gol_darah," +
            "pj.png_jawab " +
            "FROM pasien p " +
            "LEFT JOIN penjab pj ON p.kd_pj=pj.kd_pj " +
            "WHERE p.no_rkm_medis=?";

    try{

        ps = koneksi.prepareStatement(sql);
        ps.setString(1,noRM);

        rs = ps.executeQuery();

        if(rs.next()){

            lblRM.setText(rs.getString("no_rkm_medis"));

            lblNama.setText(rs.getString("nm_pasien"));

            lblJK.setText(
                    rs.getString("jk").equals("L") ?
                    "Laki-laki" :
                    "Perempuan");

            lblAlamat.setText(rs.getString("alamat"));

            lblGolDarah.setText(rs.getString("gol_darah"));

            lblPenjamin.setText(rs.getString("png_jawab"));

            java.sql.Date lahir =
                    rs.getDate("tgl_lahir");

            if(lahir!=null){

                Period umur =
                        Period.between(
                                lahir.toLocalDate(),
                                LocalDate.now());

                lblUmur.setText(
                        umur.getYears()+" Th "
                      + umur.getMonths()+" Bl");
            }

        }

    }catch(Exception e){

        System.out.println("loadIdentitas : "+e);

    }finally{

        try{

            if(rs!=null) rs.close();
            if(ps!=null) ps.close();

        }catch(Exception ex){}

    }


    }

  
    private void loadStatistik(){


    lblTotalRalan.setText("Rawat Jalan : 0");
    lblTotalRanap.setText("Rawat Inap : 0");
    lblTotalKunjungan.setText("Total : 0");

    String sql =
            "SELECT " +
            "COALESCE(SUM(IF(status_lanjut='Ralan',1,0)),0) AS total_ralan," +
            "COALESCE(SUM(IF(status_lanjut='Ranap',1,0)),0) AS total_ranap," +
            "COUNT(*) AS total_kunjungan " +
            "FROM reg_periksa " +
            "WHERE no_rkm_medis=?";

    try{

        ps = koneksi.prepareStatement(sql);
        ps.setString(1,noRM);

        rs = ps.executeQuery();

        if(rs.next()){

            lblTotalRalan.setText(
                    "Rawat Jalan : "
                    + rs.getInt("total_ralan"));

            lblTotalRanap.setText(
                    "Rawat Inap : "
                    + rs.getInt("total_ranap"));

            lblTotalKunjungan.setText(
                    "Total : "
                    + rs.getInt("total_kunjungan"));

        }

    }catch(Exception e){

        System.out.println(
                "loadStatistik : " + e);

    }finally{

        try{

            if(rs!=null) rs.close();
            if(ps!=null) ps.close();

        }catch(Exception ex){}

    

}
    }

    private void loadDiagnosa(){


    diagnosaTerakhir = "-";

    String sql =
            "SELECT " +
            "p.nm_penyakit " +
            "FROM diagnosa_pasien dp " +
            "INNER JOIN penyakit p " +
            "ON dp.kd_penyakit=p.kd_penyakit " +
            "INNER JOIN reg_periksa rp " +
            "ON dp.no_rawat=rp.no_rawat " +
            "WHERE rp.no_rkm_medis=? " +
            "AND dp.prioritas=1 " +
            "ORDER BY " +
            "rp.tgl_registrasi DESC," +
            "rp.jam_reg DESC " +
            "LIMIT 1";

    try{

        ps = koneksi.prepareStatement(sql);

        ps.setString(1,noRM);

        rs = ps.executeQuery();

        if(rs.next()){

            diagnosaTerakhir =
                    rs.getString("nm_penyakit");

        }

    }catch(Exception e){

        System.out.println(
                "loadDiagnosa : "
                + e.getMessage());

    }finally{

        try{

            if(rs!=null) rs.close();

            if(ps!=null) ps.close();

        }catch(Exception ex){

        }

    }


    }

 
private void loadAlert(){

    //------------------------------------------------------
    // Diagnosa Terakhir
    //------------------------------------------------------

    txtDiagnosa.setText(diagnosaTerakhir);

    //------------------------------------------------------
    // Riwayat Rawat Jalan
    //------------------------------------------------------

    if(ralanTanggal.equals("-")){

        txtRalan.setText(
                "Belum pernah rawat jalan");

    }else{

        txtRalan.setText(
                "Tanggal : " + ralanTanggal + "\n"
              + "Poli    : " + ralanPoli + "\n"
              + "Dokter  : " + ralanDokter + "\n"
        + "Status Kontrol : " + ralanStatusKontrol);

    }

    //------------------------------------------------------
    // Riwayat Rawat Inap
    //------------------------------------------------------

    if(ranapHari < 0){

        txtRanap.setText(
                "Belum pernah rawat inap");

    }else{

        txtRanap.setText(
    "Terakhir    : " + ranapHari + " hari lalu\n"
  + "Masuk       : " + ranapMasuk + "\n"
  + "Pulang      : " + ranapTanggal + "\n"
  + "Lama Inap   : " + ranapLama + " hari\n"
  + "Ruangan     : " + ranapRuangan + "\n"
  + "Cara Pulang : " + ranapCaraPulang);

    }
if(operasiTanggal.equals("-")){

    txtOperasi.setText("Belum pernah menjalani operasi");

}else{

    txtOperasi.setText(
          "Tgl Operasi   : " + operasiTanggal + "\n"
        + "Jenis Operasi : " + operasiJenis + "\n"
        + "Operator      : " + operasiOperator);

}

}

    private void loadRiwayat(){


    tabMode.setRowCount(0);

    String sql =
    "SELECT " +
    "rp.tgl_registrasi, " +
    "rp.no_rawat, " +

    "CASE " +
    "WHEN rp.status_lanjut='Ranap' THEN IFNULL(bg.nm_bangsal,'-') " +
    "ELSE pl.nm_poli " +
    "END AS unit, " +

    "d.nm_dokter, " +

    "IFNULL(GROUP_CONCAT(DISTINCT py.nm_penyakit ORDER BY dp.prioritas SEPARATOR ', '),'-') AS diagnosa, " +

    "rp.status_lanjut, " +
    "rp.status_bayar, " +
    "ki.tgl_keluar " +

    "FROM reg_periksa rp " +

    "LEFT JOIN poliklinik pl " +
    "ON rp.kd_poli=pl.kd_poli " +

    "LEFT JOIN dokter d " +
    "ON rp.kd_dokter=d.kd_dokter " +

    "LEFT JOIN diagnosa_pasien dp " +
    "ON dp.no_rawat=rp.no_rawat " +

    "LEFT JOIN penyakit py " +
    "ON py.kd_penyakit=dp.kd_penyakit " +

    "LEFT JOIN kamar_inap ki " +
    "ON ki.no_rawat=rp.no_rawat " +


            
    "LEFT JOIN kamar km " +
    "ON km.kd_kamar = ki.kd_kamar " +

    "LEFT JOIN bangsal bg " +
    "ON bg.kd_bangsal = km.kd_bangsal " +

    "WHERE rp.no_rkm_medis=? " +

    "GROUP BY rp.no_rawat " +

    "ORDER BY rp.tgl_registrasi DESC,rp.jam_reg DESC " +

    "LIMIT 10";

    try{

        ps = koneksi.prepareStatement(sql);

        ps.setString(1, noRM);

        rs = ps.executeQuery();

        while(rs.next()){

    tabMode.addRow(new Object[]{

        rs.getString("tgl_registrasi"),
        rs.getString("no_rawat"),
        rs.getString("unit"),
        rs.getString("nm_dokter"),
        rs.getString("diagnosa"),
        rs.getString("status_lanjut"),
        rs.getString("status_bayar"),

        rs.getDate("tgl_keluar")==null ?
            "-" :
            rs.getString("tgl_keluar")

    });

}

        

    }catch(Exception e){

        System.out.println("loadRiwayat : " + e.getMessage());

    }finally{

        try{

            if(rs!=null) rs.close();

            if(ps!=null) ps.close();

        }catch(Exception ex){

        }

    }


    }

    //==========================================================
    // CLEAR
    //==========================================================

    private void clearIdentitas(){
            lblRM.setText("-");
    lblNama.setText("-");
    lblJK.setText("-");
    lblUmur.setText("-");
    lblAlamat.setText("-");
    lblGolDarah.setText("-");
    lblPenjamin.setText("-");

    }

    private void clearForm(){


    noRM="";
    noRawat="";
    diagnosaTerakhir="-";
    riwayatRanap="-";

    clearIdentitas();

    //lblTanggal.setText("-");
   // lblPoli.setText("-");
   // lblDokter.setText("-");
   // lblStatus.setText("-");

    lblTotalRalan.setText("Rawat Jalan : 0");
    lblTotalRanap.setText("Rawat Inap : 0");
    lblTotalKunjungan.setText("Total : 0");

    tabMode.setRowCount(0);


    }

    //==========================================================
    // SHOW
    //==========================================================

    public void tampil(String noRawat){
       

    clearForm();

    this.noRawat = noRawat;

    try{

        ps = koneksi.prepareStatement(

                "SELECT no_rkm_medis " +
                "FROM reg_periksa " +
                "WHERE no_rawat=?");

        ps.setString(1,noRawat);

        rs = ps.executeQuery();

        if(rs.next()){

            this.noRM =
                    rs.getString("no_rkm_medis");

            //========================================
            // LOAD DATA
            //========================================

loadIdentitas(noRM);
//loadStatusPersetujuanUmum();
lblStatusPRB.setText("Belum ada");

lblHbA1c.setText("-");
lblTiroid.setText("-");

loadStatusPersetujuanUmum();
loadPemeriksaanLabTerakhir("J000053", lblHbA1c);
loadPemeriksaanLabTerakhir("J000084", lblTiroid);
loadStatistik();

loadDiagnosa();
loadRiwayatRanap();
loadRiwayatRalan();
loadRiwayatOperasi();

loadRiwayat();

loadAlert();
// Tambahkan ini
loadResepTerakhir();
loadLabTerakhir();
tampilInfoLain();


            //========================================

            setLocationRelativeTo(getParent());

            setVisible(true);

        }

    }catch(Exception e){

        System.out.println(
                "DlgInfoPasien : "
                + e.getMessage());

    }finally{

        try{

            if(rs!=null)
                rs.close();

            if(ps!=null)
                ps.close();

        }catch(Exception ex){

        }

    }



tampilInfoLain();
    }
    
    //==========================================================
// HEADER IDENTITAS PASIEN
//==========================================================

private JPanel createHeader() {

    JPanel panelHeader = new JPanel(new GridBagLayout());

    panelHeader.setBorder(
            BorderFactory.createTitledBorder("Identitas Pasien"));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(3,5,3,5);
    gbc.anchor = GridBagConstraints.WEST;
    gbc.fill = GridBagConstraints.HORIZONTAL;

    //------------------------------------------------------
    // Inisialisasi Label
    //------------------------------------------------------

    lblRM       = new JLabel("-");
    lblNama     = new JLabel("-");
    lblJK       = new JLabel("-");
    lblUmur     = new JLabel("-");
    lblGolDarah = new JLabel("-");
    lblPenjamin = new JLabel("-");
    lblAlamat   = new JLabel("-");

    lblRM.setFont(FONT_NORMAL);
    lblNama.setFont(FONT_BOLD);
    lblJK.setFont(FONT_NORMAL);
    lblUmur.setFont(FONT_NORMAL);
    lblGolDarah.setFont(FONT_BOLD);
    lblPenjamin.setFont(FONT_BOLD);
    lblAlamat.setFont(FONT_NORMAL);

    //------------------------------------------------------
    // Lebar kolom
    //------------------------------------------------------

    gbc.weightx = 0;
    gbc.gridx = 0;
    gbc.gridy = 0;

    //------------------------------------------------------
    // No RM
    //------------------------------------------------------

    panelHeader.add(new JLabel("No. RM"), gbc);

    gbc.gridx = 1;
    panelHeader.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panelHeader.add(lblRM, gbc);

    //------------------------------------------------------
    // Nama
    //------------------------------------------------------

    gbc.gridy++;
    gbc.weightx = 0;

    gbc.gridx = 0;
    panelHeader.add(new JLabel("Nama"), gbc);

    gbc.gridx = 1;
    panelHeader.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panelHeader.add(lblNama, gbc);

    //------------------------------------------------------
    // Umur
    //------------------------------------------------------

    gbc.gridy++;
    gbc.weightx = 0;

    gbc.gridx = 0;
    panelHeader.add(new JLabel("Umur"), gbc);

    gbc.gridx = 1;
    panelHeader.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panelHeader.add(lblUmur, gbc);

    //------------------------------------------------------
    // Alamat
    //------------------------------------------------------

    gbc.gridy++;
    gbc.weightx = 0;

    gbc.gridx = 0;
    panelHeader.add(new JLabel("Alamat"), gbc);

    gbc.gridx = 1;
    panelHeader.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panelHeader.add(lblAlamat, gbc);

    //------------------------------------------------------
    // Penjamin
    //------------------------------------------------------

    gbc.gridy++;
    gbc.weightx = 0;

    gbc.gridx = 0;
    panelHeader.add(new JLabel("Penjamin"), gbc);

    gbc.gridx = 1;
    panelHeader.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panelHeader.add(lblPenjamin, gbc);

    //------------------------------------------------------
    // Jenis Kelamin
    //------------------------------------------------------

    gbc.gridy++;
    gbc.weightx = 0;

    gbc.gridx = 0;
    panelHeader.add(new JLabel("JK"), gbc);

    gbc.gridx = 1;
    panelHeader.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panelHeader.add(lblJK, gbc);

    //------------------------------------------------------
    // Golongan Darah
    //------------------------------------------------------

    gbc.gridy++;
    gbc.weightx = 0;

    gbc.gridx = 0;
    panelHeader.add(new JLabel("Gol. Darah"), gbc);

    gbc.gridx = 1;
    panelHeader.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panelHeader.add(lblGolDarah, gbc);

    panelHeader.setPreferredSize(new Dimension(0,210));
    
    return panelHeader;
}
//==========================================================
// PANEL RINGKASAN
//==========================================================

private JPanel createStatistikPanel(){

    JPanel panelStatistik =
            new JPanel(new GridLayout(1,3));

    panelStatistik.setBorder(
            BorderFactory.createTitledBorder(
                    "Statistik Kunjungan"));

    lblTotalRalan =
            new JLabel(
                    "Rawat Jalan : 0",
                    SwingConstants.CENTER);

    lblTotalRanap =
            new JLabel(
                    "Rawat Inap : 0",
                    SwingConstants.CENTER);

    lblTotalKunjungan =
            new JLabel(
                    "Total : 0",
                    SwingConstants.CENTER);

    lblTotalRalan.setFont(FONT_BOLD);
    lblTotalRanap.setFont(FONT_BOLD);
    lblTotalKunjungan.setFont(FONT_BOLD);

    panelStatistik.add(lblTotalRalan);
    panelStatistik.add(lblTotalRanap);
    panelStatistik.add(lblTotalKunjungan);

    return panelStatistik;
}
//==========================================================
// PANEL INFORMASI PENTING PASIEN
//==========================================================

private JScrollPane createAlertPanel(){

    panelAlert = new JPanel();
    panelAlert.setLayout(new BoxLayout(panelAlert, BoxLayout.Y_AXIS));
    panelAlert.setBackground(Color.WHITE);

    panelAlert.setBorder(
        BorderFactory.createTitledBorder("Riwayat Pasien Terbaru"));

    //lblDiagnosa = new JLabel();
   // lblRanap = new JLabel();
txtDiagnosa = createAlertTextArea();
txtRanap    = createAlertTextArea();
txtRalan    = createAlertTextArea();
txtOperasi  = createAlertTextArea();

panelAlert.add(createAlertCard("Diagnosa Terakhir", txtDiagnosa));
panelAlert.add(Box.createVerticalStrut(8));

panelAlert.add(createAlertCard("Rawat Inap Terakhir", txtRanap));
panelAlert.add(Box.createVerticalStrut(8));

panelAlert.add(createAlertCard("Rawat Jalan Terakhir", txtRalan));
panelAlert.add(createAlertCard("Riwayat Operasi Terakhir", txtOperasi));

    //panelAlert.add(createAlertCard(lblPenjaminInfo));
    //panelAlert.add(Box.createVerticalStrut(8));

    //panelAlert.add(createAlertCard(lblGolDarahInfo));

    JScrollPane scroll = new JScrollPane(panelAlert);

    scroll.setBorder(null);

    scroll.setPreferredSize(new Dimension(100,300));

    scroll.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

    scroll.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

    return scroll;
}
//==========================================================
// CARD ALERT
//==========================================================

private JTextArea createAlertTextArea(){

    JTextArea txt = new JTextArea();

    txt.setEditable(false);
    txt.setLineWrap(true);
    txt.setWrapStyleWord(true);
    txt.setOpaque(false);
    txt.setFont(FONT_NORMAL);

    return txt;

}

private JPanel createAlertCard(String title, JTextArea area){

    JPanel card = new JPanel(new BorderLayout());

    card.setBorder(
            BorderFactory.createTitledBorder(title));

    JScrollPane scroll =
            new JScrollPane(area);

    scroll.setBorder(null);

    scroll.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

    scroll.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

    scroll.setPreferredSize(
            new Dimension(100,70));

    card.add(scroll, BorderLayout.CENTER);

    return card;
}
//==========================================================
// PANEL RIWAYAT KUNJUNGAN
//==========================================================

private JScrollPane createRiwayatPanel() {

    //------------------------------------------------------
    // MODEL TABEL
    //------------------------------------------------------

    tabMode = new DefaultTableModel(
        new Object[]{
            "Tanggal",
            "No.Rawat",
            "Unit",
            "Dokter",
            "Diagnosa",
            "Status",
            "Pembayaran",
            "Tgl Pulang"
        }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    //------------------------------------------------------
    // TABEL
    //------------------------------------------------------

    tbRiwayat = new JTable(tabMode);

    tbRiwayat.setRowHeight(24);
    tbRiwayat.setFont(FONT_NORMAL);
    tbRiwayat.setFillsViewportHeight(true);

    tbRiwayat.getTableHeader().setFont(FONT_BOLD);
    tbRiwayat.getTableHeader().setReorderingAllowed(false);
    tbRiwayat.getTableHeader().setResizingAllowed(true);

    // Agar kolom memenuhi lebar tabel
    tbRiwayat.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

    //------------------------------------------------------
    // LEBAR KOLOM
    //------------------------------------------------------

    tbRiwayat.getColumnModel().getColumn(0).setPreferredWidth(90);   // Tanggal
    tbRiwayat.getColumnModel().getColumn(1).setPreferredWidth(120);  // No.Rawat
    tbRiwayat.getColumnModel().getColumn(2).setPreferredWidth(170);  // Unit
    tbRiwayat.getColumnModel().getColumn(3).setPreferredWidth(220);  // Dokter
    tbRiwayat.getColumnModel().getColumn(4).setPreferredWidth(250);  // Diagnosa
    tbRiwayat.getColumnModel().getColumn(5).setPreferredWidth(80);   // Status
    tbRiwayat.getColumnModel().getColumn(6).setPreferredWidth(120);  // Pembayaran
    tbRiwayat.getColumnModel().getColumn(7).setPreferredWidth(100);  // Tgl Pulang

    //------------------------------------------------------
    // SCROLL
    //------------------------------------------------------

    JScrollPane scroll = new JScrollPane(tbRiwayat);

    scroll.setBorder(
        BorderFactory.createTitledBorder("10 Riwayat Kunjungan Terakhir"));

    scroll.setPreferredSize(new Dimension(100,220));

    return scroll;
}
//==========================================================
// PANEL BUTTON
//==========================================================

private JPanel createButtonPanel(){

    JPanel panelButton =
            new JPanel(new FlowLayout(
                    FlowLayout.RIGHT,
                    8,
                    5));

    //------------------------------------------------------
    // BUTTON REFRESH
    //------------------------------------------------------

    btnRefresh = new JButton("Refresh");

    btnRefresh.setPreferredSize(
            new Dimension(100,30));

    //------------------------------------------------------
    // BUTTON TUTUP
    //------------------------------------------------------

    btnTutup = new JButton("Tutup");

    btnTutup.setPreferredSize(
            new Dimension(100,30));

    //------------------------------------------------------
    // EVENT REFRESH
    //------------------------------------------------------

    btnRefresh.addActionListener(e->{

    if(!noRM.equals("")){

        refreshData();

        }

    });

    //------------------------------------------------------
    // EVENT TUTUP
    //------------------------------------------------------

    btnTutup.addActionListener(e->dispose());

    //------------------------------------------------------

    panelButton.add(btnRefresh);

    panelButton.add(btnTutup);

    return panelButton;

}
//==========================================================
// SHORTCUT KEYBOARD
//==========================================================

private void initShortcut(){

    getRootPane().registerKeyboardAction(

            e->dispose(),

            javax.swing.KeyStroke.getKeyStroke(
                    java.awt.event.KeyEvent.VK_ESCAPE,
                    0),

            javax.swing.JComponent.
                    WHEN_IN_FOCUSED_WINDOW

    );

    getRootPane().registerKeyboardAction(

            e->{

                if(!noRawat.equals("")){

                    tampil(noRawat);

                }

            },

            javax.swing.KeyStroke.getKeyStroke(
                    java.awt.event.KeyEvent.VK_F5,
                    0),

            javax.swing.JComponent.
                    WHEN_IN_FOCUSED_WINDOW

    );

}
private void refreshData(){

    loadIdentitas(this.noRM);

    //loadKunjunganTerakhir();

    loadStatistik();

    loadDiagnosa();

    loadRiwayatRanap();

    loadAlert();

    loadRiwayat();

}
private JPanel createCenterPanel(){

    JPanel panel = new JPanel();
    panel.setLayout(new BorderLayout(8,8));

    //--------------------------------------------------
    // Atas
    //--------------------------------------------------

    panel.add(createTopPanel(), BorderLayout.NORTH);

    //--------------------------------------------------
    // Tengah
    //--------------------------------------------------

    JPanel isi = new JPanel();
    isi.setLayout(new BoxLayout(isi, BoxLayout.Y_AXIS));

    isi.add(createInfoLainPanel());
    isi.add(Box.createVerticalStrut(8));

    isi.add(createStatistikPanel());
    isi.add(Box.createVerticalStrut(8));

    isi.add(createRiwayatPanel());

    panel.add(isi, BorderLayout.CENTER);

    return panel;
}
private JPanel createSummaryPanel() {



    JPanel panel = new JPanel(new BorderLayout(5,5));

    // ==========================
    // PANEL KUNJUNGAN TERAKHIR
    // ==========================

    //JPanel panelKunjungan = new JPanel(new GridLayout(2,2,5,5));
    //panelKunjungan.setBorder(
     //       BorderFactory.createTitledBorder("Kunjungan Terakhir"));

    //lblTanggal = new JLabel("-");
    //lblPoli     = new JLabel("-");
    //lblDokter   = new JLabel("-");
    //lblStatus   = new JLabel("-");

    //panelKunjungan.add(lblTanggal);
    //panelKunjungan.add(lblPoli);
    //panelKunjungan.add(lblDokter);
    //panelKunjungan.add(lblStatus);

    // ==========================
    // PANEL STATISTIK
    // ==========================

    JPanel panelStatistik = new JPanel(new GridLayout(1,3,5,5));
    panelStatistik.setBorder(
            BorderFactory.createTitledBorder("Statistik Kunjungan"));

    lblTotalRalan = new JLabel("Rawat Jalan : 0", SwingConstants.CENTER);
    lblTotalRanap = new JLabel("Rawat Inap : 0", SwingConstants.CENTER);
    lblTotalKunjungan = new JLabel("Total : 0", SwingConstants.CENTER);

    panelStatistik.add(lblTotalRalan);
    panelStatistik.add(lblTotalRanap);
    panelStatistik.add(lblTotalKunjungan);

   // panel.add(panelKunjungan, BorderLayout.CENTER);
    panel.add(panelStatistik, BorderLayout.SOUTH);

    return panel;

}
private JTextArea txtInfoLain;

private JPanel createInfoLainPanel(){

    JPanel panel = new JPanel(new BorderLayout());

    panel.setBorder(
        BorderFactory.createTitledBorder(
            "Informasi Penting Lainnya"));

    panel.setPreferredSize(new Dimension(100,220));

    txtInfoLain = new JTextArea();

    txtInfoLain.setEditable(false);
    txtInfoLain.setLineWrap(true);
    txtInfoLain.setWrapStyleWord(true);
    txtInfoLain.setFont(new Font("Tahoma",Font.PLAIN,12));

    JScrollPane scroll =
            new JScrollPane(txtInfoLain);

    panel.add(scroll,BorderLayout.CENTER);

    return panel;
}
private void tampilInfoLain(){

    StringBuilder html = new StringBuilder();

    html.append("--------------------------------------\n");
    html.append("RESEP TERAKHIR\n");

    if(resepTanggal.equals("-")){
        html.append("Belum ada resep");
    }else{
        html.append(resepTanggal).append("\n");
        html.append(resepTerakhir);
    }

    html.append("\n--------------------------------------\n");
    html.append("LAB TERAKHIR\n");

    if(labTanggal.equals("-")){
        html.append("Belum ada pemeriksaan laboratorium");
    }else{
        html.append(labTanggal).append("\n");
        html.append(labTerakhir);
    }

    
    
    txtInfoLain.setText(html.toString());
    
   // panel.setPreferredSize(new Dimension(0,170));
}


private JPanel createTopPanel(){

    JPanel top = new JPanel(new GridLayout(1,2,8,0));

    JPanel kiri = new JPanel(new GridLayout(2,1,5,5));

    kiri.add(createHeader());
    kiri.add(createAdministrasiPanel());

    top.add(kiri);
    top.add(createAlertPanel());

    return top;
}
private void loadRiwayatRalan(){

    ralanTanggal = "-";
    ralanPoli = "-";
    ralanDokter = "-";
    ralanStatusKontrol = "-";

    String kdPoli = "";

    
String sql =
    "SELECT " +
    "rp.tgl_registrasi," +
    "rp.kd_poli," +
    "rp.kd_dokter," +
    "pl.nm_poli," +
    "d.nm_dokter " +
    "FROM reg_periksa rp " +
    "INNER JOIN poliklinik pl " +
    "ON rp.kd_poli=pl.kd_poli " +
    "INNER JOIN dokter d " +
    "ON rp.kd_dokter=d.kd_dokter " +
    "WHERE rp.no_rkm_medis=? " +
    "AND rp.status_lanjut='Ralan' " +
    "AND rp.tgl_registrasi < CURDATE() " +
    "ORDER BY rp.tgl_registrasi DESC,rp.jam_reg DESC " +
    "LIMIT 1";

    try{

        ps = koneksi.prepareStatement(sql);
        ps.setString(1, noRM);

        rs = ps.executeQuery();

        if(rs.next()){

            ralanTanggal = rs.getString("tgl_registrasi");
            ralanPoli = rs.getString("nm_poli");
            ralanDokter = rs.getString("nm_dokter");
ralanKdDokter = rs.getString("kd_dokter");
            kdPoli = rs.getString("kd_poli");

        }

        if(rs!=null) rs.close();
        if(ps!=null) ps.close();

        //---------------------------------------------
        // Cari Status Kontrol
        //---------------------------------------------

        sql =
            "SELECT status_kontrol " +
            "FROM skdp_bpjs " +
            "WHERE no_rkm_medis=? " +
            "AND kd_dokter=? " +
            "AND tanggal_datang<=? " +
            "ORDER BY tanggal_datang DESC " +
            "LIMIT 1";

        ps = koneksi.prepareStatement(sql);
        ps.setString(1, noRM);
        ps.setString(2, ralanKdDokter);
ps.setString(3, ralanTanggal);

        rs = ps.executeQuery();

        if(rs.next()){

            ralanStatusKontrol =
                    rs.getString("status_kontrol");

        }else{

            if("IGDK".equals(kdPoli)){

                ralanStatusKontrol = "Emergency";

            }else{

                ralanStatusKontrol = "Rawat Jalan";

            }

        }

    }catch(Exception e){

        System.out.println("loadRiwayatRalan : " + e.getMessage());

    }finally{

        try{

            if(rs!=null) rs.close();
            if(ps!=null) ps.close();

        }catch(Exception ex){}

    }

}
private void loadRiwayatRanap(){

    ranapHari = -1;
    ranapMasuk = "-";
    ranapTanggal = "-";
    ranapRuangan = "-";
    ranapCaraPulang = "-";
    ranapLama = "-";

    try{

        /* ===========================================================
           1. CEK APAKAH PASIEN MASIH DIRAWAT
        =========================================================== */

        String sql =
            "SELECT " +
            "ki.tgl_masuk," +
            "ki.lama," +
            "bg.nm_bangsal " +
            "FROM kamar_inap ki " +
            "INNER JOIN kamar km ON ki.kd_kamar=km.kd_kamar " +
            "INNER JOIN bangsal bg ON km.kd_bangsal=bg.kd_bangsal " +
            "INNER JOIN reg_periksa rp ON ki.no_rawat=rp.no_rawat " +
            "WHERE rp.no_rkm_medis=? " +
            "AND ki.tgl_keluar='0000-00-00'" +
            "OR ki.tgl_keluar IS NULL " +    
            "LIMIT 1";

        ps = koneksi.prepareStatement(sql);
        ps.setString(1, noRM);

        rs = ps.executeQuery();

        if(rs.next()){

            ranapMasuk = rs.getString("tgl_masuk");
            ranapTanggal = "Masih Dirawat";
            ranapRuangan = rs.getString("nm_bangsal");
            ranapCaraPulang = "-";
            ranapLama = rs.getString("lama");

            java.sql.Date masuk = rs.getDate("tgl_masuk");

            if(masuk != null){
                ranapHari = (int)ChronoUnit.DAYS.between(
                        masuk.toLocalDate(),
                        LocalDate.now());
            }

            return;
        }

        rs.close();
        ps.close();

        /* ===========================================================
           2. JIKA TIDAK SEDANG DIRAWAT,
              AMBIL RIWAYAT RAWAT INAP TERAKHIR
        =========================================================== */

        sql =
            "SELECT " +
            "ki.tgl_masuk," +
            "ki.tgl_keluar," +
            "ki.lama," +
            "ki.stts_pulang," +
            "bg.nm_bangsal " +
            "FROM kamar_inap ki " +
            "INNER JOIN kamar km ON ki.kd_kamar=km.kd_kamar " +
            "INNER JOIN bangsal bg ON km.kd_bangsal=bg.kd_bangsal " +
            "INNER JOIN reg_periksa rp ON ki.no_rawat=rp.no_rawat " +
            "WHERE rp.no_rkm_medis=? " +
            "AND ki.tgl_keluar<>'0000-00-00' " +
            "AND ki.tgl_keluar is not null " +     
            "ORDER BY ki.tgl_keluar DESC " +
            "LIMIT 1";

        ps = koneksi.prepareStatement(sql);
        ps.setString(1, noRM);

        rs = ps.executeQuery();

        if(rs.next()){

            ranapMasuk = rs.getString("tgl_masuk");
            ranapTanggal = rs.getString("tgl_keluar");
            ranapRuangan = rs.getString("nm_bangsal");
            ranapCaraPulang = rs.getString("stts_pulang");
            ranapLama = rs.getString("lama");

            java.sql.Date keluar = rs.getDate("tgl_keluar");

            if(keluar != null){
                ranapHari = (int)ChronoUnit.DAYS.between(
                        keluar.toLocalDate(),
                        LocalDate.now());
            }
        }

    }catch(Exception e){

        System.out.println("loadRiwayatRanap : " + e.getMessage());

    }finally{

        try{
            if(rs!=null) rs.close();
            if(ps!=null) ps.close();
        }catch(Exception ex){}

    }

}
private void loadInformasiLain(){

    //loadPRB();
    //loadGC();
    //loadHbA1c();

    loadResepTerakhir();
    loadLabTerakhir();
    tampilInfoLain();
}
private void loadResepTerakhir(){

    resepTanggal="-";
    resepTerakhir="-";

    StringBuilder html=new StringBuilder();

    try{

        ps=koneksi.prepareStatement(
            "SELECT dpo.tgl_perawatan,db.nama_brng,dpo.jml " +
            "FROM detail_pemberian_obat dpo " +
            "INNER JOIN reg_periksa rp ON dpo.no_rawat=rp.no_rawat " +
            "INNER JOIN databarang db ON dpo.kode_brng=db.kode_brng " +
            "WHERE rp.no_rkm_medis=? " +
            "AND dpo.tgl_perawatan=(" +
                "SELECT MAX(dpo2.tgl_perawatan) " +
                "FROM detail_pemberian_obat dpo2 " +
                "INNER JOIN reg_periksa rp2 " +
                "ON dpo2.no_rawat=rp2.no_rawat " +
                "WHERE rp2.no_rkm_medis=?" +
            ") " +
            "ORDER BY db.nama_brng"
        );

        ps.setString(1,noRM);
        ps.setString(2,noRM);

        rs=ps.executeQuery();

        while(rs.next()){

            resepTanggal=rs.getString("tgl_perawatan");

            html.append("• ")
                .append(rs.getString("nama_brng"))
                .append(" (")
                .append(rs.getDouble("jml"))
                .append(")\n");
        }

        if(html.length()>0){
            resepTerakhir=html.toString();
        }

    }catch(Exception e){

        System.out.println("loadResepTerakhir : "+e.getMessage());

    }finally{

        try{
            if(rs!=null) rs.close();
            if(ps!=null) ps.close();
        }catch(Exception ex){}
    }
}
private void loadLabTerakhir(){

    labTanggal="-";
    labTerakhir="-";

    StringBuilder html=new StringBuilder();

    try{

        ps=koneksi.prepareStatement(

            "SELECT DISTINCT " +
            "dpl.tgl_periksa," +
            "jpl.nm_perawatan " +
            "FROM detail_periksa_lab dpl " +
            "INNER JOIN reg_periksa rp " +
            "ON dpl.no_rawat=rp.no_rawat " +
            "INNER JOIN jns_perawatan_lab jpl " +
            "ON dpl.kd_jenis_prw=jpl.kd_jenis_prw " +
            "WHERE rp.no_rkm_medis=? " +
            "AND dpl.tgl_periksa=(" +
                "SELECT MAX(dpl2.tgl_periksa) " +
                "FROM detail_periksa_lab dpl2 " +
                "INNER JOIN reg_periksa rp2 " +
                "ON dpl2.no_rawat=rp2.no_rawat " +
                "WHERE rp2.no_rkm_medis=?" +
            ") " +
            "ORDER BY jpl.nm_perawatan"

        );

        ps.setString(1,noRM);
        ps.setString(2,noRM);

        rs=ps.executeQuery();

        while(rs.next()){

            labTanggal=rs.getString("tgl_periksa");

            html.append("• ")
                .append(rs.getString("nm_perawatan"))
                .append("\n");
        }

        if(html.length()>0){
            labTerakhir=html.toString();
        }

    }catch(Exception e){

        System.out.println("loadLabTerakhir : "+e.getMessage());

    }finally{

        try{
            if(rs!=null) rs.close();
            if(ps!=null) ps.close();
        }catch(Exception ex){}
    }
}
private JPanel createAdministrasiPanel() {

    JPanel panel = new JPanel(new GridBagLayout());

    panel.setBorder(
            BorderFactory.createTitledBorder("Status Administrasi"));

    GridBagConstraints gbc = new GridBagConstraints();

    gbc.insets = new Insets(3,5,3,5);
    gbc.anchor = GridBagConstraints.WEST;
    gbc.fill = GridBagConstraints.HORIZONTAL;

    //------------------------------------------------------
    // Inisialisasi Label
    //------------------------------------------------------

    lblStatusPRB   = new JLabel("-");
    lblPersetujuan = new JLabel("-");
    lblHbA1c       = new JLabel("-");
    lblTiroid      = new JLabel("-");

    lblStatusPRB.setFont(FONT_BOLD);
    lblPersetujuan.setFont(FONT_NORMAL);
    lblHbA1c.setFont(FONT_NORMAL);
    lblTiroid.setFont(FONT_NORMAL);

    //------------------------------------------------------
    // Status PRB
    //------------------------------------------------------

    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.weightx = 0;

    panel.add(new JLabel("Status PRB"), gbc);

    gbc.gridx = 1;
    panel.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panel.add(lblStatusPRB, gbc);

    //------------------------------------------------------
    // Persetujuan Umum
    //------------------------------------------------------

    gbc.gridx = 0;
    gbc.gridy++;
    gbc.weightx = 0;

    panel.add(new JLabel("Persetujuan"), gbc);

    gbc.gridx = 1;
    panel.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panel.add(lblPersetujuan, gbc);

    //------------------------------------------------------
    // HbA1c
    //------------------------------------------------------

    gbc.gridx = 0;
    gbc.gridy++;
    gbc.weightx = 0;

    panel.add(new JLabel("HbA1c"), gbc);

    gbc.gridx = 1;
    panel.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panel.add(lblHbA1c, gbc);

    //------------------------------------------------------
    // Tiroid
    //------------------------------------------------------

    gbc.gridx = 0;
    gbc.gridy++;
    gbc.weightx = 0;

    panel.add(new JLabel("Tiroid"), gbc);

    gbc.gridx = 1;
    panel.add(new JLabel(":"), gbc);

    gbc.gridx = 2;
    gbc.weightx = 1;
    panel.add(lblTiroid, gbc);

    panel.setPreferredSize(new Dimension(0,170));
    
    return panel;
    

}
private void loadStatusPersetujuanUmum() {

    lblPersetujuan.setText("Belum pernah dibuat");

    try {

        ps = koneksi.prepareStatement(
            "SELECT MAX(spu.tanggal) AS tgl_terakhir " +
            "FROM surat_persetujuan_umum spu " +
            "INNER JOIN reg_periksa rp ON spu.no_rawat = rp.no_rawat " +
            "WHERE rp.no_rkm_medis=?");

        ps.setString(1, noRM);

        rs = ps.executeQuery();

        if (rs.next()) {

            java.sql.Date tgl = rs.getDate("tgl_terakhir");

            if (tgl != null) {

                String tanggal = new SimpleDateFormat("dd-MM-yyyy").format(tgl);

                LocalDate terakhir = tgl.toLocalDate();
                LocalDate batas = terakhir.plusMonths(3);

                if (LocalDate.now().isAfter(batas)) {

                    lblPersetujuan.setText(
                        "Kadaluarsa (" + tanggal + ")"
                    );

                } else {

                    lblPersetujuan.setText(
                        "Masih Berlaku (" + tanggal + ")"
                    );

                }

            } else {

                lblPersetujuan.setText("Belum pernah dibuat");

            }

        } else {

            lblPersetujuan.setText("Belum pernah dibuat");

        }

    } catch (Exception e) {

        System.out.println("Persetujuan Umum : " + e);

    } finally {

        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        } catch (Exception ex) {
        }

    }
}
private void loadPemeriksaanLabTerakhir(String kdJenisPrw, JLabel label) {

    label.setText("Belum pernah");

    try {

        ps = koneksi.prepareStatement(
            "SELECT MAX(dpl.tgl_periksa) AS tgl_terakhir " +
            "FROM detail_periksa_lab dpl " +
            "INNER JOIN reg_periksa rp ON dpl.no_rawat = rp.no_rawat " +
            "WHERE rp.no_rkm_medis=? " +
            "AND dpl.kd_jenis_prw=?");

        ps.setString(1, noRM);
        ps.setString(2, kdJenisPrw);

        rs = ps.executeQuery();

        if (rs.next()) {

            java.sql.Date tgl = rs.getDate("tgl_terakhir");

            if (tgl != null) {

                String tanggal = new SimpleDateFormat("dd-MM-yyyy").format(tgl);

                LocalDate terakhir = tgl.toLocalDate();
                LocalDate bolehPeriksa = terakhir.plusMonths(3);
                LocalDate hariIni = LocalDate.now();

                if (hariIni.isBefore(bolehPeriksa)) {

                    long sisaHari = ChronoUnit.DAYS.between(hariIni, bolehPeriksa);

                    label.setText(
                        tanggal + " (Belum boleh, " + sisaHari + " hari lagi)"
                    );

                } else {

                    label.setText(
                        tanggal + " (Sudah boleh)"
                    );

                }

            }

        }

    } catch (Exception e) {

        System.out.println("Pemeriksaan Lab Terakhir : " + e);

    } finally {

        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        } catch (Exception ex) {
        }

    }

}
private void loadRiwayatOperasi(){

    operasiTanggal = "-";
    operasiJenis = "-";
    operasiOperator = "-";

    String sql =
        "SELECT " +
        "o.tgl_operasi, " +
        "po.nm_perawatan, " +
        "d.nm_dokter " +
        "FROM operasi o " +
        "INNER JOIN laporan_operasi lo ON lo.no_rawat=o.no_rawat " +
        "INNER JOIN reg_periksa rp ON rp.no_rawat=o.no_rawat " +
        "LEFT JOIN paket_operasi po ON po.kode_paket=o.kode_paket " +
        "LEFT JOIN dokter d ON d.kd_dokter=o.operator1 " +
        "WHERE rp.no_rkm_medis=? " +
        "ORDER BY o.tgl_operasi DESC " +
        "LIMIT 1";

    try{

        ps = koneksi.prepareStatement(sql);
        ps.setString(1,noRM);

        rs = ps.executeQuery();

        if(rs.next()){

            operasiTanggal = rs.getString("tgl_operasi");

            operasiJenis = rs.getString("nm_perawatan");
            if(operasiJenis==null || operasiJenis.trim().equals("")){
                operasiJenis="-";
            }

            operasiOperator = rs.getString("nm_dokter");
            if(operasiOperator==null || operasiOperator.trim().equals("")){
                operasiOperator="-";
            }

        }

    }catch(Exception e){

        System.out.println("loadRiwayatOperasi : "+e.getMessage());

    }finally{

        try{

            if(rs!=null) rs.close();
            if(ps!=null) ps.close();

        }catch(Exception ex){}

    }

}
}