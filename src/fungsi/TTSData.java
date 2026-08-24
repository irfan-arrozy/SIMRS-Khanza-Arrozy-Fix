package fungsi;

public class TTSData {

    private String nomorAntrian;
    private String namaPasien;
    private String namaPoli;
    private int repeat;

    public TTSData(String nomorAntrian,
                   String namaPasien,
                   String namaPoli) {

        this.nomorAntrian = nomorAntrian;
        this.namaPasien = namaPasien;
        this.namaPoli = namaPoli;
        this.repeat = 2; // default diulang 2 kali
    }

    public String getNomorAntrian() {
        return nomorAntrian;
    }

    public String getNamaPasien() {
        return namaPasien;
    }

    public String getNamaPoli() {
        return namaPoli;
    }

    public int getRepeat() {
        return repeat;
    }

    public void setRepeat(int repeat) {
        this.repeat = repeat;
    }
}