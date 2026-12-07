package surat;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.JCheckBox;
import java.awt.FlowLayout;

import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariDokter2;
import laporan.DlgCariPenyakit;
import simrskhanza.DlgCariPoli;
import simrskhanza.DlgCariPoli2;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author dosen
 */
public class SuratKontrol extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private int i=0,kuota=0;
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private DlgCariDokter2 dokter2=new DlgCariDokter2(null,false);
    private DlgCariPoli poli=new DlgCariPoli(null,false);
    private DlgCariPoli2 poli2=new DlgCariPoli2(null,false);
    private String URUTNOREG="",status="",kdpoli="",nmpoli="",noantri="",aktifjadwal="";
    private DlgCariPenyakit penyakit=new DlgCariPenyakit(null,false);
    private String finger="";
    private boolean catatanRegistrasiSudahDisimpan = false;
    private String isiCatatanRegistrasi = "";
 
    

    /** Creates new form DlgPemberianInfus
     * @param parent
     * @param modal */
    public SuratKontrol(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode=new DefaultTableModel(null,new Object[]{
                "Tahun","No.RM","Nama Pasien","Diagnosa","Terapi","Alasan 1","Alasan 2",
                "Rencana Tindak Lanjut 1","Rencana Tindak Lanjut 2","Periksa Kembali",
                "Tanggal Surat","No.Surat","No.Reg","Kode Dokter","Nama Dokter",
                "Kode Poli","Nama Poli","Status","Status Kontrol"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

for (i = 0; i < 19; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(150);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(150);
            }else if(i==9){
                column.setPreferredWidth(115);
            }else if(i==10){
                column.setPreferredWidth(115);
            }else if(i==11){
                column.setPreferredWidth(52);
            }else if(i==12){
                column.setPreferredWidth(45);
            }else if(i==13){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==14){
                column.setPreferredWidth(150);
            }else if(i==15){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==16){
                column.setPreferredWidth(150);
            }else if(i==17){
                column.setPreferredWidth(90);
            }else if(i==18){
                column.setPreferredWidth(90);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());


        TNoRM.setDocument(new batasInput((byte)15).getKata(TNoRM));
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        Diagnosa.setDocument(new batasInput((int)50).getKata(Diagnosa));
        Terapi.setDocument(new batasInput((int)200).getKata(Terapi));
        Alasan1.setDocument(new batasInput((int)50).getKata(Alasan1));
        Alasan2.setDocument(new batasInput((int)50).getKata(Alasan2));
        Rtl1.setDocument(new batasInput((int)50).getKata(Rtl1));
        Rtl2.setDocument(new batasInput((int)50).getKata(Rtl2));
        NoReg.setDocument(new batasInput((byte)6).getKata(NoReg));
        KdDokter.setDocument(new batasInput((byte)20).getKata(KdDokter));
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
            });
        } 
        
        ChkInput.setSelected(false);
        isForm();
        
        penyakit.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if( penyakit.getTable().getSelectedRow()!= -1){ 
                    if((penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),0).toString()+" - "+penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),1).toString()).length()<50){
                        Diagnosa.setText(penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),0).toString()+" - "+penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),1).toString());
                    }else{
                        Diagnosa.setText((penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),0).toString()+" - "+penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),1).toString()).substring(0,50));
                    }   
                }  
                Diagnosa.requestFocus();
            }
            @Override
            public void windowIconified(WindowEvent e) {}
            @Override
            public void windowDeiconified(WindowEvent e) {}
            @Override
            public void windowActivated(WindowEvent e) {}
            @Override
            public void windowDeactivated(WindowEvent e) {}
        });
        
        dokter.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {;}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){                    
                    KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    isNomer();
                }
            }
            @Override
            public void windowIconified(WindowEvent e) {}
            @Override
            public void windowDeiconified(WindowEvent e) {}
            @Override
            public void windowActivated(WindowEvent e) {}
            @Override
            public void windowDeactivated(WindowEvent e) {}
        });
        
        dokter2.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {;}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter2.getTable().getSelectedRow()!= -1){                    
                    KdDokter.setText(dokter2.getTable().getValueAt(dokter2.getTable().getSelectedRow(),0).toString());
                    NmDokter.setText(dokter2.getTable().getValueAt(dokter2.getTable().getSelectedRow(),1).toString());
                    if(aktifjadwal.equals("aktif")){
                        kuota=Integer.parseInt(dokter2.getTable().getValueAt(dokter2.getTable().getSelectedRow(),13).toString());
                    }
                    isNomer();                        
                }      
            }
            @Override
            public void windowIconified(WindowEvent e) {}
            @Override
            public void windowDeiconified(WindowEvent e) {}
            @Override
            public void windowActivated(WindowEvent e) {}
            @Override
            public void windowDeactivated(WindowEvent e) {}
        });
        
        poli.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(poli.getTable().getSelectedRow()!= -1){                    
                    KdPoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),0).toString());
                    NmPoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),1).toString());
                    isNomer();
                }   
            }
            @Override
            public void windowIconified(WindowEvent e) {}
            @Override
            public void windowDeiconified(WindowEvent e) {}
            @Override
            public void windowActivated(WindowEvent e) {}
            @Override
            public void windowDeactivated(WindowEvent e) {}
        });
        
        poli2.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(poli2.getTable().getSelectedRow()!= -1){                    
                    KdPoli.setText(poli2.getTable().getValueAt(poli2.getTable().getSelectedRow(),0).toString());
                    NmPoli.setText(poli2.getTable().getValueAt(poli2.getTable().getSelectedRow(),1).toString());
                    isNomer();
                }    
            }
            @Override
            public void windowIconified(WindowEvent e) {}
            @Override
            public void windowDeiconified(WindowEvent e) {}
            @Override
            public void windowActivated(WindowEvent e) {}
            @Override
            public void windowDeactivated(WindowEvent e) {}
        }); 
        
        try {
            aktifjadwal=koneksiDB.JADWALDOKTERDIREGISTRASI();
            URUTNOREG=koneksiDB.URUTNOREG();
        } catch (Exception ex) {
            aktifjadwal="";
            URUTNOREG="";
        }
        
        
        TanggalPeriksa.setDate(new Date());
    }
 
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnSurat = new javax.swing.JMenuItem();
        MnSuratGabungan = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        panelGlass10 = new widget.panelisi();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        panelCari = new widget.panelisi();
        R1 = new widget.RadioButton();
        R2 = new widget.RadioButton();
        DTPCari1 = new widget.Tanggal();
        jLabel22 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        R3 = new widget.RadioButton();
        DTPCari3 = new widget.Tanggal();
        jLabel25 = new widget.Label();
        DTPCari4 = new widget.Tanggal();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        FormInput = new widget.PanelBiasa();
        jLabel4 = new widget.Label();
        TNoRM = new widget.TextBox();
        jLabel9 = new widget.Label();
        NmDokter = new widget.TextBox();
        TPasien = new widget.TextBox();
        TanggalSurat = new widget.Tanggal();
        Status = new widget.ComboBox();
        jLabel10 = new widget.Label();
        KdDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel37 = new widget.Label();
        jLabel11 = new widget.Label();
        KdPoli = new widget.TextBox();
        NmPoli = new widget.TextBox();
        BtnPoli = new widget.Button();
        jLabel5 = new widget.Label();
        Alasan1 = new widget.TextBox();
        Alasan2 = new widget.TextBox();
        jLabel8 = new widget.Label();
        jLabel12 = new widget.Label();
        Rtl1 = new widget.TextBox();
        jLabel13 = new widget.Label();
        Rtl2 = new widget.TextBox();
        jLabel14 = new widget.Label();
        TanggalPeriksa = new widget.Tanggal();
        jLabel15 = new widget.Label();
        NoSurat = new widget.TextBox();
        Diagnosa = new widget.TextBox();
        jLabel16 = new widget.Label();
        jLabel17 = new widget.Label();
        Terapi = new widget.TextBox();
        NoReg = new widget.TextBox();
        jLabel18 = new widget.Label();
        btnDiagnosa = new widget.Button();
        StatusKontrol = new widget.ComboBox();
        jLabel38 = new widget.Label();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnSurat.setBackground(new java.awt.Color(255, 255, 254));
        MnSurat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnSurat.setForeground(new java.awt.Color(50, 50, 50));
        MnSurat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnSurat.setText("Surat Kontrol");
        MnSurat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnSurat.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnSurat.setName("MnSurat"); // NOI18N
        MnSurat.setPreferredSize(new java.awt.Dimension(180, 26));
        MnSurat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnSuratActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnSurat);

        MnSuratGabungan.setBackground(new java.awt.Color(255, 255, 254));
        MnSuratGabungan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnSuratGabungan.setForeground(new java.awt.Color(50, 50, 50));
        MnSuratGabungan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnSuratGabungan.setText("Surat Kontrol Gabungan (Jangan Dipakai Dulu blm selesai)");
        MnSuratGabungan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnSuratGabungan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnSuratGabungan.setName("MnSuratGabungan"); // NOI18N
        MnSuratGabungan.setPreferredSize(new java.awt.Dimension(300, 26));
        MnSuratGabungan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnSuratGabunganActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnSuratGabungan);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Surat Kontrol ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbObat.setAutoCreateRowSorter(true);
        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbObatKeyReleased(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 144));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnHapus);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint"); // NOI18N
        BtnPrint.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrintActionPerformed(evt);
            }
        });
        BtnPrint.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrintKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnPrint);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setText("Semua");
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllActionPerformed(evt);
            }
        });
        BtnAll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnAll);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setText("Keluar");
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        BtnKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluarKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnKeluar);

        jPanel3.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        panelGlass10.setName("panelGlass10"); // NOI18N
        panelGlass10.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass10.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(450, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass10.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('2');
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        BtnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariKeyPressed(evt);
            }
        });
        panelGlass10.add(BtnCari);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(65, 23));
        panelGlass10.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass10.add(LCount);

        jPanel3.add(panelGlass10, java.awt.BorderLayout.CENTER);

        panelCari.setName("panelCari"); // NOI18N
        panelCari.setPreferredSize(new java.awt.Dimension(44, 43));
        panelCari.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 2, 9));

        R1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.pink));
        buttonGroup1.add(R1);
        R1.setSelected(true);
        R1.setText("Menunggu");
        R1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        R1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        R1.setName("R1"); // NOI18N
        R1.setPreferredSize(new java.awt.Dimension(85, 23));
        panelCari.add(R1);

        R2.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.pink));
        buttonGroup1.add(R2);
        R2.setText("Tanggal :");
        R2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        R2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        R2.setName("R2"); // NOI18N
        R2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelCari.add(R2);

        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-08-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(100, 23));
        DTPCari1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                DTPCari1ItemStateChanged(evt);
            }
        });
        DTPCari1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPCari1KeyPressed(evt);
            }
        });
        panelCari.add(DTPCari1);

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("s.d");
        jLabel22.setName("jLabel22"); // NOI18N
        jLabel22.setPreferredSize(new java.awt.Dimension(25, 23));
        panelCari.add(jLabel22);

        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-08-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(100, 23));
        DTPCari2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPCari2KeyPressed(evt);
            }
        });
        panelCari.add(DTPCari2);

        R3.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.pink));
        buttonGroup1.add(R3);
        R3.setText("Selesai :");
        R3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        R3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        R3.setName("R3"); // NOI18N
        R3.setPreferredSize(new java.awt.Dimension(85, 23));
        panelCari.add(R3);

        DTPCari3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-08-2026" }));
        DTPCari3.setDisplayFormat("dd-MM-yyyy");
        DTPCari3.setName("DTPCari3"); // NOI18N
        DTPCari3.setOpaque(false);
        DTPCari3.setPreferredSize(new java.awt.Dimension(100, 23));
        DTPCari3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                DTPCari3ItemStateChanged(evt);
            }
        });
        DTPCari3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPCari3KeyPressed(evt);
            }
        });
        panelCari.add(DTPCari3);

        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("s.d");
        jLabel25.setName("jLabel25"); // NOI18N
        jLabel25.setPreferredSize(new java.awt.Dimension(25, 23));
        panelCari.add(jLabel25);

        DTPCari4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-08-2026" }));
        DTPCari4.setDisplayFormat("dd-MM-yyyy");
        DTPCari4.setName("DTPCari4"); // NOI18N
        DTPCari4.setOpaque(false);
        DTPCari4.setPreferredSize(new java.awt.Dimension(100, 23));
        DTPCari4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                DTPCari4ItemStateChanged(evt);
            }
        });
        DTPCari4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPCari4KeyPressed(evt);
            }
        });
        panelCari.add(DTPCari4);

        jPanel3.add(panelCari, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 216));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('M');
        ChkInput.setText(".: Input Data");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput"); // NOI18N
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(190, 107));
        FormInput.setLayout(null);

        jLabel4.setText("Pasien :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 10, 92, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(96, 10, 87, 23);

        jLabel9.setText("Dokter :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 130, 92, 23);

        NmDokter.setEditable(false);
        NmDokter.setHighlighter(null);
        NmDokter.setName("NmDokter"); // NOI18N
        FormInput.add(NmDokter);
        NmDokter.setBounds(185, 130, 160, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(185, 10, 190, 23);

        TanggalSurat.setForeground(new java.awt.Color(50, 70, 50));
        TanggalSurat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-08-2026 10:25:21" }));
        TanggalSurat.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TanggalSurat.setName("TanggalSurat"); // NOI18N
        TanggalSurat.setOpaque(false);
        TanggalSurat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalSuratKeyPressed(evt);
            }
        });
        FormInput.add(TanggalSurat);
        TanggalSurat.setBounds(474, 10, 130, 23);

        Status.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Menunggu", "Sudah Periksa", "Batal Periksa" }));
        Status.setName("Status"); // NOI18N
        Status.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                StatusKeyPressed(evt);
            }
        });
        FormInput.add(Status);
        Status.setBounds(650, 160, 90, 23);

        jLabel10.setText("Tanggal Surat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(375, 10, 95, 23);

        KdDokter.setEditable(false);
        KdDokter.setHighlighter(null);
        KdDokter.setName("KdDokter"); // NOI18N
        FormInput.add(KdDokter);
        KdDokter.setBounds(96, 130, 87, 23);

        BtnDokter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter.setMnemonic('X');
        BtnDokter.setToolTipText("Alt+X");
        BtnDokter.setName("BtnDokter"); // NOI18N
        BtnDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokterActionPerformed(evt);
            }
        });
        BtnDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDokterKeyPressed(evt);
            }
        });
        FormInput.add(BtnDokter);
        BtnDokter.setBounds(347, 130, 28, 23);

        jLabel37.setText("Status Antrian :");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(560, 160, 80, 23);

        jLabel11.setText("Unit/Poli :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(375, 130, 95, 23);

        KdPoli.setEditable(false);
        KdPoli.setHighlighter(null);
        KdPoli.setName("KdPoli"); // NOI18N
        FormInput.add(KdPoli);
        KdPoli.setBounds(474, 130, 70, 23);

        NmPoli.setEditable(false);
        NmPoli.setHighlighter(null);
        NmPoli.setName("NmPoli"); // NOI18N
        FormInput.add(NmPoli);
        NmPoli.setBounds(546, 130, 165, 23);

        BtnPoli.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPoli.setMnemonic('X');
        BtnPoli.setToolTipText("Alt+X");
        BtnPoli.setName("BtnPoli"); // NOI18N
        BtnPoli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPoliActionPerformed(evt);
            }
        });
        BtnPoli.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPoliKeyPressed(evt);
            }
        });
        FormInput.add(BtnPoli);
        BtnPoli.setBounds(712, 130, 28, 23);

        jLabel5.setText("Alasan 1 :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(0, 70, 92, 23);

        Alasan1.setHighlighter(null);
        Alasan1.setName("Alasan1"); // NOI18N
        Alasan1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Alasan1KeyPressed(evt);
            }
        });
        FormInput.add(Alasan1);
        Alasan1.setBounds(96, 70, 279, 23);

        Alasan2.setHighlighter(null);
        Alasan2.setName("Alasan2"); // NOI18N
        Alasan2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Alasan2KeyPressed(evt);
            }
        });
        FormInput.add(Alasan2);
        Alasan2.setBounds(474, 70, 266, 23);

        jLabel8.setText("Alasan 2 :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(375, 70, 95, 23);

        jLabel12.setText("Tindak Lanjut 1 :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(0, 100, 92, 23);

        Rtl1.setHighlighter(null);
        Rtl1.setName("Rtl1"); // NOI18N
        Rtl1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Rtl1KeyPressed(evt);
            }
        });
        FormInput.add(Rtl1);
        Rtl1.setBounds(96, 100, 279, 23);

        jLabel13.setText("Tindak Lanjut 2 :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(375, 100, 95, 23);

        Rtl2.setHighlighter(null);
        Rtl2.setName("Rtl2"); // NOI18N
        Rtl2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Rtl2KeyPressed(evt);
            }
        });
        FormInput.add(Rtl2);
        Rtl2.setBounds(474, 100, 266, 23);

        jLabel14.setText("Periksa Kembali :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(0, 160, 92, 23);

        TanggalPeriksa.setForeground(new java.awt.Color(50, 70, 50));
        TanggalPeriksa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-08-2026 10:25:21" }));
        TanggalPeriksa.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TanggalPeriksa.setName("TanggalPeriksa"); // NOI18N
        TanggalPeriksa.setOpaque(false);
        TanggalPeriksa.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                TanggalPeriksaItemStateChanged(evt);
            }
        });
        TanggalPeriksa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalPeriksaKeyPressed(evt);
            }
        });
        FormInput.add(TanggalPeriksa);
        TanggalPeriksa.setBounds(96, 160, 132, 23);

        jLabel15.setText("No.Surat :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(600, 10, 60, 23);

        NoSurat.setHighlighter(null);
        NoSurat.setName("NoSurat"); // NOI18N
        NoSurat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoSuratKeyPressed(evt);
            }
        });
        FormInput.add(NoSurat);
        NoSurat.setBounds(660, 10, 80, 23);

        Diagnosa.setHighlighter(null);
        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeyPressed(evt);
            }
        });
        FormInput.add(Diagnosa);
        Diagnosa.setBounds(96, 40, 249, 23);

        jLabel16.setText("Diagnosa :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 40, 92, 23);

        jLabel17.setText("Terapi :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(375, 40, 95, 23);

        Terapi.setHighlighter(null);
        Terapi.setName("Terapi"); // NOI18N
        Terapi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TerapiKeyPressed(evt);
            }
        });
        FormInput.add(Terapi);
        Terapi.setBounds(474, 40, 266, 23);

        NoReg.setHighlighter(null);
        NoReg.setName("NoReg"); // NOI18N
        NoReg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoRegKeyPressed(evt);
            }
        });
        FormInput.add(NoReg);
        NoReg.setBounds(480, 160, 60, 23);

        jLabel18.setText("No.Reg :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(420, 160, 50, 23);

        btnDiagnosa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnDiagnosa.setMnemonic('3');
        btnDiagnosa.setToolTipText("Alt+3");
        btnDiagnosa.setName("btnDiagnosa"); // NOI18N
        btnDiagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDiagnosaActionPerformed(evt);
            }
        });
        btnDiagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnDiagnosaKeyPressed(evt);
            }
        });
        FormInput.add(btnDiagnosa);
        btnDiagnosa.setBounds(347, 40, 28, 23);

        StatusKontrol.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Kontrol Rutin", "Kontrol Post Ranap", "Rujuk Internal", "Konsul Internal" }));
        StatusKontrol.setName("StatusKontrol"); // NOI18N
        StatusKontrol.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                StatusKontrolKeyPressed(evt);
            }
        });
        FormInput.add(StatusKontrol);
        StatusKontrol.setBounds(320, 160, 100, 23);

        jLabel38.setText("Status Kontrol :");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(230, 160, 80, 23);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
        Valid.pindah(evt,Status,KdDokter);
        
}//GEN-LAST:event_TNoRMKeyPressed

    private void TanggalSuratKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalSuratKeyPressed
        Valid.pindah(evt,TCari,Status);
}//GEN-LAST:event_TanggalSuratKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRM,"pasien");
        }else if(NmDokter.getText().trim().equals("")||KdDokter.getText().trim().equals("")){
            Valid.textKosong(KdDokter,"Dokter");
        }else if(NmPoli.getText().trim().equals("")||NmPoli.getText().trim().equals("")){
            Valid.textKosong(KdPoli,"Poli");
        }else if(NoSurat.getText().trim().equals("")){
            Valid.textKosong(NoSurat,"No.Surat");
        }else if(NoReg.getText().trim().equals("")){
            Valid.textKosong(NoReg,"No.Antri");
        }else if(Terapi.getText().trim().equals("")){
            Valid.textKosong(Terapi,"Terapi");
        }else if(Diagnosa.getText().trim().equals("")){
            Valid.textKosong(Diagnosa,"Diagnosa");
        }else{
            
                             if(!cekWarningPendaftaran7Hari()){
            return;
                 }
             if(akses.getkode().equals("Admin Utama")){
                isBooking();
            }else{

                if(aktifjadwal.equals("aktif")){
                    if(Sequel.cariInteger("select count(booking_registrasi.no_rkm_medis) from booking_registrasi where booking_registrasi.kd_dokter='"+KdDokter.getText()+"' and booking_registrasi.tanggal_periksa='"+Valid.SetTgl(TanggalPeriksa.getSelectedItem()+"")+"' ")>=kuota){
                        JOptionPane.showMessageDialog(null,"Eiiits, Kuota registrasi penuh..!!!");
                        TCari.requestFocus();
                    }else{
                                           
                        isBooking();
                    }                
                    
                }else{
                    isBooking();
                } 
            }            
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,NoReg,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
        ChkInput.setSelected(true);
        isForm(); 
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            TanggalSurat.requestFocus();
        }else if(TPasien.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Gagal menghapus. Pilih dulu data yang mau dihapus.\nKlik data pada table untuk memilih...!!!!");
        }else if(!(TPasien.getText().trim().equals(""))){
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.queryu2tf("delete from skdp_bpjs where tahun=? and no_antrian=?",2,new String[]{
                    tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),11).toString()
                })==true){
                    Sequel.queryu2("delete from booking_registrasi where no_rkm_medis=? and tanggal_periksa=?",2,new String[]{
                        tbObat.getValueAt(tbObat.getSelectedRow(),1).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),9).toString()
                    });
                    tabMode.removeRow(tbObat.getSelectedRow());
                    LCount.setText(""+tabMode.getRowCount());
                    emptTeks();
                }                        
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih terlebih dulu data yang mau anda hapus...\n Klik data pada table untuk memilih data...!!!!");
            }  
        }
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnPrint);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
        }else if(tabMode.getRowCount()!=0){
            Map<String, Object> param = new HashMap<>();  
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
           param.put("statuskontrol",Sequel.cariIsi("select status_kontrol from skdp_bpjs where no_rkm_medis=?",TNoRM.getText()));
            Sequel.queryu("delete from temporary_booking_registrasi");
            for(i=0;i<tabMode.getRowCount();i++){ 
                Sequel.menyimpan("temporary_booking_registrasi","'0','"+
                    tabMode.getValueAt(i,0).toString()+"','"+
                    tabMode.getValueAt(i,1).toString()+"','"+
                    tabMode.getValueAt(i,2).toString()+"','"+
                    tabMode.getValueAt(i,3).toString()+"','"+
                    tabMode.getValueAt(i,4).toString()+"','"+
                    tabMode.getValueAt(i,5).toString()+"','"+
                    tabMode.getValueAt(i,6).toString()+"','"+
                    tabMode.getValueAt(i,7).toString()+"','"+
                    tabMode.getValueAt(i,8).toString()+"','"+
                    tabMode.getValueAt(i,9).toString()+"','"+
                    tabMode.getValueAt(i,10).toString()+"','"+
                    tabMode.getValueAt(i,11).toString()+"','"+
                    tabMode.getValueAt(i,12).toString()+"','"+
                    tabMode.getValueAt(i,13).toString()+"','"+
                    tabMode.getValueAt(i,14).toString()+"','"+
                    tabMode.getValueAt(i,15).toString()+"','"+
                    tabMode.getValueAt(i,16).toString()+"','"+
                    tabMode.getValueAt(i,17).toString()+"','"+    
                    tabMode.getValueAt(i,18).toString()+"','','','','','','','','','','','','','','','','','',''","Rekap Nota Pembayaran");
            }
             
            Valid.MyReport("rptSKDPBPJS.jasper","report","::[ Laporan Daftar Surat Kontrol ]::",param);
        }
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnKeluar);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        tampil();
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        tampil();
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            tampil();
            TCari.setText("");
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
    if(aktifjadwal.equals("aktif")){
        if(akses.getkode().equals("Admin Utama")){
            dokter.isCek();        
            dokter.TCari.requestFocus();
            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
            dokter.setVisible(true);
        }else{
            dokter2.setPoli(NmPoli.getText());
            dokter2.isCek();  
            dokter2.SetHari(TanggalPeriksa.getDate());   
            dokter2.tampil3();
            dokter2.TCari.requestFocus();
            dokter2.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter2.setLocationRelativeTo(internalFrame1);
            dokter2.setVisible(true);
        }                
    }else{
        dokter.isCek();        
        dokter.TCari.requestFocus();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setVisible(true);
    }
}//GEN-LAST:event_BtnDokterActionPerformed

private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
    if(evt.getKeyCode()==KeyEvent.VK_SPACE){
        BtnDokterActionPerformed(null);
    }else{
        Valid.pindah(evt,Rtl2,BtnPoli);
    }        
}//GEN-LAST:event_BtnDokterKeyPressed

private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
  isForm();                
}//GEN-LAST:event_ChkInputActionPerformed

    private void DTPCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPCari1KeyPressed

    }//GEN-LAST:event_DTPCari1KeyPressed

    private void DTPCari2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPCari2KeyPressed
        R2.setSelected(true);
    }//GEN-LAST:event_DTPCari2KeyPressed

    private void DTPCari3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPCari3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPCari3KeyPressed

    private void DTPCari4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPCari4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DTPCari4KeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRM.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRM,"pasien");
        }else if(NmDokter.getText().trim().equals("")||KdDokter.getText().trim().equals("")){
            Valid.textKosong(KdDokter,"Dokter");
        }else if(NmPoli.getText().trim().equals("")||NmPoli.getText().trim().equals("")){
            Valid.textKosong(KdPoli,"Poli");
        }else if(NoSurat.getText().trim().equals("")){
            Valid.textKosong(NoSurat,"No.Surat");
        }else if(NoReg.getText().trim().equals("")){
            Valid.textKosong(NoReg,"No.Antri");
        }else if(Terapi.getText().trim().equals("")){
            Valid.textKosong(Terapi,"Terapi");
        }else if(Diagnosa.getText().trim().equals("")){
            Valid.textKosong(Diagnosa,"Diagnosa");
            }else{
                                         if(!cekWarningPendaftaran7Hari()){
            return;
                 }
        
            if(tbObat.getSelectedRow()!= -1){
                if(Sequel.mengedittf("skdp_bpjs","tahun=? and no_antrian=?","tahun=?,no_rkm_medis=?,diagnosa=?,terapi=?,alasan1=?,alasan2=?,rtl1=?,rtl2=?,tanggal_datang=?,tanggal_rujukan=?,no_antrian=?,kd_dokter=?,status=?,status_kontrol=?",16,new String[]{
                        TanggalPeriksa.getSelectedItem().toString().substring(6,10),TNoRM.getText(),Diagnosa.getText(),Terapi.getText(),
                        Alasan1.getText(),Alasan2.getText(),Rtl1.getText(),Rtl2.getText(),Valid.SetTgl(TanggalPeriksa.getSelectedItem()+""),
                        Valid.SetTgl(TanggalSurat.getSelectedItem()+""),NoSurat.getText(),KdDokter.getText(),Status.getSelectedItem().toString(),StatusKontrol.getSelectedItem().toString(),
                        tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),11).toString()
                  })==true){
                    Sequel.mengedit3("booking_registrasi","no_rkm_medis=? and tanggal_periksa=?","tanggal_booking=?,no_rkm_medis=?,tanggal_periksa=?,kd_dokter=?,kd_poli=?,no_reg=?",8,new String[]{
                         Valid.SetTgl(TanggalSurat.getSelectedItem()+""),TNoRM.getText(),
                         Valid.SetTgl(TanggalPeriksa.getSelectedItem()+""),KdDokter.getText(),
                         KdPoli.getText(),NoReg.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),1).toString(),
                         tbObat.getValueAt(tbObat.getSelectedRow(),9).toString()
                    });
                    tbObat.setValueAt(TanggalPeriksa.getSelectedItem().toString().substring(6,10),tbObat.getSelectedRow(),0);
                    tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),1);
                    tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),2);
                    tbObat.setValueAt(Diagnosa.getText(),tbObat.getSelectedRow(),3);
                    tbObat.setValueAt(Terapi.getText(),tbObat.getSelectedRow(),4);
                    tbObat.setValueAt(Alasan1.getText(),tbObat.getSelectedRow(),5);
                    tbObat.setValueAt(Alasan2.getText(),tbObat.getSelectedRow(),6);
                    tbObat.setValueAt(Rtl1.getText(),tbObat.getSelectedRow(),7);
                    tbObat.setValueAt(Rtl2.getText(),tbObat.getSelectedRow(),8);
                    tbObat.setValueAt(Valid.SetTgl(TanggalPeriksa.getSelectedItem()+"")+" "+TanggalPeriksa.getSelectedItem().toString().substring(11,19),tbObat.getSelectedRow(),9);
                    tbObat.setValueAt(Valid.SetTgl(TanggalSurat.getSelectedItem()+"")+" "+TanggalSurat.getSelectedItem().toString().substring(11,19),tbObat.getSelectedRow(),10);
                    tbObat.setValueAt(NoSurat.getText(),tbObat.getSelectedRow(),11);
                    tbObat.setValueAt(NoReg.getText(),tbObat.getSelectedRow(),12);
                    tbObat.setValueAt(KdDokter.getText(),tbObat.getSelectedRow(),13);
                    tbObat.setValueAt(NmDokter.getText(),tbObat.getSelectedRow(),14);
                    tbObat.setValueAt(KdPoli.getText(),tbObat.getSelectedRow(),15);
                    tbObat.setValueAt(NmPoli.getText(),tbObat.getSelectedRow(),16);
                    tbObat.setValueAt(Status.getSelectedItem().toString(),tbObat.getSelectedRow(),17);
                    tbObat.setValueAt(StatusKontrol.getSelectedItem().toString(),tbObat.getSelectedRow(),18);
                    emptTeks();
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih terlebih dulu data yang mau anda ganti...\n Klik data pada table untuk memilih data...!!!!");
            }                
        }
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnKeluar);
        }
    }//GEN-LAST:event_BtnEditKeyPressed

    private void StatusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_StatusKeyPressed
        Valid.pindah(evt,TanggalSurat,Diagnosa);
    }//GEN-LAST:event_StatusKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tampil();
    }//GEN-LAST:event_formWindowOpened

    private void DTPCari1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_DTPCari1ItemStateChanged
        R2.setSelected(true);
    }//GEN-LAST:event_DTPCari1ItemStateChanged

    private void DTPCari3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_DTPCari3ItemStateChanged
        R3.setSelected(true);
    }//GEN-LAST:event_DTPCari3ItemStateChanged

    private void DTPCari4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_DTPCari4ItemStateChanged
        R3.setSelected(true);
    }//GEN-LAST:event_DTPCari4ItemStateChanged

    private void Alasan1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Alasan1KeyPressed
        Valid.pindah(evt,Terapi,Alasan2);
    }//GEN-LAST:event_Alasan1KeyPressed

    private void Alasan2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Alasan2KeyPressed
        Valid.pindah(evt,Alasan1,Rtl1);
    }//GEN-LAST:event_Alasan2KeyPressed

    private void Rtl1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Rtl1KeyPressed
        Valid.pindah(evt,Alasan2,Rtl2);
    }//GEN-LAST:event_Rtl1KeyPressed

    private void Rtl2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Rtl2KeyPressed
        Valid.pindah(evt,Rtl1,BtnDokter);
    }//GEN-LAST:event_Rtl2KeyPressed

    private void TanggalPeriksaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalPeriksaKeyPressed
        Valid.pindah(evt,BtnPoli,NoSurat);
    }//GEN-LAST:event_TanggalPeriksaKeyPressed

    private void NoSuratKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoSuratKeyPressed
        Valid.pindah(evt,TanggalPeriksa,NoReg);
    }//GEN-LAST:event_NoSuratKeyPressed

    private void TanggalPeriksaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_TanggalPeriksaItemStateChanged
        try {
            isNomer();
        } catch (Exception e) {
        }
    }//GEN-LAST:event_TanggalPeriksaItemStateChanged

    private void DiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeyPressed
        Valid.pindah(evt,Status,Terapi);
    }//GEN-LAST:event_DiagnosaKeyPressed

    private void TerapiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TerapiKeyPressed
        Valid.pindah(evt,Diagnosa,Alasan1);
    }//GEN-LAST:event_TerapiKeyPressed

    private void BtnPoliKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPoliKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPoliActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnDokter,TanggalPeriksa);
        }
    }//GEN-LAST:event_BtnPoliKeyPressed

    private void BtnPoliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPoliActionPerformed
        if(aktifjadwal.equals("aktif")){
            if(akses.getkode().equals("Admin Utama")){
                poli.isCek();        
                poli.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                poli.setLocationRelativeTo(internalFrame1);
                poli.setVisible(true);
            }else{
                poli2.isCek();                     
                poli2.SetHari(TanggalPeriksa.getDate());
                poli2.tampil3(); 
                poli2.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                poli2.setLocationRelativeTo(internalFrame1);
                poli2.setVisible(true);
            }                
        }else{
            poli.isCek();        
            poli.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            poli.setLocationRelativeTo(internalFrame1);
            poli.setVisible(true);
        }
    }//GEN-LAST:event_BtnPoliActionPerformed

    private void NoRegKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoRegKeyPressed
        Valid.pindah(evt,NoSurat,BtnSimpan);
    }//GEN-LAST:event_NoRegKeyPressed

    private void MnSuratActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnSuratActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            TanggalSurat.requestFocus();
        }else if(TPasien.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Gagal menghapus. Pilih dulu data yang mau dihapus.\nKlik data pada table untuk memilih...!!!!");
        }else if(!(TPasien.getText().trim().equals(""))){
            if(tbObat.getSelectedRow()!= -1){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                Map<String, Object> param = new HashMap<>();  
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),14).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),13).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString()));
                param.put("statuskontrol",Sequel.cariIsi("select status_kontrol from skdp_bpjs where no_rkm_medis=?",TNoRM.getText()));
                Sequel.queryu("delete from temporary_booking_registrasi");                
                Sequel.menyimpan("temporary_booking_registrasi","'0','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),0).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),1).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),2).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),3).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),4).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),5).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),6).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),7).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),8).toString()+"','"+
                    TanggalPeriksa.getSelectedItem()+"','"+
                    TanggalSurat.getSelectedItem()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),11).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),12).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),13).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),14).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),15).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),16).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),17).toString()+"','"+
                    tabMode.getValueAt(tbObat.getSelectedRow(),18).toString()+"','','','','','','','','','','','','','','','','','',''","Surat Kotrol");

                Valid.MyReport("rptSuratSKDPBPJS.jasper","report","::[ Surat Kontrol ]::",param); 
                this.setCursor(Cursor.getDefaultCursor());
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih terlebih dulu data yang mau anda hapus...\n Klik data pada table untuk memilih data...!!!!");
            }  
        }
    }//GEN-LAST:event_MnSuratActionPerformed

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbObatKeyReleased

    private void btnDiagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDiagnosaActionPerformed
        penyakit.isCek();
        penyakit.emptTeks();
        penyakit.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        penyakit.setLocationRelativeTo(internalFrame1);
        penyakit.setVisible(true);
    }//GEN-LAST:event_btnDiagnosaActionPerformed

    private void btnDiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnDiagnosaKeyPressed
        Valid.pindah(evt,Status,Terapi);
    }//GEN-LAST:event_btnDiagnosaKeyPressed

    private void StatusKontrolKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_StatusKontrolKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_StatusKontrolKeyPressed

      private JPanel buatDetailWarning(String label, String nilai){

    JPanel panel = new JPanel(new BorderLayout(8, 0));

    panel.setBorder(
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(210, 210, 210)
                    ),
                    new EmptyBorder(7, 10, 7, 10)
            )
    );

    panel.setBackground(Color.WHITE);


    JLabel lblLabel = new JLabel(label);

    lblLabel.setFont(
            new Font("Tahoma", Font.BOLD, 11)
    );

    lblLabel.setPreferredSize(
            new Dimension(125, 25)
    );


    JLabel lblNilai = new JLabel(
            nilai == null || nilai.trim().equals("")
            ? "-"
            : nilai
    );

    lblNilai.setFont(
            new Font("Tahoma", Font.PLAIN, 11)
    );

    lblNilai.setVerticalAlignment(
            SwingConstants.CENTER
    );


    panel.add(
            lblLabel,
            BorderLayout.WEST
    );

    panel.add(
            lblNilai,
            BorderLayout.CENTER
    );


    return panel;
}
  private JPanel buatPanelCatatanPoli(
        String tanggal,
        String statusPRB,
        String statusIter,
        String statusTB,
        String statusPRMRJ,
        String uraian){

    JPanel panel = new JPanel();

    panel.setLayout(
            new BorderLayout(0, 8)
    );

    panel.setBackground(Color.WHITE);


    // ==========================================================
    // TITLE
    // ==========================================================

    JLabel title =
            new JLabel("⚠  CATATAN POLI");

    title.setFont(
            new Font("Tahoma", Font.BOLD, 13)
    );

    title.setHorizontalAlignment(
            SwingConstants.CENTER
    );

    title.setBorder(
            new EmptyBorder(8, 5, 8, 5)
    );


    panel.add(
            title,
            BorderLayout.NORTH
    );


    // ==========================================================
    // ISI
    // ==========================================================

    JPanel isi =
            new JPanel(
                    new GridLayout(0, 1, 0, 6)
            );

    isi.setBackground(Color.WHITE);


    isi.add(
            buatDetailWarning(
                    "Tanggal Catatan",
                    tanggal
            )
    );


    if(statusPRB != null &&
            !statusPRB.equals("-")){

        isi.add(
                buatDetailWarning(
                        "Status PRB",
                        statusPRB
                )
        );
    }


    if(statusIter != null &&
            !statusIter.equals("-")){

        isi.add(
                buatDetailWarning(
                        "Status ITER",
                        statusIter
                )
        );
    }


    if(statusTB != null &&
            !statusTB.equals("-")){

        isi.add(
                buatDetailWarning(
                        "Status TB",
                        statusTB
                )
        );
    }


    if(statusPRMRJ != null &&
            !statusPRMRJ.equals("-")){

        isi.add(
                buatDetailWarning(
                        "Status PRMRJ",
                        statusPRMRJ
                )
        );
    }


    if(uraian != null &&
            !uraian.equals("-")){

        isi.add(
                buatDetailWarning(
                        "Catatan",
                        uraian
                )
        );
    }


    panel.add(
            isi,
            BorderLayout.CENTER
    );


    // ==========================================================
    // BORDER UTAMA
    // ==========================================================

    panel.setBorder(
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(180, 180, 180),
                            1
                    ),
                    new EmptyBorder(8, 8, 8, 8)
            )
    );


    return panel;
}


       private boolean cekWarningPendaftaran7Hari() {

    PreparedStatement psCatatan = null;
    ResultSet rsCatatan = null;

    PreparedStatement psKunjungan = null;
    ResultSet rsKunjungan = null;

    PreparedStatement psCatatanReg = null;
    ResultSet rsCatatanReg = null;

    try {

        // ==========================================================
        // RESET CATATAN REGISTRASI
        // ==========================================================

        catatanRegistrasiSudahDisimpan = false;
        isiCatatanRegistrasi = "";


        // ==========================================================
        // DATA PASIEN
        // ==========================================================

        String noRM =
                TNoRM.getText().trim();

        if (noRM.equals("")) {
            return true;
        }


        String namaPasien =
                TPasien.getText().trim();

        if (namaPasien.equals("")) {
            namaPasien = "-";
        }


        // ==========================================================
        // TANGGAL PENDAFTARAN
        // ==========================================================

        String tanggalSekarang =
                Valid.SetTgl(
                        TanggalPeriksa.getSelectedItem() + ""
                );

        if (tanggalSekarang == null ||
                tanggalSekarang.trim().equals("")) {

            return true;
        }


        // ==========================================================
        // NO RAWAT YANG SEDANG DIDAFTARKAN
        // ==========================================================

        String noRawatSekarang =
                TNoRM.getText().trim();


        // ==========================================================
        // ==========================================================
        // 1. CEK CATATAN POLI
        // ==========================================================
        // ==========================================================

        String tanggalCatatan = "-";
        String statusPRB = "-";
        String statusIter = "-";
        String statusTB = "-";
        String statusPRMRJ = "-";
        String uraian = "-";

        boolean adaCatatanPoli = false;


        String sqlCatatan =
                "select "
                + "tanggal, "
                + "status_prb, "
                + "status_iter, "
                + "status_tb, "
                + "status_prmrj, "
                + "uraian "
                + "from catatan_poli "
                + "where no_rkm_medis=? "
                + "order by tanggal desc "
                + "limit 1";


        psCatatan =
                koneksi.prepareStatement(
                        sqlCatatan
                );

        psCatatan.setString(
                1,
                noRM
        );

        rsCatatan =
                psCatatan.executeQuery();


        if (rsCatatan.next()) {

            tanggalCatatan =
                    rsCatatan.getString(
                            "tanggal"
                    );

            statusPRB =
                    rsCatatan.getString(
                            "status_prb"
                    );

            statusIter =
                    rsCatatan.getString(
                            "status_iter"
                    );

            statusTB =
                    rsCatatan.getString(
                            "status_tb"
                    );

            statusPRMRJ =
                    rsCatatan.getString(
                            "status_prmrj"
                    );

            uraian =
                    rsCatatan.getString(
                            "uraian"
                    );


            if (tanggalCatatan == null ||
                    tanggalCatatan.trim().equals("")) {

                tanggalCatatan = "-";
            }

            if (statusPRB == null ||
                    statusPRB.trim().equals("")) {

                statusPRB = "-";
            }

            if (statusIter == null ||
                    statusIter.trim().equals("")) {

                statusIter = "-";
            }

            if (statusTB == null ||
                    statusTB.trim().equals("")) {

                statusTB = "-";
            }

            if (statusPRMRJ == null ||
                    statusPRMRJ.trim().equals("")) {

                statusPRMRJ = "-";
            }

            if (uraian == null ||
                    uraian.trim().equals("")) {

                uraian = "-";
            }


            adaCatatanPoli =
                    !statusPRB.equals("-")
                    || !statusIter.equals("-")
                    || !statusTB.equals("-")
                    || !statusPRMRJ.equals("-")
                    || !uraian.equals("-");
        }


        if (rsCatatan != null) {
            rsCatatan.close();
            rsCatatan = null;
        }

        if (psCatatan != null) {
            psCatatan.close();
            psCatatan = null;
        }


        // ==========================================================
        // ==========================================================
        // 2. CEK RIWAYAT KUNJUNGAN
        // ==========================================================
        // ==========================================================

        String tanggalKunjungan = "-";
        String jamKunjungan = "-";
        String noRawatKunjungan = "-";
        String poliKunjungan = "-";
        String dokterKunjungan = "-";
        String statusLanjutKunjungan = "-";
        String statusBayarKunjungan = "-";
        String statusPeriksaKunjungan = "-";

        long selisihHari = 0;

        boolean adaKunjungan = false;
        boolean adaKunjunganKurang7Hari = false;


        String sqlKunjungan =
                "select "
                + "rp.tgl_registrasi, "
                + "rp.jam_reg, "
                + "rp.no_rawat, "
                + "rp.kd_poli, "
                + "rp.kd_dokter, "
                + "rp.status_lanjut, "
                + "rp.status_bayar, "
                + "rp.stts, "
                + "pl.nm_poli, "
                + "d.nm_dokter "
                + "from reg_periksa rp "
                + "left join poliklinik pl "
                + "on rp.kd_poli=pl.kd_poli "
                + "left join dokter d "
                + "on rp.kd_dokter=d.kd_dokter "
                + "where rp.no_rkm_medis=? "
                + "and rp.tgl_registrasi<=? "
                + "and rp.no_rawat<>? "
                + "and rp.stts<>'Batal' "
                + "order by "
                + "rp.tgl_registrasi desc, "
                + "rp.jam_reg desc "
                + "limit 1";


        psKunjungan =
                koneksi.prepareStatement(
                        sqlKunjungan
                );

        psKunjungan.setString(
                1,
                noRM
        );

        psKunjungan.setString(
                2,
                tanggalSekarang
        );

        psKunjungan.setString(
                3,
                noRawatSekarang
        );


        rsKunjungan =
                psKunjungan.executeQuery();


        if (rsKunjungan.next()) {

            adaKunjungan = true;


            tanggalKunjungan =
                    rsKunjungan.getString(
                            "tgl_registrasi"
                    );

            jamKunjungan =
                    rsKunjungan.getString(
                            "jam_reg"
                    );

            noRawatKunjungan =
                    rsKunjungan.getString(
                            "no_rawat"
                    );

            poliKunjungan =
                    rsKunjungan.getString(
                            "nm_poli"
                    );

            dokterKunjungan =
                    rsKunjungan.getString(
                            "nm_dokter"
                    );

            statusLanjutKunjungan =
                    rsKunjungan.getString(
                            "status_lanjut"
                    );

            statusBayarKunjungan =
                    rsKunjungan.getString(
                            "status_bayar"
                    );

            statusPeriksaKunjungan =
                    rsKunjungan.getString(
                            "stts"
                    );


            if (tanggalKunjungan == null ||
                    tanggalKunjungan.trim().equals("")) {

                tanggalKunjungan = "-";
            }

            if (jamKunjungan == null ||
                    jamKunjungan.trim().equals("")) {

                jamKunjungan = "-";
            }

            if (noRawatKunjungan == null ||
                    noRawatKunjungan.trim().equals("")) {

                noRawatKunjungan = "-";
            }

            if (poliKunjungan == null ||
                    poliKunjungan.trim().equals("")) {

                poliKunjungan = "-";
            }

            if (dokterKunjungan == null ||
                    dokterKunjungan.trim().equals("")) {

                dokterKunjungan = "-";
            }

            if (statusLanjutKunjungan == null ||
                    statusLanjutKunjungan.trim().equals("")) {

                statusLanjutKunjungan = "-";
            }

            if (statusBayarKunjungan == null ||
                    statusBayarKunjungan.trim().equals("")) {

                statusBayarKunjungan = "-";
            }

            if (statusPeriksaKunjungan == null ||
                    statusPeriksaKunjungan.trim().equals("")) {

                statusPeriksaKunjungan = "-";
            }


            // ======================================================
            // HITUNG SELISIH HARI
            // ======================================================

            java.time.LocalDate tanggalBaru =
                    java.time.LocalDate.parse(
                            tanggalSekarang
                    );

            java.time.LocalDate tanggalLama =
                    java.time.LocalDate.parse(
                            tanggalKunjungan
                    );


            selisihHari =
                    java.time.temporal.ChronoUnit.DAYS.between(
                            tanggalLama,
                            tanggalBaru
                    );


            if (selisihHari >= 0 &&
                    selisihHari < 8) {

                adaKunjunganKurang7Hari = true;
            }
        }


        if (rsKunjungan != null) {
            rsKunjungan.close();
            rsKunjungan = null;
        }

        if (psKunjungan != null) {
            psKunjungan.close();
            psKunjungan = null;
        }


        // ==========================================================
        // ==========================================================
        // 3. AMBIL CATATAN REGISTRASI TERAKHIR
        // ==========================================================
        // ==========================================================

        String tanggalCatatanRegistrasi = "-";
        String jamCatatanRegistrasi = "-";
        String idPetugasCatatanRegistrasi = "-";
        String isiCatatanRegistrasiTerakhir = "-";

        boolean adaCatatanRegistrasi =
                false;


        String sqlCatatanRegistrasi =
                "select "
                + "tanggal, "
                + "jam, "
                + "id_petugas, "
                + "catatan "
                + "from catatan_registrasi "
                + "where no_rkm_medis=? "
                + "order by tanggal desc, jam desc "
                + "limit 1";


        psCatatanReg =
                koneksi.prepareStatement(
                        sqlCatatanRegistrasi
                );

        psCatatanReg.setString(
                1,
                noRM
        );

        rsCatatanReg =
                psCatatanReg.executeQuery();


        if (rsCatatanReg.next()) {

            adaCatatanRegistrasi =
                    true;


            tanggalCatatanRegistrasi =
                    rsCatatanReg.getString(
                            "tanggal"
                    );

            jamCatatanRegistrasi =
                    rsCatatanReg.getString(
                            "jam"
                    );

            idPetugasCatatanRegistrasi =
                    rsCatatanReg.getString(
                            "id_petugas"
                    );

            isiCatatanRegistrasiTerakhir =
                    rsCatatanReg.getString(
                            "catatan"
                    );


            if (tanggalCatatanRegistrasi == null ||
                    tanggalCatatanRegistrasi.trim().equals("")) {

                tanggalCatatanRegistrasi = "-";
            }

            if (jamCatatanRegistrasi == null ||
                    jamCatatanRegistrasi.trim().equals("")) {

                jamCatatanRegistrasi = "-";
            }

            if (idPetugasCatatanRegistrasi == null ||
                    idPetugasCatatanRegistrasi.trim().equals("")) {

                idPetugasCatatanRegistrasi = "-";
            }

            if (isiCatatanRegistrasiTerakhir == null ||
                    isiCatatanRegistrasiTerakhir.trim().equals("")) {

                isiCatatanRegistrasiTerakhir = "-";
            }
        }


        if (rsCatatanReg != null) {
            rsCatatanReg.close();
            rsCatatanReg = null;
        }

        if (psCatatanReg != null) {
            psCatatanReg.close();
            psCatatanReg = null;
        }


        // ==========================================================
        // TIDAK ADA WARNING
        // ==========================================================


if ((!adaCatatanPoli &&
        !adaKunjunganKurang7Hari)
        || (adaKunjungan && selisihHari >= 8)) {

    return true;
}



        // ==========================================================
        // KETERANGAN TERAKHIR KUNJUNGAN
        // ==========================================================

        String keteranganTerakhirKunjungan;


        if (!adaKunjungan) {

            keteranganTerakhirKunjungan =
                    "Belum ada kunjungan";

        } else if (selisihHari == 0) {

            keteranganTerakhirKunjungan =
                    "Hari ini";

        } else if (selisihHari == 1) {

            keteranganTerakhirKunjungan =
                    "1 hari lalu";

        } else {

            keteranganTerakhirKunjungan =
                    selisihHari
                    + " hari lalu";
        }


        // ==========================================================
        // KESIMPULAN
        // ==========================================================

        String kesimpulanKunjungan;


        if (!adaKunjungan) {

            kesimpulanKunjungan =
                    "Boleh Daftar";

        } else if (selisihHari < 8) {

            kesimpulanKunjungan =
                    "Pasien Fragmentasi (Hubungi Casemix)";

        } else {

            kesimpulanKunjungan =
                    "Boleh Daftar";
        }


        // ==========================================================
        // PANEL UTAMA
        // ==========================================================

        JPanel panelUtama =
                new JPanel(
                        new BorderLayout(
                                0,
                                8
                        )
                );

        panelUtama.setBackground(
                Color.WHITE
        );

        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        5,
                        5,
                        5
                )
        );


        // ==========================================================
        // JUDUL
        // ==========================================================

        JLabel lblJudul =
                new JLabel(
                        "CATATAN REGISTRASI PASIEN",
                        SwingConstants.CENTER
                );

        lblJudul.setFont(
                new Font(
                        "Tahoma",
                        Font.BOLD,
                        15
                )
        );


        // ==========================================================
        // INFORMASI PASIEN
        // ==========================================================

        JLabel lblPasien =
                new JLabel(
                        "<html>"
                        + "<b>No. RM :</b> "
                        + noRM
                        + "&nbsp;&nbsp;&nbsp;&nbsp;"
                        + "<b>Nama :</b> "
                        + namaPasien
                        + "</html>"
                );

        lblPasien.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        190,
                                        190,
                                        190
                                )
                        ),
                        BorderFactory.createEmptyBorder(
                                7,
                                10,
                                7,
                                10
                        )
                )
        );


        JPanel panelHeader =
                new JPanel(
                        new BorderLayout(
                                0,
                                6
                        )
                );

        panelHeader.setBackground(
                Color.WHITE
        );

        panelHeader.add(
                lblJudul,
                BorderLayout.NORTH
        );

        panelHeader.add(
                lblPasien,
                BorderLayout.CENTER
        );


        panelUtama.add(
                panelHeader,
                BorderLayout.NORTH
        );


        // ==========================================================
        // PANEL DUA KOLOM
        // ==========================================================

        JPanel panelDuaKolom =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                10,
                                0
                        )
                );

        panelDuaKolom.setBackground(
                Color.WHITE
        );


        // ==========================================================
        // KIRI - CATATAN POLI
        // ==========================================================

        JPanel panelKiri =
                new JPanel(
                        new BorderLayout()
                );

        panelKiri.setBackground(
                Color.WHITE
        );

        panelKiri.setBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                170,
                                170,
                                170
                        )
                )
        );


        JLabel judulKiri =
                new JLabel(
                        "CATATAN PETUGAS POLI",
                        SwingConstants.CENTER
                );

        judulKiri.setFont(
                new Font(
                        "Tahoma",
                        Font.BOLD,
                        13
                )
        );

        judulKiri.setBorder(
                BorderFactory.createEmptyBorder(
                        7,
                        5,
                        7,
                        5
                )
        );


        panelKiri.add(
                judulKiri,
                BorderLayout.NORTH
        );


        Object[][] dataCatatan = {

            {
                "Tanggal Catatan",
                tanggalCatatan
            },

            {
                "Status PRB",
                statusPRB
            },

            {
                "Status ITER",
                statusIter
            },

            {
                "Status TB",
                statusTB
            },

            {
                "Status PRMRJ",
                statusPRMRJ
            },

            {
                "Catatan",
                uraian
            }
        };


        String[] kolomCatatan = {
            "Informasi",
            "Keterangan"
        };


        javax.swing.table.DefaultTableModel modelCatatan =
                new javax.swing.table.DefaultTableModel(
                        dataCatatan,
                        kolomCatatan
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };


        JTable tabelCatatan =
                new JTable(
                        modelCatatan
                );


        tabelCatatan.setRowHeight(
                30
        );

        tabelCatatan.setFont(
                new Font(
                        "Tahoma",
                        Font.PLAIN,
                        11
                )
        );

        tabelCatatan.setShowGrid(
                true
        );

        tabelCatatan.setGridColor(
                new Color(
                        210,
                        210,
                        210
                )
        );

        tabelCatatan.setIntercellSpacing(
                new Dimension(
                        1,
                        1
                )
        );

        tabelCatatan.getTableHeader()
                .setReorderingAllowed(false);

        tabelCatatan.getTableHeader()
                .setResizingAllowed(false);


        tabelCatatan.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(
                        130
                );

        tabelCatatan.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(
                        230
                );


        panelKiri.add(
                tabelCatatan,
                BorderLayout.CENTER
        );


        // ==========================================================
        // KANAN - RIWAYAT KUNJUNGAN
        // ==========================================================

        JPanel panelKanan =
                new JPanel(
                        new BorderLayout()
                );

        panelKanan.setBackground(
                Color.WHITE
        );

        panelKanan.setBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                170,
                                170,
                                170
                        )
                )
        );


        JLabel judulKanan =
                new JLabel(
                        "RIWAYAT KUNJUNGAN < 7 HARI",
                        SwingConstants.CENTER
                );

        judulKanan.setFont(
                new Font(
                        "Tahoma",
                        Font.BOLD,
                        13
                )
        );

        judulKanan.setBorder(
                BorderFactory.createEmptyBorder(
                        7,
                        5,
                        7,
                        5
                )
        );


        panelKanan.add(
                judulKanan,
                BorderLayout.NORTH
        );


        // ==========================================================
        // DATA RIWAYAT
        // ==========================================================

        Object[][] dataRiwayat = {

            {
                "Tanggal Kunjungan",
                tanggalKunjungan
            },

            {
                "Jam",
                jamKunjungan
            },

            {
                "No. Rawat",
                noRawatKunjungan
            },

            {
                "Poli",
                poliKunjungan
            },

            {
                "Dokter",
                dokterKunjungan
            },

           // {
           //     "Status Lanjut",
           //     statusLanjutKunjungan
           // },

           // {
           //     "Status Bayar",
           //     statusBayarKunjungan
            //},

           // {
           //     "Status Periksa",
           //     statusPeriksaKunjungan
           // },

            {
                "Tgl. Hari Ini",
                tanggalSekarang
            },

            {
                "Terakhir Kunjungan",
                keteranganTerakhirKunjungan
            },

            {
                "Kesimpulan untuk Kunjungan Hari Ini",
                kesimpulanKunjungan
            },

            {
                "Catatan Terakhir ",
                isiCatatanRegistrasiTerakhir
            },
            
            {
                "Tgl. Catatan Dibuat",
                tanggalCatatanRegistrasi
            },

            {
                "Jam Catatan",
                jamCatatanRegistrasi
            },

            {
                "Petugas",
                idPetugasCatatanRegistrasi
            }
        };


        String[] kolomRiwayat = {
            "Informasi",
            "Keterangan"
        };


        javax.swing.table.DefaultTableModel modelRiwayat =
                new javax.swing.table.DefaultTableModel(
                        dataRiwayat,
                        kolomRiwayat
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };


        JTable tabelRiwayat =
                new JTable(
                        modelRiwayat
                );

// ==========================================================
// FORMAT KHUSUS BARIS KESIMPULAN
// ==========================================================

tabelRiwayat.getColumnModel()
        .getColumn(1)
        .setCellRenderer(
                new javax.swing.table.DefaultTableCellRenderer() {

                    @Override
                    public java.awt.Component getTableCellRendererComponent(
                            javax.swing.JTable table,
                            Object value,
                            boolean isSelected,
                            boolean hasFocus,
                            int row,
                            int column) {

                        java.awt.Component c =
                                super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column
                                );

                        Object namaInformasi =
                                table.getValueAt(row, 0);

                        // ==========================================
                        // PASIEN FRAGMENTASI
                        // ==========================================

                        if ("Kesimpulan untuk Kunjungan Hari Ini"
                                .equals(namaInformasi)
                                && "Pasien Fragmentasi (Hubungi Casemix)"
                                        .equals(value)) {

                            c.setForeground(
                                    java.awt.Color.RED
                            );

                            c.setFont(
                                    c.getFont().deriveFont(
                                            java.awt.Font.BOLD
                                    )
                            );

                        // ==========================================
                        // BOLEH DAFTAR
                        // ==========================================

                        } else if (
                                "Kesimpulan untuk Kunjungan Hari Ini"
                                        .equals(namaInformasi)
                                && "Boleh Daftar".equals(value)) {

                            c.setForeground(
                                    new java.awt.Color(
                                            0,
                                            128,
                                            0
                                    )
                            );

                            c.setFont(
                                    c.getFont().deriveFont(
                                            java.awt.Font.BOLD
                                    )
                            );

                        // ==========================================
                        // DATA LAIN NORMAL
                        // ==========================================

                        } else {

                            c.setForeground(
                                    java.awt.Color.BLACK
                            );

                            c.setFont(
                                    c.getFont().deriveFont(
                                            java.awt.Font.PLAIN
                                    )
                            );
                        }

                        return c;
                    }
                }
        );




        tabelRiwayat.setRowHeight(
                27
        );

        tabelRiwayat.setFont(
                new Font(
                        "Tahoma",
                        Font.PLAIN,
                        11
                )
        );

        tabelRiwayat.setShowGrid(
                true
        );

        tabelRiwayat.setGridColor(
                new Color(
                        210,
                        210,
                        210
                )
        );

        tabelRiwayat.setIntercellSpacing(
                new Dimension(
                        1,
                        1
                )
        );

        tabelRiwayat.getTableHeader()
                .setReorderingAllowed(false);

        tabelRiwayat.getTableHeader()
                .setResizingAllowed(false);


        tabelRiwayat.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(
                        145
                );

        tabelRiwayat.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(
                        230
                );


        // ==========================================================
        // CATATAN REGISTRASI DIBERI TOOLTIP
        // ==========================================================

        tabelRiwayat.setToolTipText(
                "Riwayat catatan registrasi pasien"
        );


        panelKanan.add(
                tabelRiwayat,
                BorderLayout.CENTER
        );


        // ==========================================================
        // MASUKKAN KIRI DAN KANAN
        // ==========================================================

        panelDuaKolom.add(
                panelKiri
        );

        panelDuaKolom.add(
                panelKanan
        );


   // ==========================================================
// PANEL CATATAN REGISTRASI
// ==========================================================


JButton btnTambahCatatan =
        new JButton("Tambahkan Catatan");

// Default: tombol tidak aktif
btnTambahCatatan.setEnabled(false);

btnTambahCatatan.setFont(
        new Font("Tahoma", Font.BOLD, 11)
);

// Checkbox ACC Casemix
JCheckBox chkAccCasemix =
        new JCheckBox("Sudah ACC Casemix");

// Dropdown alasan Casemix
String[] pilihanCasemix = {
    "Pilih alasan kunjungan...",
    "Kontrol Pertama Setelah Post Ranap",
    "Pasien Umum",
    "Pro Operasi Elektif",
    "Tindakan Emergency",
    "Konsul Internal",
    "Rujuk Internal",
    "Lain-lain"
};

javax.swing.JComboBox<String> cmbAlasanCasemix =
        new javax.swing.JComboBox<>(pilihanCasemix);

cmbAlasanCasemix.setFont(
        new Font("Tahoma", Font.PLAIN, 11)
);

cmbAlasanCasemix.setEnabled(false);

// Default checkbox tidak dicentang
chkAccCasemix.setSelected(false);
chkAccCasemix.setBackground(Color.WHITE);

chkAccCasemix.setFont(
        new Font("Tahoma", Font.BOLD, 11)
);

chkAccCasemix.setBackground(Color.WHITE);
chkAccCasemix.setSelected(false);

// Tombol aktif hanya jika checkbox dicentang
chkAccCasemix.addItemListener(
        new java.awt.event.ItemListener() {
    @Override
    public void itemStateChanged(
            java.awt.event.ItemEvent e) {

        btnTambahCatatan.setEnabled(
                chkAccCasemix.isSelected()
        );
    }
});

// Status catatan
JLabel lblStatusCatatan =
        new JLabel("Status Catatan: Belum Diubah");

lblStatusCatatan.setFont(
        new Font("Tahoma", Font.BOLD, 11)
);

// Panel checkbox di bagian atas

JPanel panelCheckboxCasemix =
        new JPanel(
                new FlowLayout(
                        FlowLayout.LEFT, 8, 2
                )
        );

panelCheckboxCasemix.setBackground(Color.WHITE);

panelCheckboxCasemix.add(chkAccCasemix);
panelCheckboxCasemix.add(cmbAlasanCasemix);

// Checkbox mengaktifkan dropdown dan tombol

panelCheckboxCasemix.add(chkAccCasemix);
panelCheckboxCasemix.add(cmbAlasanCasemix);
final JButton[] tombolYes = new JButton[1];
final JButton[] tombolNo = new JButton[1];

// Pencarian tombol pada dialog
//cariTombol.accept(dialog);
// Listener tunggal untuk checkbox dan dropdown
java.awt.event.ActionListener updateStatusTombol =
        new java.awt.event.ActionListener() {

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {

        boolean acc = chkAccCasemix.isSelected();

        Object pilihan = cmbAlasanCasemix.getSelectedItem();

        String alasan = pilihan == null
                ? ""
                : pilihan.toString();

        boolean pilihanValid =
                acc
                && cmbAlasanCasemix.getSelectedIndex() > 0;

        boolean lainLain =
                "Lain-lain".equals(alasan);

        // Dropdown hanya aktif jika checkbox dicentang
        cmbAlasanCasemix.setEnabled(acc);

        // Tambahkan Catatan hanya untuk pilihan Lain-lain
        btnTambahCatatan.setEnabled(
                pilihanValid && lainLain
        );

        // Pilihan selain Lain-lain dapat langsung melanjutkan

// Simpan pilihan dropdown ke tabel catatan_registrasi
// hanya ketika dropdown yang berubah.
// Simpan pilihan dropdown hanya saat dropdown berubah
if (e.getSource() == cmbAlasanCasemix
        && pilihanValid) {

    if (lainLain) {

        btnTambahCatatan.setEnabled(true);
        catatanRegistrasiSudahDisimpan = false;

    } else {

        // Jangan simpan ulang jika alasan sama sudah tersimpan
        if (!catatanRegistrasiSudahDisimpan
                || !alasan.equals(isiCatatanRegistrasi)) {

            if (simpanCatatanRegistrasi(alasan)) {
                isiCatatanRegistrasi = alasan;
                catatanRegistrasiSudahDisimpan = true;
            } else {
                catatanRegistrasiSudahDisimpan = false;
            }
        }
    }
}

// YES/NO hanya aktif jika pilihan valid dan sudah tersimpan.
// Untuk Lain-lain, harus menunggu catatan berhasil disimpan.
boolean bolehLanjut =
        pilihanValid
        && catatanRegistrasiSudahDisimpan;

if (lainLain) {
    bolehLanjut = false;
}

if (tombolYes[0] != null) {
    tombolYes[0].setEnabled(bolehLanjut);
}

if (tombolNo[0] != null) {
    tombolNo[0].setEnabled(bolehLanjut);
}

    }
};

chkAccCasemix.addActionListener(updateStatusTombol);
cmbAlasanCasemix.addActionListener(updateStatusTombol);

// Kondisi awal
chkAccCasemix.setSelected(false);
cmbAlasanCasemix.setEnabled(false);
btnTambahCatatan.setEnabled(false);

if (tombolYes[0] != null) {
    tombolYes[0].setEnabled(false);
}

if (tombolNo[0] != null) {
    tombolNo[0].setEnabled(false);
}


// Pilihan dropdown menentukan tombol aktif atau tidak


/*java.awt.event.ActionListener updateStatusTombol =
        new java.awt.event.ActionListener() {
    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {

        boolean acc = chkAccCasemix.isSelected();

        String alasan = String.valueOf(
                cmbAlasanCasemix.getSelectedItem()
        );

        boolean pilihanValid =
                acc
                && cmbAlasanCasemix.getSelectedIndex() > 0;

        boolean lainLain =
                "Lain-lain".equals(alasan);

        // Dropdown aktif jika checkbox dicentang
        cmbAlasanCasemix.setEnabled(acc);

        // Tombol catatan hanya aktif untuk Lain-lain
        btnTambahCatatan.setEnabled(
                pilihanValid && lainLain
        );

        // YES dan NO langsung aktif untuk pilihan selain Lain-lain
        boolean bolehLanjut =
                pilihanValid && !lainLain;

        if (tombolYes[0] != null) {
            tombolYes[0].setEnabled(bolehLanjut);
        }

        if (tombolNo[0] != null) {
            tombolNo[0].setEnabled(bolehLanjut);
        }
    }
};*/

chkAccCasemix.addActionListener(updateStatusTombol);
cmbAlasanCasemix.addActionListener(updateStatusTombol);

// Kondisi awal
chkAccCasemix.setSelected(false);
cmbAlasanCasemix.setEnabled(false);
btnTambahCatatan.setEnabled(false);

if (tombolYes[0] != null) {
    tombolYes[0].setEnabled(false);
}

if (tombolNo[0] != null) {
    tombolNo[0].setEnabled(false);
}


// Panel tombol dan status
JPanel panelTombolCatatan =
        new JPanel(new BorderLayout(10, 0));

panelTombolCatatan.setBackground(Color.WHITE);

panelTombolCatatan.add(
        btnTambahCatatan,
        BorderLayout.WEST
);

panelTombolCatatan.add(
        lblStatusCatatan,
        BorderLayout.CENTER
);

// Panel keseluruhan
JPanel panelAksiCatatan =
        new JPanel(new BorderLayout(0, 4));

panelAksiCatatan.setBackground(Color.WHITE);

panelAksiCatatan.add(
        panelCheckboxCasemix,
        BorderLayout.NORTH
);

panelAksiCatatan.add(
        panelTombolCatatan,
        BorderLayout.CENTER
);


        // ==========================================================
        // PANEL TENGAH
        // ==========================================================

        JPanel panelTengah =
                new JPanel(
                        new BorderLayout(
                                0,
                                8
                        )
                );

        panelTengah.setBackground(
                Color.WHITE
        );

        panelTengah.add(
                panelDuaKolom,
                BorderLayout.CENTER
        );

        panelTengah.add(
                panelAksiCatatan,
                BorderLayout.SOUTH
        );


        panelUtama.add(
                panelTengah,
                BorderLayout.CENTER
        );


        // ==========================================================
        // KONFIRMASI
        // ==========================================================

        JLabel lblKonfirmasi =
                new JLabel(
                        "Apakah Anda tetap ingin menyimpan Surat Kontrol?",
                        SwingConstants.CENTER
                );

        lblKonfirmasi.setFont(
                new Font(
                        "Tahoma",
                        Font.BOLD,
                        12
                )
        );


        panelUtama.add(
                lblKonfirmasi,
                BorderLayout.SOUTH
        );


        // ==========================================================
        // OPTION YES / NO
        // ==========================================================

        final Object[] options = {
            "YES",
            "NO"
        };


        final JOptionPane optionPane =
                new JOptionPane(
                        panelUtama,
                        JOptionPane.WARNING_MESSAGE,
                        JOptionPane.DEFAULT_OPTION,
                        null,
                        options,
                        null
                );


        // ==========================================================
        // DIALOG
        // ==========================================================

        final javax.swing.JDialog dialog =
                optionPane.createDialog(
                        rootPane,
                        "WARNING"
                );


        dialog.setModal(
                true
        );


        dialog.setResizable(
                false
        );


        // ==========================================================
        // UKURAN DIALOG
        // ==========================================================

        dialog.setSize(
                1000,
                650
        );

        dialog.setLocationRelativeTo(
                rootPane
        );


        // ==========================================================
        // CARI BUTTON YES / NO
        // ==========================================================

      //  final JButton[] tombolYes =
      //          new JButton[1];

      //  final JButton[] tombolNo =
      //          new JButton[1];


        java.util.function.Consumer<java.awt.Container> cariTombol =
                new java.util.function.Consumer<java.awt.Container>() {

                    @Override
                    public void accept(
                            java.awt.Container container) {

                        java.awt.Component[] komponen =
                                container.getComponents();

                        for (java.awt.Component c : komponen) {

                            if (c instanceof JButton) {

                                JButton b =
                                        (JButton)c;

                                if ("YES".equals(
                                        b.getText())) {

                                    tombolYes[0] = b;
                                }

                                if ("NO".equals(
                                        b.getText())) {

                                    tombolNo[0] = b;
                                }
                            }

                            if (c instanceof java.awt.Container) {

                                accept(
                                        (java.awt.Container)c
                                );
                            }
                        }
                    }
                };


        cariTombol.accept(
                dialog
        );


        // ==========================================================
        // YES / NO AWALNYA DISABLED
        // ==========================================================

        if (tombolYes[0] != null) {

            tombolYes[0].setEnabled(
                    false
            );
        }


        if (tombolNo[0] != null) {

            tombolNo[0].setEnabled(
                    false
            );
        }


        // ==========================================================
        // TOMBOL TAMBAHKAN CATATAN
        // ==========================================================

        btnTambahCatatan.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(
                            ActionEvent e) {

                        // ==========================================
                        // INPUT CATATAN
                        // ==========================================

                        boolean berhasil =
                                inputCatatanRegistrasi();


                        if (!berhasil) {

                            return;
                        }



    // ==========================================
    // UPDATE STATUS
    // ==========================================

    lblStatusCatatan.setText(
            "Status Catatan: Catatan sudah diubah"
    );

    // Pertahankan nama tombol
    btnTambahCatatan.setText(
            "Tambahkan Catatan"
    );

    // Nonaktifkan kembali setelah catatan berhasil disimpan
    btnTambahCatatan.setEnabled(false);

    // ==========================================
    // UPDATE TABEL BERDASARKAN NAMA INFORMASI
    // ==========================================

    java.util.Map<String, Integer> indeksBaris =
            new java.util.HashMap<String, Integer>();

    for (int i = 0;
            i < tabelRiwayat.getRowCount();
            i++) {

        String namaInformasi =
                String.valueOf(
                        tabelRiwayat.getValueAt(i, 0)
                );

        indeksBaris.put(namaInformasi, i);
    }

    // Catatan tambahan
    Integer barisCatatan =
            indeksBaris.get("Catatan Tambahan ");

    if (barisCatatan != null) {
        tabelRiwayat.setValueAt(
                isiCatatanRegistrasi,
                barisCatatan,
                1
        );
    }

    // Tanggal catatan dibuat
    Integer barisTanggal =
            indeksBaris.get("Tgl. Catatan Dibuat");

    if (barisTanggal != null) {
        tabelRiwayat.setValueAt(
            new java.text.SimpleDateFormat("yyyy-MM-dd")
                    .format(new java.util.Date()
                ),
                barisTanggal,
                1
        );
    }

    // Jam catatan
    Integer barisJam =
            indeksBaris.get("Jam Catatan");

    if (barisJam != null) {
        tabelRiwayat.setValueAt(
                new java.text.SimpleDateFormat(
                        "HH:mm:ss"
                ).format(new java.util.Date()),
                barisJam,
                1
        );
    }

    // Petugas
    Integer barisPetugas =
            indeksBaris.get("Petugas");

    if (barisPetugas != null) {
        tabelRiwayat.setValueAt(
                akses.getkode(),
                barisPetugas,
                1
        );
    }

    tabelRiwayat.repaint();
    tabelRiwayat.revalidate();

    // ==========================================
    // AKTIFKAN YES / NO
    // ==========================================

    if (tombolYes[0] != null) {
        tombolYes[0].setEnabled(true);
    }

    if (tombolNo[0] != null) {
        tombolNo[0].setEnabled(true);
    }

    dialog.revalidate();
    dialog.repaint();
                    }
                }
        );



        // ==========================================================
        // TAMPILKAN DIALOG
        // ==========================================================

        dialog.setVisible(
                true
        );


        // ==========================================================
        // AMBIL HASIL
        // ==========================================================

        Object selectedValue =
                optionPane.getValue();


        // ==========================================================
        // YES
        // ==========================================================

        if ("YES".equals(
                selectedValue)) {

            return true;
        }


        // ==========================================================
        // NO / CLOSE
        // ==========================================================

        return false;


    } catch (Exception e) {

        System.out.println(
                "ERROR CEK WARNING PENDAFTARAN : "
                + e
        );


        try {

            if (rsCatatan != null) {
                rsCatatan.close();
            }

        } catch (Exception ex) {
        }


        try {

            if (psCatatan != null) {
                psCatatan.close();
            }

        } catch (Exception ex) {
        }


        try {

            if (rsKunjungan != null) {
                rsKunjungan.close();
            }

        } catch (Exception ex) {
        }


        try {

            if (psKunjungan != null) {
                psKunjungan.close();
            }

        } catch (Exception ex) {
        }


        try {

            if (rsCatatanReg != null) {
                rsCatatanReg.close();
            }

        } catch (Exception ex) {
        }


        try {

            if (psCatatanReg != null) {
                psCatatanReg.close();
            }

        } catch (Exception ex) {
        }


        JOptionPane.showMessageDialog(
                rootPane,
                "Terjadi kesalahan saat memeriksa warning pendaftaran.\n\n"
                + e.getMessage(),
                "ERROR",
                JOptionPane.ERROR_MESSAGE
        );


        return true;
    }
} 

private JPanel buatTabelCatatanPoli(
        String tanggal,
        String statusPRB,
        String statusIter,
        String statusTB,
        String statusPRMRJ,
        String uraian){

    JPanel panel =
            new JPanel(
                    new BorderLayout()
            );

    panel.setBackground(
            Color.WHITE
    );

    panel.setBorder(
            BorderFactory.createLineBorder(
                    new Color(170,170,170)
            )
    );


    // ==========================================================
    // JUDUL
    // ==========================================================

    JLabel judul =
            new JLabel(
                    "CATATAN POLI"
            );

    judul.setFont(
            new Font(
                    "Tahoma",
                    Font.BOLD,
                    13
            )
    );

    judul.setHorizontalAlignment(
            SwingConstants.CENTER
    );

    judul.setBorder(
            BorderFactory.createMatteBorder(
                    0,
                    0,
                    1,
                    0,
                    new Color(170,170,170)
            )
    );


    panel.add(
            judul,
            BorderLayout.NORTH
    );


    // ==========================================================
    // ISI TABEL
    // ==========================================================

    JPanel isi =
            new JPanel(
                    new GridLayout(
                            0,
                            1
                    )
            );

    isi.setBackground(
            Color.WHITE
    );


    isi.add(
            buatBarisTabelWarning(
                    "Tanggal Catatan",
                    tanggal
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Status PRB",
                    statusPRB
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Status ITER",
                    statusIter
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Status TB",
                    statusTB
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Status PRMRJ",
                    statusPRMRJ
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Catatan",
                    uraian
            )
    );


    panel.add(
            isi,
            BorderLayout.CENTER
    );


    return panel;
}

private JPanel buatTabelRiwayatKunjungan(
        String tanggal,
        String jam,
        String noRawat,
        String poli,
        String dokter,
        String statusLanjut,
        String statusBayar,
        String statusPeriksa,
        String tanggalSekarang,
        long selisihHari,
        long kurangHari){

    JPanel panel =
            new JPanel(
                    new BorderLayout()
            );

    panel.setBackground(
            Color.WHITE
    );

    panel.setBorder(
            BorderFactory.createLineBorder(
                    new Color(170,170,170)
            )
    );


    // ==========================================================
    // JUDUL
    // ==========================================================

    JLabel judul =
            new JLabel(
                    "RIWAYAT KUNJUNGAN < 7 HARI"
            );

    judul.setFont(
            new Font(
                    "Tahoma",
                    Font.BOLD,
                    13
            )
    );

    judul.setHorizontalAlignment(
            SwingConstants.CENTER
    );

    judul.setBorder(
            BorderFactory.createMatteBorder(
                    0,
                    0,
                    1,
                    0,
                    new Color(170,170,170)
            )
    );


    panel.add(
            judul,
            BorderLayout.NORTH
    );


    // ==========================================================
    // ISI TABEL
    // ==========================================================

    JPanel isi =
            new JPanel(
                    new GridLayout(
                            0,
                            1
                    )
            );

    isi.setBackground(
            Color.WHITE
    );


    isi.add(
            buatBarisTabelWarning(
                    "Tanggal",
                    tanggal
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Jam",
                    jam
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "No. Rawat",
                    noRawat
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Poli",
                    poli
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Dokter",
                    dokter
            )
    );


  //  isi.add(
  //          buatBarisTabelWarning(
   //                 "Status Lanjut",
    //                statusLanjut
    //        )
   // );


    //isi.add(
    //        buatBarisTabelWarning(
    //                "Status Bayar",
     //               statusBayar
     //       )
   // );


    //isi.add(
    //        buatBarisTabelWarning(
    //                "Status Periksa",
     //               statusPeriksa
     //       )
   // );


    isi.add(
            buatBarisTabelWarning(
                    "Tgl. Pendaftaran",
                    tanggalSekarang
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Selisih Kunjungan",
                    selisihHari + " hari"
            )
    );


    isi.add(
            buatBarisTabelWarning(
                    "Masih Kurang",
                    kurangHari + " hari"
            )
    );


    panel.add(
            isi,
            BorderLayout.CENTER
    );


    return panel;
}

private JPanel buatBarisTabelWarning(
        String label,
        String nilai){

    JPanel baris =
            new JPanel(
                    new BorderLayout()
            );

    baris.setBackground(
            Color.WHITE
    );


    // ==========================================================
    // LABEL
    // ==========================================================

    JLabel lbl =
            new JLabel(
                    label
            );

    lbl.setFont(
            new Font(
                    "Tahoma",
                    Font.BOLD,
                    11
            )
    );

    lbl.setBorder(
            BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(
                            0,
                            0,
                            1,
                            1,
                            new Color(210,210,210)
                    ),
                    BorderFactory.createEmptyBorder(
                            6,
                            8,
                            6,
                            8
                    )
            )
    );


    // ==========================================================
    // NILAI
    // ==========================================================

    JLabel val =
            new JLabel(
                    nilai == null ||
                    nilai.trim().equals("")
                    ? "-"
                    : nilai
            );

    val.setFont(
            new Font(
                    "Tahoma",
                    Font.PLAIN,
                    11
            )
    );

    val.setBorder(
            BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(
                            0,
                            0,
                            1,
                            0,
                            new Color(210,210,210)
                    ),
                    BorderFactory.createEmptyBorder(
                            6,
                            8,
                            6,
                            8
                    )
            )
    );


    // ==========================================================
    // UKURAN LABEL
    // ==========================================================

    lbl.setPreferredSize(
            new Dimension(
                    135,
                    30
            )
    );


    baris.add(
            lbl,
            BorderLayout.WEST
    );

    baris.add(
            val,
            BorderLayout.CENTER
    );


    return baris;
}

private JPanel buatPanelRiwayatKunjungan(
        String tanggal,
        String jam,
        String noRawat,
        String poli,
        String dokter,
        String statusLanjut,
        String statusBayar,
        String stts,
        String tanggalSekarang,
        long selisihHari,
        long kurangHari){

    JPanel panel = new JPanel();

    panel.setLayout(
            new BorderLayout(0, 8)
    );

    panel.setBackground(Color.WHITE);


    // ==========================================================
    // TITLE
    // ==========================================================

    JLabel title =
            new JLabel(
                    "RIWAYAT KUNJUNGAN < 7 HARI"
            );

    title.setFont(
            new Font("Tahoma", Font.BOLD, 13)
    );

    title.setHorizontalAlignment(
            SwingConstants.CENTER
    );

    title.setBorder(
            new EmptyBorder(8, 5, 8, 5)
    );


    panel.add(
            title,
            BorderLayout.NORTH
    );


    // ==========================================================
    // ISI
    // ==========================================================

    JPanel isi =
            new JPanel(
                    new GridLayout(0, 1, 0, 6)
            );

    isi.setBackground(Color.WHITE);


    isi.add(
            buatDetailWarning(
                    "Tanggal",
                    tanggal
            )
    );


    isi.add(
            buatDetailWarning(
                    "Jam",
                    jam
            )
    );


    isi.add(
            buatDetailWarning(
                    "No. Rawat",
                    noRawat
            )
    );


    isi.add(
            buatDetailWarning(
                    "Poli",
                    poli
            )
    );


    isi.add(
            buatDetailWarning(
                    "Dokter",
                    dokter
            )
    );


    //isi.add(
    //        buatDetailWarning(
    //                "Status Lanjut",
     //               statusLanjut
     //       )
    //);


    //isi.add(
    //        buatDetailWarning(
     //               "Status Bayar",
     //               statusBayar
    //        )
    //);


   // isi.add(
   //         buatDetailWarning(
   //                 "Status Periksa",
    //                stts
    //        )
    //);


    isi.add(
           buatDetailWarning(
                   "Tgl. Sekarang",
                    tanggalSekarang
            )
    );


    isi.add(
            buatDetailWarning(
                    "Selisih",
                    selisihHari + " hari"
            )
    );


    isi.add(
            buatDetailWarning(
                    "Kurang",
                    kurangHari + " hari"
            )
    );


    panel.add(
            isi,
            BorderLayout.CENTER
    );


    // ==========================================================
    // BORDER UTAMA
    // ==========================================================

    panel.setBorder(
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(180, 180, 180),
                            1
                    ),
                    new EmptyBorder(8, 8, 8, 8)
            )
    );


    return panel;
}

private boolean simpanCatatanRegistrasi(String catatan) {

    PreparedStatement ps = null;

    try {

        // ==========================================================
        // VALIDASI
        // ==========================================================

        String noRM = TNoRM.getText().trim();
        String noRawat = TNoRM.getText().trim();
        String idPetugas = akses.getkode().trim();

        if (noRM.equals("")) {

            JOptionPane.showMessageDialog(
                    rootPane,
                    "No. RM pasien belum tersedia.",
                    "PERHATIAN",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        if (noRawat.equals("")) {

            JOptionPane.showMessageDialog(
                    rootPane,
                    "No. Rawat belum tersedia.",
                    "PERHATIAN",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        if (idPetugas.equals("")) {

            JOptionPane.showMessageDialog(
                    rootPane,
                    "Identitas petugas tidak ditemukan.",
                    "PERHATIAN",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        if (catatan == null) {
            catatan = "";
        }

        catatan = catatan.trim();


        if (catatan.equals("")) {

            JOptionPane.showMessageDialog(
                    rootPane,
                    "Catatan belum diisi.",
                    "PERHATIAN",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        // ==========================================================
        // BATAS 200 KARAKTER
        // ==========================================================

        if (catatan.length() > 200) {

            JOptionPane.showMessageDialog(
                    rootPane,
                    "Catatan maksimal 200 karakter.",
                    "PERHATIAN",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        // ==========================================================
        // TANGGAL
        // ==========================================================

        String tanggal =
                Valid.SetTgl(
                        TanggalPeriksa.getSelectedItem() + ""
                );


        // ==========================================================
        // INSERT CATATAN
        // ==========================================================

        String sql =
                "insert into catatan_registrasi "
                + "(no_rkm_medis, "
                + "no_rawat, "
                + "tanggal, "
                + "jam, "
                + "id_petugas, "
                + "catatan) "
                + "values (?,?,?,?,?,?)";


        ps = koneksi.prepareStatement(sql);

        ps.setString(
                1,
                noRM
        );

        ps.setString(
                2,
                noRawat
        );

        ps.setString(
                3,
                tanggal
        );

        ps.setTime(
                4,
                new java.sql.Time(
                        System.currentTimeMillis()
                )
        );

        ps.setString(
                5,
                idPetugas
        );

        ps.setString(
                6,
                catatan
        );


        int berhasil =
                ps.executeUpdate();


        if (berhasil > 0) {

            isiCatatanRegistrasi =
                    catatan;

            catatanRegistrasiSudahDisimpan =
                    true;

            return true;
        }


        return false;


    } catch (Exception e) {

        System.out.println(
                "ERROR SIMPAN CATATAN REGISTRASI : "
                + e
        );

        JOptionPane.showMessageDialog(
                rootPane,
                "Catatan registrasi gagal disimpan.\n\n"
                + e.getMessage(),
                "ERROR",
                JOptionPane.ERROR_MESSAGE
        );

        return false;


    } finally {

        try {

            if (ps != null) {
                ps.close();
            }

        } catch (Exception e) {
        }
    }
}

private boolean inputCatatanRegistrasi() {

    javax.swing.JTextArea txtCatatan =
            new javax.swing.JTextArea(
                    6,
                    50
            );

    txtCatatan.setLineWrap(true);
    txtCatatan.setWrapStyleWord(true);

    txtCatatan.setFont(
            new java.awt.Font(
                    "Tahoma",
                    java.awt.Font.PLAIN,
                    12
            )
    );


    // ==========================================================
    // BATAS 200 KARAKTER
    // ==========================================================

    txtCatatan.setDocument(
            new javax.swing.text.PlainDocument() {

                @Override
                public void insertString(
                        int offs,
                        String str,
                        javax.swing.text.AttributeSet a)
                        throws javax.swing.text.BadLocationException {

                    if (str == null) {
                        return;
                    }

                    if (getLength() + str.length() <= 200) {

                        super.insertString(
                                offs,
                                str,
                                a
                        );
                    }
                }
            }
    );


    // ==========================================================
    // JIKA SUDAH ADA CATATAN
    // ==========================================================

    if (!isiCatatanRegistrasi.equals("")) {

        txtCatatan.setText(
                isiCatatanRegistrasi
        );
    }


    javax.swing.JScrollPane scroll =
            new javax.swing.JScrollPane(
                    txtCatatan
            );

    scroll.setPreferredSize(
            new java.awt.Dimension(
                    520,
                    150
            )
    );


    // ==========================================================
    // LABEL
    // ==========================================================

    javax.swing.JLabel lblInfo =
            new javax.swing.JLabel(
                    "<html>"
                    + "<b>Catatan Petugas</b><br>"
                    + "Masukkan catatan terkait registrasi pasien."
                    + "<br>"
                    + "<font color='gray'>"
                    + "Maksimal 200 karakter."
                    + "</font>"
                    + "</html>"
            );


    // ==========================================================
    // PANEL
    // ==========================================================

    javax.swing.JPanel panel =
            new javax.swing.JPanel(
                    new java.awt.BorderLayout(
                            0,
                            8
                    )
            );

    panel.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(
                    8,
                    8,
                    8,
                    8
            )
    );


    panel.add(
            lblInfo,
            java.awt.BorderLayout.NORTH
    );

    panel.add(
            scroll,
            java.awt.BorderLayout.CENTER
    );


    // ==========================================================
    // POPUP
    // ==========================================================

    int jawab =
            javax.swing.JOptionPane.showConfirmDialog(
                    rootPane,
                    panel,
                    "CATATAN REGISTRASI PASIEN",
                    javax.swing.JOptionPane.OK_CANCEL_OPTION,
                    javax.swing.JOptionPane.PLAIN_MESSAGE
            );


    if (jawab != javax.swing.JOptionPane.OK_OPTION) {

        return false;
    }


    // ==========================================================
    // AMBIL CATATAN
    // ==========================================================

    String catatan =
            txtCatatan.getText().trim();


    if (catatan.equals("")) {

        JOptionPane.showMessageDialog(
                rootPane,
                "Catatan belum diisi.",
                "PERHATIAN",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }


    if (catatan.length() > 200) {

        JOptionPane.showMessageDialog(
                rootPane,
                "Catatan maksimal 200 karakter.",
                "PERHATIAN",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }


    // ==========================================================
    // SIMPAN KE DATABASE
    // ==========================================================

    if (simpanCatatanRegistrasi(catatan)) {

        JOptionPane.showMessageDialog(
                rootPane,
                "Catatan registrasi berhasil disimpan.",
                "INFORMASI",
                JOptionPane.INFORMATION_MESSAGE
        );

        return true;
    }


    return false;
}

    
    
    private void MnSuratGabunganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnSuratGabunganActionPerformed
                                                                                                                                                          

    if(tabMode.getRowCount()==0){
        JOptionPane.showMessageDialog(null,
                "Maaf, data sudah habis...!!!!");
        TanggalSurat.requestFocus();
        return;
    }

    if(TPasien.getText().trim().equals("")){
        JOptionPane.showMessageDialog(null,
                "Maaf, Gagal mencetak. Pilih dulu data yang mau dicetak.\n" +
                "Klik data pada table untuk memilih...!!!!");
        return;
    }

    if(tbObat.getSelectedRow()==-1){
        JOptionPane.showMessageDialog(null,
                "Maaf, Silahkan pilih terlebih dulu data yang mau dicetak...");
        return;
    }

    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

    try {

        int row = tbObat.getSelectedRow();

 Map<String, Object> param = new HashMap<>();

// =========================================================
// PARAMETER RUMAH SAKIT
// =========================================================
param.put("namars", akses.getnamars());
param.put("alamatrs", akses.getalamatrs());
param.put("kotars", akses.getkabupatenrs());
param.put("propinsirs", akses.getpropinsirs());
param.put("kontakrs", akses.getkontakrs());
param.put("emailrs", akses.getemailrs());

// =========================================================
// LOGO RUMAH SAKIT
// =========================================================
param.put("logo",
        Sequel.cariGambar(
            "select setting.logo from setting"
        )
);

// =========================================================
// CARI LOKASI SUBREPORT
// =========================================================
String reportDir;

java.io.File buildReport =
        new java.io.File(
            "build/report/rptBridgingSuratKontrol2.jasper"
        );

java.io.File distReport =
        new java.io.File(
            "dist/report/rptBridgingSuratKontrol2.jasper"
        );

if(buildReport.exists()){

    reportDir =
        buildReport.getParentFile().getAbsolutePath()
        + java.io.File.separator;

}else if(distReport.exists()){

    reportDir =
        distReport.getParentFile().getAbsolutePath()
        + java.io.File.separator;

}else{

    throw new java.io.FileNotFoundException(
        "File rptBridgingSuratKontrol2.jasper tidak ditemukan."
    );
}

System.out.println(
    "SUBREPORT DIRECTORY : " + reportDir
);

param.put("SUBREPORT_DIR", reportDir);

// =========================================================
// PARAMETER SUBREPORT
// =========================================================
String noSurat = NoSurat.getText().trim();

Object objParameter = tbObat.getValueAt(row, 0);

String parameter = objParameter == null
        ? ""
        : objParameter.toString();

param.put("no_surat", noSurat);
param.put("parameter", parameter);
        // =========================================================
        // STATUS KONTROL
        // =========================================================
        param.put("statuskontrol",
                Sequel.cariIsi(
                    "select status_kontrol " +
                    "from skdp_bpjs " +
                    "where no_rkm_medis=?",
                    TNoRM.getText()
                )
        );

        // =========================================================
        // FINGER / TANDA TANGAN ELEKTRONIK
        // =========================================================
        Object objNik = tbObat.getValueAt(row, 13);
        String nik = objNik == null
                ? ""
                : objNik.toString();

        Object objNamaDokter = tbObat.getValueAt(row, 14);
        String namaDokter = objNamaDokter == null
                ? ""
                : objNamaDokter.toString();

        Object objTanggal = tbObat.getValueAt(row, 10);
        String tanggal = objTanggal == null
                ? ""
                : objTanggal.toString();

        finger = "";

        if(!nik.equals("")){
            finger = Sequel.cariIsi(
                "select sha1(sidikjari.sidikjari) " +
                "from sidikjari " +
                "inner join pegawai on pegawai.id=sidikjari.id " +
                "where pegawai.nik=?",
                nik
            );
        }

        String tanggalFinger = "";

        if(!tanggal.equals("")){
            tanggalFinger = Valid.SetTgl3(tanggal);
        }

        param.put(
            "finger",
            "Dikeluarkan di " +
            akses.getnamars() +
            ", Kabupaten/Kota " +
            akses.getkabupatenrs() +
            "\nDitandatangani secara elektronik oleh " +
            namaDokter +
            "\nID " +
            (finger.equals("") ? nik : finger) +
            "\n" +
            tanggalFinger
        );

        // =========================================================
        // SIAPKAN DATA UNTUK rptSuratSKDPBPJS
        // =========================================================
        Sequel.queryu(
            "delete from temporary_booking_registrasi"
        );

        // =========================================================
        // TANGGAL PERIKSA
        // =========================================================
        String tanggalPeriksa =
                TanggalPeriksa.getSelectedItem() == null
                ? ""
                : TanggalPeriksa.getSelectedItem().toString();

        // =========================================================
        // TANGGAL SURAT
        // =========================================================
        String tanggalSurat =
                TanggalSurat.getSelectedItem() == null
                ? ""
                : TanggalSurat.getSelectedItem().toString();

        // =========================================================
        // SIMPAN TEMPORARY
        //
        // no + temp1 s/d temp37 = 38 nilai
        // =========================================================
        Sequel.menyimpan(
            "temporary_booking_registrasi",

            "'0','" +
            getValue(tabMode,row,0) + "','" +
            getValue(tabMode,row,1) + "','" +
            getValue(tabMode,row,2) + "','" +
            getValue(tabMode,row,3) + "','" +
            getValue(tabMode,row,4) + "','" +
            getValue(tabMode,row,5) + "','" +
            getValue(tabMode,row,6) + "','" +
            getValue(tabMode,row,7) + "','" +
            getValue(tabMode,row,8) + "','" +
            tanggalPeriksa + "','" +
            tanggalSurat + "','" +
            getValue(tabMode,row,11) + "','" +
            getValue(tabMode,row,12) + "','" +
            getValue(tabMode,row,13) + "','" +
            getValue(tabMode,row,14) + "','" +
            getValue(tabMode,row,15) + "','" +
            getValue(tabMode,row,16) + "','" +
            getValue(tabMode,row,17) + "','" +
            getValue(tabMode,row,18) + "'," +

            // temp20 - temp37
            "'','','','','','','','','','','','','','','','','',''",

            "Surat Kontrol"
        );

        // =========================================================
        // CETAK REPORT UTAMA
        //
        // rptSuratSKDPBPJS = REPORT UTAMA
        // rptBridgingSuratKontrol2 = SUBREPORT
        // =========================================================
        Valid.MyReport(
            "rptSuratSKDPBPJS.jasper",
            "report",
            "::[ Surat Kontrol ]::",
            param
        );

    } catch(Exception e) {

        JOptionPane.showMessageDialog(
            null,
            "Gagal mencetak laporan : " + e.getMessage()
        );

    } finally {

        this.setCursor(Cursor.getDefaultCursor());

    }

    }//GEN-LAST:event_MnSuratGabunganActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SuratKontrol dialog = new SuratKontrol(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }
    
        private String getValue(DefaultTableModel model, int row, int col) {
        Object value = model.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.TextBox Alasan1;
    private widget.TextBox Alasan2;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnDokter;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPoli;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.Tanggal DTPCari3;
    private widget.Tanggal DTPCari4;
    private widget.TextBox Diagnosa;
    private widget.PanelBiasa FormInput;
    private widget.TextBox KdDokter;
    private widget.TextBox KdPoli;
    private widget.Label LCount;
    private javax.swing.JMenuItem MnSurat;
    private javax.swing.JMenuItem MnSuratGabungan;
    private widget.TextBox NmDokter;
    private widget.TextBox NmPoli;
    private widget.TextBox NoReg;
    private widget.TextBox NoSurat;
    private javax.swing.JPanel PanelInput;
    private widget.RadioButton R1;
    private widget.RadioButton R2;
    private widget.RadioButton R3;
    private widget.TextBox Rtl1;
    private widget.TextBox Rtl2;
    private widget.ScrollPane Scroll;
    private widget.ComboBox Status;
    private widget.ComboBox StatusKontrol;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TPasien;
    private widget.Tanggal TanggalPeriksa;
    private widget.Tanggal TanggalSurat;
    private widget.TextBox Terapi;
    private widget.Button btnDiagnosa;
    private javax.swing.ButtonGroup buttonGroup1;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel22;
    private widget.Label jLabel25;
    private widget.Label jLabel37;
    private widget.Label jLabel38;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.panelisi panelCari;
    private widget.panelisi panelGlass10;
    private widget.panelisi panelGlass8;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {     
        if(R1.isSelected()==true){
            status=" skdp_bpjs.status='Menunggu' ";
        }else if(R2.isSelected()==true){
            status=" skdp_bpjs.tanggal_rujukan between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' ";
        }else if(R3.isSelected()==true){
            status=" skdp_bpjs.status<>'Menunggu' and skdp_bpjs.tanggal_rujukan between '"+Valid.SetTgl(DTPCari3.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari4.getSelectedItem()+"")+"' ";           
        }
        Valid.tabelKosong(tabMode);
        try {
            ps=koneksi.prepareStatement(
                    "select skdp_bpjs.tahun,skdp_bpjs.no_rkm_medis,pasien.nm_pasien,"+
                    "skdp_bpjs.diagnosa,skdp_bpjs.terapi,skdp_bpjs.alasan1,skdp_bpjs.alasan2,"+
                    "skdp_bpjs.rtl1,skdp_bpjs.rtl2,skdp_bpjs.tanggal_datang,skdp_bpjs.tanggal_rujukan,"+
                    "skdp_bpjs.no_antrian,skdp_bpjs.kd_dokter,dokter.nm_dokter,skdp_bpjs.status,skdp_bpjs.status_kontrol "+
                    "from skdp_bpjs inner join pasien inner join dokter on "+
                    "skdp_bpjs.no_rkm_medis=pasien.no_rkm_medis and skdp_bpjs.kd_dokter=dokter.kd_dokter "+
                    "where "+status+" and skdp_bpjs.no_rkm_medis like ? or "+
                    status+" and pasien.nm_pasien like ? or "+
                    status+" and skdp_bpjs.diagnosa like ? or "+
                    status+" and skdp_bpjs.terapi like ? or "+
                    status+" and skdp_bpjs.no_antrian like ? or "+
                    status+" and dokter.nm_dokter like ? order by skdp_bpjs.tanggal_rujukan,skdp_bpjs.no_antrian");
            try {
                ps.setString(1,"%"+TCari.getText().trim()+"%");
                ps.setString(2,"%"+TCari.getText().trim()+"%");
                ps.setString(3,"%"+TCari.getText().trim()+"%");
                ps.setString(4,"%"+TCari.getText().trim()+"%");
                ps.setString(5,"%"+TCari.getText().trim()+"%");
                ps.setString(6,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                while(rs.next()){
                    kdpoli="";nmpoli="";noantri="";
                    ps2=koneksi.prepareStatement(
                            "select booking_registrasi.kd_poli,poliklinik.nm_poli,booking_registrasi.no_reg "+
                            "from booking_registrasi inner join poliklinik on booking_registrasi.kd_poli=poliklinik.kd_poli "+
                            "where booking_registrasi.kd_dokter=? and booking_registrasi.tanggal_periksa=? and booking_registrasi.no_rkm_medis=?");
                    try {
                        ps2.setString(1,rs.getString("kd_dokter"));
                        ps2.setString(2,rs.getString("tanggal_datang").substring(0,10));
                        ps2.setString(3,rs.getString("no_rkm_medis"));
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            kdpoli=rs2.getString("kd_poli");
                            nmpoli=rs2.getString("nm_poli");
                            noantri=rs2.getString("no_reg");
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                    tabMode.addRow(new Object[]{
                        rs.getInt("tahun"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),
                        rs.getString("diagnosa"),rs.getString("terapi"),rs.getString("alasan1"),
                        rs.getString("alasan2"),rs.getString("rtl1"),rs.getString("rtl2"),
                        rs.getString("tanggal_datang"),rs.getString("tanggal_rujukan"),rs.getString("no_antrian"),
                        noantri,rs.getString("kd_dokter"),rs.getString("nm_dokter"),kdpoli,
                        nmpoli,rs.getString("status"),rs.getString("status_kontrol")
                    });                    
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        } 
        LCount.setText(""+tabMode.getRowCount());
    }


    public void emptTeks() {
        KdDokter.setText("");
        NmDokter.setText("");
        KdPoli.setText("");
        NmPoli.setText("");
        Alasan1.setText("");
        Alasan2.setText("");
        Rtl1.setText("");
        Rtl2.setText("");
        Terapi.setText("");
        Diagnosa.setText("");
        TanggalSurat.setDate(new Date());
        TanggalSurat.requestFocus();
        isNomer();
    }
    
    private void isNomer(){
        switch (URUTNOREG) {
            case "poli":
                Valid.autoNomer3("select ifnull(MAX(CONVERT(booking_registrasi.no_reg,signed)),0) from booking_registrasi where booking_registrasi.kd_poli='"+KdPoli.getText()+"' and booking_registrasi.tanggal_periksa='"+Valid.SetTgl(TanggalPeriksa.getSelectedItem()+"")+"'","",3,NoReg);
                break;
            case "dokter":
                Valid.autoNomer3("select ifnull(MAX(CONVERT(booking_registrasi.no_reg,signed)),0) from booking_registrasi where booking_registrasi.kd_dokter='"+KdDokter.getText()+"' and booking_registrasi.tanggal_periksa='"+Valid.SetTgl(TanggalPeriksa.getSelectedItem()+"")+"'","",3,NoReg);
                break;
            case "dokter + poli":             
                Valid.autoNomer3("select ifnull(MAX(CONVERT(booking_registrasi.no_reg,signed)),0) from booking_registrasi where booking_registrasi.kd_dokter='"+KdDokter.getText()+"' and booking_registrasi.kd_poli='"+KdPoli.getText()+"' and booking_registrasi.tanggal_periksa='"+Valid.SetTgl(TanggalPeriksa.getSelectedItem()+"")+"'","",3,NoReg);
                break;
            default:
                Valid.autoNomer3("select ifnull(MAX(CONVERT(booking_registrasi.no_reg,signed)),0) from booking_registrasi where booking_registrasi.kd_dokter='"+KdDokter.getText()+"' and booking_registrasi.tanggal_periksa='"+Valid.SetTgl(TanggalPeriksa.getSelectedItem()+"")+"'","",3,NoReg);
                break;
        }
        Valid.autoNomer3("select ifnull(MAX(CONVERT(RIGHT(skdp_bpjs.no_antrian,6),signed)),0) from skdp_bpjs where skdp_bpjs.tahun='"+TanggalPeriksa.getSelectedItem().toString().substring(6,10)+"' ","",6,NoSurat);  
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()); 
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            Diagnosa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Terapi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Alasan1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            Alasan2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            Rtl1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            Rtl2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            Valid.SetTgl2(TanggalPeriksa,tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            Valid.SetTgl2(TanggalSurat,tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            NoSurat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            NoReg.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            KdPoli.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            NmPoli.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            Status.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            StatusKontrol.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
        }
    }
    
    public void setNoRm(String norm,String nama) {
        TNoRM.setText(norm);
        TPasien.setText(nama);
        TCari.setText(norm);
        ChkInput.setSelected(true);
        isForm();
        tampil();
    }
    
    public void setNoRm(String norm,String nama,String kodepoli,String namapoli,String kodedokter,String namadokter) {
        TNoRM.setText(norm);
        TPasien.setText(nama);
        KdPoli.setText(kodepoli);
        NmPoli.setText(namapoli);
        KdDokter.setText(kodedokter);
        NmDokter.setText(namadokter);
        TCari.setText(norm);
        ChkInput.setSelected(true);
        isForm();
        tampil();
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,216));
            FormInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getskdp_bpjs());
        BtnHapus.setEnabled(akses.getskdp_bpjs());
        BtnPrint.setEnabled(akses.getskdp_bpjs());
        BtnEdit.setEnabled(akses.getskdp_bpjs());
    }

    public JTable getTable(){
        return tbObat;
    }

    private void isBooking(){
        if(Sequel.menyimpantf("skdp_bpjs","?,?,?,?,?,?,?,?,?,?,?,?,?,?","Tahun dan nomor surat",14,new String[]{
             TanggalPeriksa.getSelectedItem().toString().substring(6,10),TNoRM.getText(),Diagnosa.getText(),Terapi.getText(),
             Alasan1.getText(),Alasan2.getText(),Rtl1.getText(),Rtl2.getText(),Valid.SetTgl(TanggalPeriksa.getSelectedItem()+"")+" "+TanggalPeriksa.getSelectedItem().toString().substring(11,19),
             Valid.SetTgl(TanggalSurat.getSelectedItem()+"")+" "+TanggalSurat.getSelectedItem().toString().substring(11,19),NoSurat.getText(),KdDokter.getText(),Status.getSelectedItem().toString(),StatusKontrol.getSelectedItem().toString()
         })==true){
             Sequel.menyimpan2("booking_registrasi","?,?,?,?,?,?,?,?,?,?,?","Pasien dan Tanggal",11,new String[]{
                Valid.SetTgl(TanggalSurat.getSelectedItem()+""),TanggalSurat.getSelectedItem().toString().substring(11,19),TNoRM.getText(),
                Valid.SetTgl(TanggalPeriksa.getSelectedItem()+""),KdDokter.getText(),
                KdPoli.getText(),NoReg.getText(),Sequel.cariIsi("select pasien.kd_pj from pasien where pasien.no_rkm_medis=?",TNoRM.getText()),"0",
                Valid.SetTgl(TanggalPeriksa.getSelectedItem()+"")+" "+TanggalPeriksa.getSelectedItem().toString().substring(11,19),
                "belum"
             });
             tabMode.addRow(new String[]{
                TanggalPeriksa.getSelectedItem().toString().substring(6,10),TNoRM.getText(),TPasien.getText(),Diagnosa.getText(),Terapi.getText(),Alasan1.getText(),Alasan2.getText(),
                Rtl1.getText(),Rtl2.getText(),Valid.SetTgl(TanggalPeriksa.getSelectedItem()+"")+" "+TanggalPeriksa.getSelectedItem().toString().substring(11,19),
                Valid.SetTgl(TanggalSurat.getSelectedItem()+"")+" "+TanggalSurat.getSelectedItem().toString().substring(11,19),NoSurat.getText(),NoReg.getText(),
                KdDokter.getText(),NmDokter.getText(),KdPoli.getText(),NmPoli.getText(),Status.getSelectedItem().toString(),StatusKontrol.getSelectedItem().toString()
             });
             emptTeks();
             LCount.setText(""+tabMode.getRowCount());
         } 
    }
}
