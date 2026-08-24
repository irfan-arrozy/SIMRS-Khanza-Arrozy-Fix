package fungsi;

import java.io.File;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TTSPlayer {

    public static void play(TTSData data){
//System.out.println("=== TTS PLAYER START ===");
        try{

            File appDir = new File(System.getProperty("user.dir"));
            File piperDir = new File(appDir,"piper");

            String namaPasien = data.getNamaPasien()
        .replaceAll("\\s*\\(.*?\\)", "")
        .trim();
            String kalimat =
                    "Nomor antrian "
                    + data.getNomorAntrian()
                    + ".. "
                    + "Atas nama "
                    + namaPasien
                    + ".. "
                    + "Silakan menuju "
                    + data.getNamaPoli();

            FileWriter fw =
                    new FileWriter(
                            new File(piperDir,"text.txt"));

            fw.write(kalimat);
            fw.close();

ProcessBuilder pb = new ProcessBuilder(
        "cmd",
        "/c",

        "tts.bat"
);

pb.directory(piperDir);
pb.redirectErrorStream(true);

Process p = pb.start();

BufferedReader br = new BufferedReader(
        new InputStreamReader(p.getInputStream()));

String line;
while ((line = br.readLine()) != null) {
    //System.out.println(line);
}

int exitCode = p.waitFor();
System.out.println("Exit Code = " + exitCode);
            p.waitFor();

        }catch(Exception e){

            e.printStackTrace();

        }

    }

}