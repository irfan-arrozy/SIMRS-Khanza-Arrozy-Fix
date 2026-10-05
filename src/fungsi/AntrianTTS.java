package fungsi;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class AntrianTTS {

    private static final sekuel sql = new sekuel();

    private static final String TTS_URL =
            "http://10.11.2.0:8000/zones/main/speak";

    public static void panggil(
            String nomor,
            String nama,
            String kdPoli) {

        // Ambil nama poliklinik berdasarkan kode poli
        String namaPoli = sql.cariIsi(
                "select nm_poli from poliklinik where kd_poli=?",
                kdPoli
        );

        if (namaPoli == null || namaPoli.trim().equals("")) {
            namaPoli = "Poliklinik";
        }

        // Bersihkan nama pasien
        // Contoh:
        // SAWAL (71 Th) -> SAWAL
        // BUDI SANTOSO (45 Th) -> BUDI SANTOSO
        String namaBersih = bersihkanNama(nama);

        // Buat kalimat yang akan dibacakan TTS
        String text =
                "Nomor antrian " + nomor
                + ", atas nama " + namaBersih
                + ", silakan menuju " + namaPoli;

        // Buat JSON request
        String json =
                "{"
                + "\"type\":\"tts\","
                + "\"engine\":null,"
                + "\"priority\":\"normal\","
                + "\"speed\":0.7,"
                + "\"pitch\":1,"
                + "\"volume\":1,"
                + "\"chime\":null,"
                + "\"text\":\"" + escapeJson(text) + "\","
                + "\"voice\":null"
                + "}";

        // Kirim ke server TTS
        kirimTTS(json);
    }

    /**
     * Membersihkan nama pasien dari informasi yang ada di dalam kurung.
     *
     * Contoh:
     * SAWAL (71 Th)          -> SAWAL
     * BUDI (45 Th)          -> BUDI
     * SITI (Perempuan)      -> SITI
     * AHMAD                 -> AHMAD
     */
    private static String bersihkanNama(String nama) {

        if (nama == null) {
            return "";
        }

        return nama
                .replaceAll("\\s*\\([^)]*\\)", "")
                .trim();
    }

    /**
     * Mengirim JSON menggunakan HTTP POST
     * ke server TTS.
     */
    private static void kirimTTS(String json) {

        HttpURLConnection connection = null;

        try {

            URL url = new URL(TTS_URL);

            connection = (HttpURLConnection) url.openConnection();

            // Method HTTP
            connection.setRequestMethod("POST");

            // Header
            connection.setRequestProperty(
                    "Content-Type",
                    "application/json; charset=UTF-8"
            );

            connection.setRequestProperty(
                    "Accept",
                    "application/json"
            );

            // Izinkan mengirim body
            connection.setDoOutput(true);

            // Timeout koneksi 5 detik
            connection.setConnectTimeout(5000);

            // Timeout membaca response 10 detik
            connection.setReadTimeout(10000);

            // Kirim JSON
            try (OutputStream os = connection.getOutputStream()) {

                byte[] input =
                        json.getBytes(StandardCharsets.UTF_8);

                os.write(input);
                os.flush();
            }

            // Ambil HTTP response code
            int responseCode =
                    connection.getResponseCode();

            InputStream inputStream;

            if (responseCode >= 200
                    && responseCode < 400) {

                inputStream =
                        connection.getInputStream();

            } else {

                inputStream =
                        connection.getErrorStream();
            }

            // Baca response dari server
            StringBuilder response =
                    new StringBuilder();

            if (inputStream != null) {

                try (BufferedReader br =
                        new BufferedReader(
                                new InputStreamReader(
                                        inputStream,
                                        StandardCharsets.UTF_8
                                ))) {

                    String line;

                    while ((line = br.readLine()) != null) {
                        response.append(line);
                    }
                }
            }

            // Debug console
            System.out.println(
                    "TTS HTTP Response: "
                    + responseCode
            );

            System.out.println(
                    "TTS Response: "
                    + response.toString()
            );

        } catch (Exception e) {

            System.err.println(
                    "Gagal mengirim TTS: "
                    + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    /**
     * Escape karakter khusus agar aman dimasukkan
     * ke dalam JSON.
     */
    private static String escapeJson(String text) {

        if (text == null) {
            return "";
        }

        return text
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n")
                .replace("\t", "\\t");
    }
}