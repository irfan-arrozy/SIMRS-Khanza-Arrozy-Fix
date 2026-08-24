package fungsi;

public class AntrianTTS {

    private static final sekuel sql = new sekuel();

    public static void panggil(
            String nomor,
            String nama,
            String kdPoli){

        String namaPoli = sql.cariIsi(
                "select nm_poli from poliklinik where kd_poli=?",
                kdPoli
        );

        if(namaPoli.trim().equals("")){
            namaPoli = "Poliklinik";
        }

        TTSQueue.enqueue(
                new TTSData(
                        nomor,
                        nama,
                        namaPoli
                )
        );

    }

}